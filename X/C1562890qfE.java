package X;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.standard.ContainerError;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.lynx.hybrid.IKitInitParam;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.lynx.hybrid.webkit.WebKitInitParams;
import com.bytedance.lynx.hybrid.webkit.WebKitView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562890qfE {
    public static final C1562890qfE LIZJ = new C1562890qfE();
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final C1562590qek LIZIZ = new InterfaceC617430O3m<WebKitView>() { // from class: X.0qek
        public final HybridKitType LIZ = HybridKitType.WEB;

        @Override // X.InterfaceC617430O3m
        public final HybridKitType getViewType() {
            return this.LIZ;
        }

        @Override // X.InterfaceC617430O3m
        public final IKitView createKitView(String str, HybridContext hybridContext, Context context, IHybridKitLifeCycle iHybridKitLifeCycle) throws Exception {
            Uri url;
            HybridKitType type;
            Uri loadUri;
            HybridKitType type2;
            HybridKitType type3;
            HybridSchemaParam hybridSchemaParamLIZ = C1562620qen.LIZ(str);
            String url2 = hybridSchemaParamLIZ.getUrl();
            if (url2 != null && url2.length() != 0) {
                url = Uri.parse(hybridSchemaParamLIZ.getUrl());
            } else {
                url = Uri.parse(hybridSchemaParamLIZ.getSurl());
            }
            Intrinsics.checkExpressionValueIsNotNull(url, "url");
            InterfaceC1563760qgd interfaceC1563760qgd = null;
            if (url.isOpaque()) {
                InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(url);
                sb.append(" isn't a hierarchical URI.");
                C595820NIj.LIZ(LogLevel.E, StringBuilderCache.release(sb), "WebKitViewProvider");
                return null;
            }
            HybridKitType hybridKitType = this.LIZ;
            IKitInitParam iKitInitParam = hybridContext.LIZLLL;
            if (iKitInitParam != null) {
                type = iKitInitParam.getType();
            } else {
                type = null;
            }
            String str2 = "";
            if (hybridKitType != type) {
                String containerId = hybridContext.getContainerId();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Type ");
                IKitInitParam iKitInitParam2 = hybridContext.LIZLLL;
                if (iKitInitParam2 != null) {
                    type2 = iKitInitParam2.getType();
                } else {
                    type2 = null;
                }
                sb2.append(type2);
                sb2.append(" not support");
                String strRelease = StringBuilderCache.release(sb2);
                String str3 = hybridContext.LIZJ;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = hybridContext.LIZIZ;
                if (str4 != null) {
                    str2 = str4;
                }
                C1562740qez.LIZJ(null, containerId, new ContainerError(103, strRelease, str3, str2));
                InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Type ");
                IKitInitParam iKitInitParam3 = hybridContext.LIZLLL;
                if (iKitInitParam3 != null) {
                    type3 = iKitInitParam3.getType();
                } else {
                    type3 = null;
                }
                sb3.append(type3);
                sb3.append(" not support");
                C595820NIj.LIZIZ(StringBuilderCache.release(sb3), null, null, 6);
                return null;
            }
            C1562520qed.LIZ(hybridContext, hybridSchemaParamLIZ, System.currentTimeMillis());
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1562640qep c1562640qep = new C1562640qep(hybridContext, iHybridKitLifeCycle);
            c1562640qep.onPreKitCreate();
            hybridContext.LIZJ(jCurrentTimeMillis);
            IKitInitParam iKitInitParam4 = hybridContext.LIZLLL;
            if (iKitInitParam4 != null) {
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("containerID", hybridContext.getContainerId());
                IKitInitParam iKitInitParam5 = hybridContext.LIZLLL;
                if (iKitInitParam5 != null) {
                    loadUri = iKitInitParam5.getLoadUri();
                } else {
                    loadUri = null;
                }
                pairArr[1] = TuplesKt.to("originUrl", String.valueOf(loadUri));
                pairArr[2] = TuplesKt.to("templateResData", hybridContext.LJFF);
                iKitInitParam4.setGlobalProps(MapsKt__MapsKt.mapOf(pairArr));
            }
            if (!C1562890qfE.LIZ.get()) {
                String containerId2 = hybridContext.getContainerId();
                String str5 = hybridContext.LIZJ;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = hybridContext.LIZIZ;
                if (str6 != null) {
                    str2 = str6;
                }
                C1562740qez.LIZJ(null, containerId2, new ContainerError(102, "webkit not inited, please trigger HybridKit.initWebKit() at first", str5, str2));
                InterfaceC595830NIk interfaceC595830NIk3 = C595820NIj.LIZ;
                C595820NIj.LIZ(LogLevel.E, "webkit not inited, please trigger HybridKit.initWebKit() at first", "WebKitViewProvider");
                return null;
            }
            IKitInitParam iKitInitParam6 = hybridContext.LIZLLL;
            if (!(iKitInitParam6 instanceof WebKitInitParams)) {
                iKitInitParam6 = null;
            }
            WebKitInitParams webKitInitParams = (WebKitInitParams) iKitInitParam6;
            if (webKitInitParams != null) {
                webKitInitParams.LIZIZ = Boolean.valueOf(hybridSchemaParamLIZ.getDisableSaveImage());
                webKitInitParams.LIZJ = Integer.valueOf(hybridSchemaParamLIZ.getIgnoreCachePolicy());
                webKitInitParams.LJI = Boolean.valueOf(hybridSchemaParamLIZ.getHideSystemVideoPoster());
                webKitInitParams.LJII = Boolean.valueOf(hybridSchemaParamLIZ.getAppendCommonParams());
                webKitInitParams.LJFF = hybridSchemaParamLIZ;
            }
            C1562870qfC c1562870qfC = C1562530qee.LIZ;
            if (c1562870qfC == null || c1562870qfC.LIZ == null) {
                Intrinsics.throwNpe();
            }
            if (c1562870qfC != null) {
                interfaceC1563760qgd = c1562870qfC.LJ;
            }
            WebKitView webKitViewLIZ = C1562470qeY.LIZ(interfaceC1563760qgd, webKitInitParams, hybridSchemaParamLIZ, hybridContext, context, c1562640qep);
            int i = C1562470qeY.LIZIZ;
            c1562640qep.onPostKitCreated();
            c1562640qep.LIZ(webKitViewLIZ);
            C1562520qed.LIZIZ(webKitViewLIZ, webKitInitParams, hybridContext, i, hybridSchemaParamLIZ);
            return webKitViewLIZ;
        }
    };

    public final synchronized void LIZ() {
        if (!LIZ.compareAndSet(false, true)) {
            return;
        }
        C1562530qee c1562530qee = C1562530qee.LIZLLL;
        c1562530qee.LIZIZ();
        C1562740qez.LIZ.add(new InterfaceC1563390qg2() { // from class: X.0qfR
            @Override // X.InterfaceC1563390qg2
            public final boolean LIZIZ(IKitView iKitView) {
                return iKitView instanceof WebView;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1563390qg2
            public final void LIZ(IKitView iKitView, CustomInfo customInfo) {
                if (!(iKitView instanceof WebView)) {
                    return;
                }
                WebViewMonitorHelper.getInstance().customReport((WebView) iKitView, customInfo);
            }
        });
        c1562530qee.LIZ();
        C1562470qeY.LIZIZ();
    }
}
