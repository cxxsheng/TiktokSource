package X;

import android.app.Application;
import android.content.Context;
import android.webkit.WebView;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.TabBar;
import com.bytedance.bdp.app.miniapp.pkg.config.Window;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewConfig;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.process.bdpipc.host.TTWebViewIpcProvider;
import com.tt.miniapp.util.PageUtil;
import com.tt.miniapp.util.ProcessUtils;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0IZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472820IZh {
    public static boolean LIZ(Context context) {
        boolean zIsTTWebView = TTWebViewService.ttWebViewReady;
        if (!zIsTTWebView) {
            WebView webView = new WebView(context);
            zIsTTWebView = C483300Iqb.b.isTTWebView(webView);
            webView.destroy();
            if (zIsTTWebView) {
                TTWebViewService.ttWebViewReady = true;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkNewWebView, isTTWebView: ");
        sb.append(zIsTTWebView);
        BdpLogger.i("TTWebViewService", StringBuilderCache.release(sb));
        return zIsTTWebView;
    }

    public static String LIZLLL(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return "success";
            }
            if (num.intValue() == -2) {
                return "fail";
            }
            if (num.intValue() == -3) {
                return "timeout";
            }
            if (num.intValue() == -1) {
                return "error";
            }
            if (num.intValue() == -4) {
                return "cancel";
            }
            if (num.intValue() == -5) {
                return "unrecoverable_fail";
            }
            if (num.intValue() == -6) {
                return "escape_hot_reload_main";
            }
            if (num.intValue() == -8) {
                return "pull_settings_fail";
            }
            if (num.intValue() == 4) {
                return "async_download";
            }
            if (num.intValue() == 5) {
                return "cancel_on_async";
            }
            if (num.intValue() == -9) {
                return "sys_after_hot_reload";
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("impossible_");
        sb.append(num);
        return StringBuilderCache.release(sb);
    }

    public static Set LIZIZ(MiniAppMetaInfo miniAppMetaInfo, AppConfig appConfig, String str) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        if (PageUtil.isTabPage(str, appConfig)) {
            for (TabBar.TabContent tabContent : appConfig.getTabBar().getTabs()) {
                C472820IZh c472820IZh = TTWebViewService.Companion;
                String str2 = tabContent.pagePath;
                c472820IZh.getClass();
                Set setLIZJ = LIZJ(miniAppMetaInfo, appConfig, str2);
                if (setLIZJ != null) {
                    linkedHashSet.addAll(setLIZJ);
                    z = true;
                }
            }
            if (z) {
                return linkedHashSet;
            }
            return null;
        }
        Set setLIZJ2 = LIZJ(miniAppMetaInfo, appConfig, str);
        if (setLIZJ2 != null) {
            linkedHashSet.addAll(setLIZJ2);
            return linkedHashSet;
        }
        return null;
    }

    public static void LJ(int i, final String str, final String str2) {
        if (i == 1) {
            InnerEventHelper.mpHotReloadStart(null, true, str, 2, true, 1, "", "", false, true);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryDownloadTTWebView, tryTimes: ");
        sb.append(i);
        BdpLogger.i("TTWebViewService", StringBuilderCache.release(sb));
        TTWebViewIpcProvider tTWebViewIpcProvider = (TTWebViewIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(TTWebViewIpcProvider.class);
        final Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        tTWebViewIpcProvider.tryDownloadTTWebView(ProcessUtils.getCurProcessName(hostApplication), new IpcBaseCallback<Integer>() { // from class: com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService$Companion$tryDownloadTTWebView$1
            /* JADX WARN: Removed duplicated region for block: B:16:0x007e  */
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onResponse(int r23, final java.lang.String r24, java.lang.Integer r25) {
                /*
                    r22 = this;
                    r0 = 1
                    java.lang.Object[] r3 = new java.lang.Object[r0]
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "tryDownloadTTWebView  status:"
                    r1.append(r0)
                    r0 = r23
                    r1.append(r0)
                    java.lang.String r0 = " result: "
                    r1.append(r0)
                    r2 = r25
                    r1.append(r2)
                    java.lang.String r0 = " msg: "
                    r1.append(r0)
                    r5 = r24
                    r1.append(r5)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r0 = 0
                    r3[r0] = r1
                    java.lang.String r0 = "TTWebViewService"
                    com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r3)
                    r3 = r22
                    if (r2 == 0) goto L7e
                    int r1 = r2.intValue()
                    r0 = 200(0xc8, float:2.8E-43)
                    if (r1 != r0) goto L4c
                    com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService$Companion$tryDownloadTTWebView$1$onResponse$1 r4 = new com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService$Companion$tryDownloadTTWebView$1$onResponse$1
                    android.app.Application r2 = r1
                    java.lang.String r1 = r2
                    java.lang.String r0 = r3
                    r4.<init>()
                    com.bytedance.bdp.appbase.base.bdptask.BdpPool.postMain(r4)
                    return
                L4c:
                    int r1 = r2.intValue()
                    r0 = -2
                    if (r1 != r0) goto L76
                    X.0IZh r0 = com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService.Companion
                    r0.getClass()
                    int r1 = com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService.preDownloadTimes
                    int r0 = r1 + 1
                    com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService.preDownloadTimes = r0
                    kotlin.Lazy r0 = com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewConfig.LJIIIIZZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    if (r1 >= r0) goto L76
                    java.lang.String r2 = r2
                    java.lang.String r1 = r3
                    int r0 = com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService.preDownloadTimes
                    X.C472820IZh.LJ(r0, r2, r1)
                    return
                L76:
                    int r1 = r2.intValue()
                    r0 = 100
                    if (r1 == r0) goto L84
                L7e:
                    com.bytedance.bdp.appbase.chain.AbsentValue<java.lang.Throwable> r1 = com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService.preloadTTWebViewTaskResult
                    r0 = 0
                    r1.setValueIfAbsent(r0)
                L84:
                    X.0IZh r0 = com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService.Companion
                    r0.getClass()
                    java.lang.String r4 = X.C472820IZh.LIZLLL(r2)
                    r6 = 1
                    java.lang.String r7 = r2
                    r8 = 2
                    r9 = 0
                    int r12 = com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService.preDownloadTimes
                    r13 = 0
                    r14 = 100
                    java.lang.String r16 = ""
                    java.lang.String r0 = r3
                    r3 = 0
                    r11 = r6
                    r15 = r13
                    r17 = r13
                    r18 = r6
                    r19 = r0
                    r20 = r3
                    r21 = r3
                    com.tt.miniapp.event.InnerEventHelper.mpHotReloadResult(r3, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService$Companion$tryDownloadTTWebView$1.onResponse(int, java.lang.String, java.lang.Integer):void");
            }
        });
    }

    public static Set LIZJ(MiniAppMetaInfo metaInfo, AppConfig appConfig, String pageUrl) {
        Window window;
        JSONArray jSONArray;
        Window window2;
        Set set;
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        String pagePath = AppConfigParser.getPagePath(pageUrl);
        if (((Boolean) TTWebViewConfig.LJIILL.getValue()).booleanValue()) {
            Map map = (Map) metaInfo.LJJJLL.getValue();
            if (map == null || (set = (Set) map.get(pagePath)) == null) {
                return null;
            }
            if (DebugUtil.DEBUG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getComponent: ");
                sb.append(pagePath);
                sb.append(' ');
                sb.append(set);
                BdpLogger.i("TTWebViewService", StringBuilderCache.release(sb));
            }
            return set;
        }
        PathConfig pathConfig = appConfig.getPathConfig(pagePath);
        if (pathConfig == null || (window = pathConfig.getWindow()) == null || ((jSONArray = (JSONArray) window.LJJ.getValue()) == null && ((window2 = window.LIZJ) == null || (jSONArray = (JSONArray) window2.LJJ.getValue()) == null))) {
            return null;
        }
        return CollectionsKt___CollectionsKt.toSet(JsonUtils.Companion.jsonArray2List(jSONArray, true));
    }

    public static Chain LJFF(String str, MiniAppFileDao fileDao, AppConfig appConfig) {
        String string;
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        if (!C483300Iqb.b.isTTWebView() && str != null && appConfig != null) {
            Set setLIZJ = LIZJ(fileDao.metaInfo, appConfig, str);
            if (setLIZJ != null) {
                Lazy lazy = TTWebViewConfig.LIZ;
                Iterator it = ((Set) TTWebViewConfig.LJIIJ.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (setLIZJ.contains(next)) {
                        if (next != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("start preDownloadTTWebViewTask, contain components: ");
                            sb.append(setLIZJ);
                            BdpLogger.i("TTWebViewService", StringBuilderCache.release(sb));
                            Chain<Object> chainCreate = Chain.Companion.create();
                            BdpTask.Builder builder = new BdpTask.Builder();
                            builder.onCPU();
                            chainCreate.postOnTask(builder);
                            chainCreate.trace("waitDownloadTTWebViewTask");
                            return chainCreate.joinIfAbsent(TTWebViewService.preloadTTWebViewTaskResult, new ALambdaS230S1100000_11(str, fileDao, 50));
                        }
                    }
                }
            }
            Object[] objArr = new Object[1];
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("don't need download:  ");
            if (setLIZJ != null) {
                string = setLIZJ.toString();
            } else {
                string = null;
            }
            sb2.append(string);
            objArr[0] = StringBuilderCache.release(sb2);
            BdpLogger.i("TTWebViewService", objArr);
            return Chain.Companion.simple(null);
        }
        return Chain.Companion.simple(null);
    }
}
