package com.bytedance.android.btm.impl.pageshow;

import X.C1F0B;
import X.C1F0T;
import X.C20308514Rs;
import X.C2303321Ez1;
import X.C2303881Ezv;
import X.C2304051F0m;
import X.C2304101F0r;
import X.InterfaceC2214161BeV;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.BtmThreadExecutor;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.EventModelV3;
import com.bytedance.android.btm.api.tool.BtmDebugTool;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.btm.api.util.LazySet;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.PageWoods;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.btm.impl.pageshow.PageShowLog;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.ALambdaS150S0110000_39;
import kotlin.jvm.internal.ALambdaS23S1210000_39;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class PageShowLog implements InterfaceC2214161BeV {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final LazySet LIZIZ;
    public static final Lazy LIZJ;
    public static final PageShowLog LIZLLL;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(PageShowLog.class), "callback", "getCallback()Lcom/bytedance/android/btm/impl/pageshow/PageShowCallback;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZLLL = new PageShowLog();
        LIZIZ = new LazySet(AFLambdaS348S0000000_50.get$arr$(161));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(166));
    }

    public static void LIZJ(String str) {
        String str2;
        C2304051F0m c2304051F0m = (C2304051F0m) LIZJ.getValue();
        if (c2304051F0m != null) {
            LIZLLL.getClass();
            if (Intrinsics.areEqual(str, "crash")) {
                str2 = "key_btm_page_show_crash";
            } else {
                str2 = "key_btm_page_show_kill";
            }
            c2304051F0m.LIZIZ.remove(str2);
            c2304051F0m.LIZIZ.apply();
            ALogger.INSTANCE.btmPageShow("cleanBtmPageShowCache", false, new ALambdaS105S1000000_7(str, 33));
        }
    }

    public static void LJIILIIL(JSONObject jSONObject) {
        ALogger.INSTANCE.btmEvent("pageShow", false, new ALambdaS881S0100000_50(jSONObject, 51));
        C2303321Ez1.LJFF.LIZ().onEventV3(new EventModelV3("btm_page_show", jSONObject));
        BtmHostDependManager.INSTANCE.getHasLancet();
    }

    @Override // X.InterfaceC2214161BeV
    public final void LIZ(Activity activity) {
        ALogger.INSTANCE.btmPageShow("onAppForeground", false, new ALambdaS137S1000000_50(activity.getClass().getName(), 41));
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJFF() == 1) {
            LIZJ("kill");
        }
    }

    public static JSONObject LIZLLL(PageInfo pageInfo) throws JSONException {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIJ().LJI() == 1) {
            boolean btmPreIsToken = pageInfo.getBtmPreIsToken();
            String str = ProfileManager.VERSION;
            if (!btmPreIsToken) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject.put("btm_pre_from_token", obj);
            if (!pageInfo.getBtmPreHasCreatedToken()) {
                str = "0";
            }
            jSONObject.put("btm_pre_has_created_token", str);
        }
        ALogger aLogger = ALogger.INSTANCE;
        if (aLogger.getInitTag().length() > 0) {
            jSONObject.put("btm_init_opt_tag", aLogger.getInitTag());
        }
        return jSONObject;
    }

    @Override // X.InterfaceC2214161BeV
    public final void LIZIZ(Activity activity) throws JSONException {
        C2303881Ezv c2303881Ezv;
        PageInfo pageInfo;
        ALogger.INSTANCE.btmPageShow("onAppBackground", false, new ALambdaS137S1000000_50(activity.getClass().getName(), 40));
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZLLL().LJFF() == 1 && (c2303881Ezv = BtmPageLifecycleCallbackV2.LJII) != null && (pageInfo = c2303881Ezv.LIZIZ) != null && !c2303881Ezv.LIZLLL) {
            if (btmSetting.LIZIZ().LIZIZ().LJJIFFI() == 1) {
                PageShowLog pageShowLog = LIZLLL;
                PageInfo pageInfoCopy = pageInfo.copy();
                pageShowLog.getClass();
                LJIIIIZZ(pageInfoCopy, "kill", true);
                return;
            }
            PageShowLog pageShowLog2 = LIZLLL;
            final PageInfo pageInfoCopy2 = pageInfo.copy();
            pageShowLog2.getClass();
            BtmThreadExecutor.DefaultImpls.submitCPUTask$default(C2304101F0r.LJ, new Runnable() { // from class: X.1F04
                public CallbackRunnable _d_p;
                public final /* synthetic */ String b = "kill";

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    PageShowLog pageShowLog3 = PageShowLog.LIZLLL;
                    PageInfo pageInfo2 = pageInfoCopy2;
                    String str = this.b;
                    pageShowLog3.getClass();
                    PageShowLog.LJIIIIZZ(pageInfo2, str, false);
                }
            }, false, 2, null);
        }
    }

    public static void LJIIJ(String str) throws JSONException {
        String str2;
        ArrayList arrayList = new ArrayList();
        C2304051F0m c2304051F0m = (C2304051F0m) LIZJ.getValue();
        if (c2304051F0m != null) {
            LIZLLL.getClass();
            if (Intrinsics.areEqual(str, "crash")) {
                str2 = "key_btm_page_show_crash";
            } else {
                str2 = "key_btm_page_show_kill";
            }
            String str3 = "{}";
            String strLIZIZ = c2304051F0m.LIZIZ(str2, "{}");
            if (strLIZIZ != null) {
                str3 = strLIZIZ;
            }
            try {
                JSONObject jSONObject = new JSONObject(str3);
                if (jSONObject.has("list")) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "list");
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        Object obj = jSONArray.get(i);
                        if (obj != null) {
                            arrayList.add((JSONObject) obj);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type org.json.JSONObject");
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bt.im.pageshow.PageShowLog", "getBtmPageShowCache", "java/lang/Exception", ProfileManager.VERSION);
                BtmMonitor btmMonitor = BtmMonitor.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scene: ");
                sb.append(str);
                IMonitor.DefaultImpls.monitor$default(btmMonitor, 1109, StringBuilderCache.release(sb), null, e, false, 20, null);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LJIILIIL((JSONObject) it.next());
        }
        ALogger.INSTANCE.btmPageShow("sendBtmPageShowCacheSync", false, new ALambdaS835S0100000_4((List) arrayList, 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LJI(com.bytedance.android.btm.impl.page.model.PageInfo r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.pageshow.PageShowLog.LJI(com.bytedance.android.btm.impl.page.model.PageInfo):org.json.JSONObject");
    }

    public static void LJIIJJI(final PageInfo pageInfo, final boolean z) {
        String pageBtm = pageInfo.getPageBtm();
        if (pageBtm != null && pageBtm.length() != 0) {
            BtmThreadExecutor.DefaultImpls.submitCPUTask$default(C2304101F0r.LJ, new Runnable() { // from class: X.11Iy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PageShowLog.LJIILIIL(PageShowLog.LIZLLL.LJFF(pageInfo, z));
                }
            }, false, 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(com.bytedance.android.btm.impl.page.model.PageInfo r14, com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin r15) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.pageshow.PageShowLog.LJII(com.bytedance.android.btm.impl.page.model.PageInfo, com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJFF(com.bytedance.android.btm.impl.page.model.PageInfo r27, boolean r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.pageshow.PageShowLog.LJFF(com.bytedance.android.btm.impl.page.model.PageInfo, boolean):org.json.JSONObject");
    }

    public final void LJIIL(PageInfo pageInfo, C2303881Ezv c2303881Ezv, boolean z) {
        ALogger.INSTANCE.btmPageShow("sendEventOnPaused", false, new ALambdaS150S0110000_39(pageInfo.copy(), z, 2));
        LJIIIZ(pageInfo, z, null, null);
        pageInfo.resetDataAfterPageShow();
        if (c2303881Ezv != null) {
            c2303881Ezv.LIZLLL = true;
        }
    }

    public static String LJ(PageShowLog pageShowLog, PageInfo pageInfo, JSONObject jSONObject) {
        pageShowLog.getClass();
        String str = BtmPageRecorder.LIZ;
        C1F0T c1f0tLIZ = PageWoods.LIZ(BtmPageRecorder.LJI(pageInfo));
        try {
            jSONObject.put("pageInfo", pageInfo.toString());
            if (c1f0tLIZ != null) {
                jSONObject.put("pageTree", c1f0tLIZ.toString());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pageshow.PageShowLog", "getALoggerMsg", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "json.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Type inference failed for: r13v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(com.bytedance.android.btm.impl.page.model.PageInfo r13, java.lang.String r14, boolean r15) throws org.json.JSONException {
        /*
            java.lang.String r3 = "saveBtmPageShowToCache"
            java.lang.String r8 = "list"
            java.lang.String r0 = r13.getPageBtm()
            r5 = 0
            if (r0 == 0) goto Lc2
            int r0 = r0.length()
            if (r0 == 0) goto Lc2
            java.lang.String r4 = r13.getPageBtm()
            if (r4 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L1a:
            r2 = 0
            java.lang.String r1 = ".b0."
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r1, r5, r0, r2)
            if (r0 != 0) goto Lc2
            kotlin.Lazy r0 = com.bytedance.android.btm.impl.pageshow.PageShowLog.LIZJ
            java.lang.Object r1 = r0.getValue()
            X.1F0m r1 = (X.C2304051F0m) r1
            if (r1 == 0) goto Lc2
            r13.setScene(r14)
            com.bytedance.android.btm.impl.pageshow.PageShowLog r0 = com.bytedance.android.btm.impl.pageshow.PageShowLog.LIZLLL
            org.json.JSONObject r4 = r0.LJFF(r13, r5)
            java.lang.String r0 = "crash"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r0)
            if (r0 == 0) goto L50
            java.lang.String r2 = "key_btm_page_show_crash"
        L41:
            java.lang.String r5 = "{}"
            java.lang.String r0 = r1.LIZIZ(r2, r5)
            if (r0 == 0) goto L4a
            r5 = r0
        L4a:
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            goto L53
        L50:
            java.lang.String r2 = "key_btm_page_show_kill"
            goto L41
        L53:
            r13 = r15
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Exception -> L75
            r6.<init>(r5)     // Catch: java.lang.Exception -> L75
            boolean r0 = r6.has(r8)     // Catch: java.lang.Exception -> L77
            if (r0 == 0) goto L6c
            org.json.JSONArray r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONArray(r6, r8)     // Catch: java.lang.Exception -> L77
            java.lang.String r5 = "jsonObject.getJSONArray(\"list\")"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r5)     // Catch: java.lang.Exception -> L77
        L68:
            r0.put(r4)     // Catch: java.lang.Exception -> L77
            goto La5
        L6c:
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Exception -> L77
            r0.<init>()     // Catch: java.lang.Exception -> L77
            r6.put(r8, r0)     // Catch: java.lang.Exception -> L77
            goto L68
        L75:
            r12 = move-exception
            goto L79
        L77:
            r12 = move-exception
            r7 = r6
        L79:
            java.lang.String r6 = "1"
            java.lang.String r5 = "c.b.a.bt.im.pageshow.PageShowLog"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r12, r5, r3, r0, r6)
            com.bytedance.android.btm.impl.monitor.BtmMonitor r8 = com.bytedance.android.btm.impl.monitor.BtmMonitor.LIZJ
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "scene: "
            r5.append(r0)
            r5.append(r14)
            java.lang.String r0 = ", params: "
            r5.append(r0)
            r5.append(r4)
            java.lang.String r10 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            r14 = 4
            r11 = 0
            r9 = 1111(0x457, float:1.557E-42)
            r15 = r11
            com.bytedance.android.btm.api.inner.IMonitor.DefaultImpls.monitor$default(r8, r9, r10, r11, r12, r13, r14, r15)
            r6 = r7
        La5:
            if (r13 == 0) goto Lba
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r6)
            r1.LIZ(r2, r0)
        Lae:
            com.bytedance.android.btm.api.inner.ALogger r2 = com.bytedance.android.btm.api.inner.ALogger.INSTANCE
            kotlin.jvm.internal.ALambdaS832S0100000_1 r1 = new kotlin.jvm.internal.ALambdaS832S0100000_1
            r0 = 1
            r1.<init>(r4, r0)
            r2.btmPageShow(r3, r13, r1)
            return
        Lba:
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r6)
            r1.LIZJ(r2, r0)
            goto Lae
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.pageshow.PageShowLog.LJIIIIZZ(com.bytedance.android.btm.impl.page.model.PageInfo, java.lang.String, boolean):void");
    }

    public static void LJIIIZ(PageInfo pageInfo, boolean z, ResumeFuncOrigin resumeFuncOrigin, String str) {
        String pageId;
        int step;
        boolean z2;
        PageInfo pageInfoCopy = pageInfo.copy();
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btmPageShow("send", false, new ALambdaS23S1210000_39(pageInfoCopy, z, resumeFuncOrigin, str, 1));
        if (!pageInfo.getHasSendEnterPage()) {
            BtmSetting btmSetting = BtmSetting.LIZLLL;
            if (btmSetting.LIZIZ().LIZJ().LJJIII()) {
                boolean zContainsKey = C1F0B.LIZ.containsKey(pageInfo.getPageShowId());
                aLogger.btmPageShow("EventDoubleChecker_onSendPageShow", false, new ALambdaS150S0110000_39(pageInfo, zContainsKey, 0));
                if (btmSetting.LIZIZ().LIZIZ().LJJIJIIJI() <= 0 || !zContainsKey) {
                    EnterPageLog.LIZIZ(pageInfo, resumeFuncOrigin);
                }
            }
        }
        String strReplace = null;
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJIJIIJI() != 0) {
            ConcurrentHashMap<String, PageInfo> concurrentHashMap = C1F0B.LIZ;
            concurrentHashMap.remove(pageInfo.getPageShowId());
            for (Map.Entry<String, PageInfo> entry : concurrentHashMap.entrySet()) {
                if (!Intrinsics.areEqual(entry.getValue().getPageId(), str)) {
                    String str2 = BtmPageRecorder.LIZ;
                    PageInfo pageInfoLJII = BtmPageRecorder.LJII(C20308514Rs.LIZ());
                    if (pageInfoLJII != null) {
                        pageId = pageInfoLJII.getPageId();
                    } else {
                        pageId = null;
                    }
                    if (!Intrinsics.areEqual(pageId, entry.getValue().getPageId())) {
                        if (pageInfoLJII != null) {
                            step = pageInfoLJII.getStep();
                        } else {
                            step = pageInfo.getStep();
                        }
                        if (step < entry.getValue().getStep()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ALogger.INSTANCE.btmPageShow("EventDoubleChecker_onSendPageShow", false, new ALambdaS832S0100000_1(entry, 0));
                        PageShowLog pageShowLog = LIZLLL;
                        PageInfo value = entry.getValue();
                        pageShowLog.getClass();
                        LJIIJJI(value, z2);
                        Collection<PageInfoStack> collectionValues = BtmPageRecorder.LIZLLL.values();
                        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "BtmPageRecorder.pageBtmMap.values");
                        Iterator<T> it = collectionValues.iterator();
                        while (it.hasNext()) {
                            PageInfo pageInfoCurrent = ((PageInfoStack) it.next()).current();
                            if (Intrinsics.areEqual(pageInfoCurrent.getPageId(), entry.getValue().getPageId()) && Intrinsics.areEqual(pageInfoCurrent.getPageShowId(), entry.getKey())) {
                                pageInfoCurrent.resetDataAfterPageShow();
                            }
                        }
                    }
                }
            }
            C1F0B.LIZ.clear();
        }
        LJIIJJI(pageInfoCopy, z);
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            String btmPre = pageInfo.getBtmPre();
            if (btmPre != null) {
                strReplace = new Regex("(.*)\\.e[^.]+$").replace(btmPre, "$1");
            }
            BtmDebugTool btmDebugTool = BtmDebugTool.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pageType", "btmPageShow");
                jSONObject.put("btm", pageInfo.getPageBtm());
                jSONObject.put("page_btm", pageInfo.getPageBtm());
                jSONObject.put("btmPre", strReplace);
                jSONObject.put("page", pageInfo.getClassName());
                jSONObject.put("isBack", z);
                LIZLLL.getClass();
                jSONObject.put("debugParams", BtmExtKt.toMap(LIZLLL(pageInfo)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pageshow.PageShowLog", "sen", "java/lang/Throwable", ProfileManager.VERSION);
            }
            btmDebugTool.updateSchemaPathInfo(jSONObject);
        }
    }
}
