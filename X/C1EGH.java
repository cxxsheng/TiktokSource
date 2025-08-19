package X;

import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.blender.base.core.network.prefetch.DslLoadType;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TimingHandler;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.1EGH, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EGH extends C029E implements C1EGO {
    public final Map<String, String> LIZIZ;
    public final C18BL LIZJ;

    @Override // X.C1EGO
    public final void LJJIJLIJ() {
        this.LIZJ.LIZJ(Long.valueOf(System.currentTimeMillis()), "fetch_template_end");
    }

    @Override // X.C1EGO
    public final void LJJJJIZL() {
        this.LIZJ.LIZJ(Long.valueOf(System.currentTimeMillis()), "fetch_template_start");
    }

    @Override // X.C029E, X.C0OLA
    public final void destory() {
        super.destory();
        ((LinkedHashMap) this.LIZJ.LIZ).clear();
    }

    @Override // X.C1EGO
    public final void LJIIIZ() {
        this.LIZJ.LIZJ(Long.valueOf(System.currentTimeMillis()), "decode_template_bundle_start");
        String str = Logger.LIZ;
    }

    @Override // X.C1EGO
    public final void LJJIII() {
        this.LIZJ.LIZIZ(Long.valueOf(System.currentTimeMillis()), "attach_main_lynx_time");
        String str = Logger.LIZ;
    }

    @Override // X.C1EGO
    public final void LJJJJL() {
        this.LIZJ.LIZJ(Long.valueOf(System.currentTimeMillis()), "decode_template_bundle_end");
        String str = Logger.LIZ;
    }

    public final String LJJLIIIJILLIZJL() {
        String strLIZ = this.LIZJ.LIZ("dsl_source_type");
        DslLoadType dslLoadType = DslLoadType.SERVER;
        if (Intrinsics.areEqual(strLIZ, dslLoadType.getValue())) {
            return dslLoadType.getValue();
        }
        return DslLoadType.GECKO.getValue();
    }

    @Override // X.C1EGO
    public final void onActivityCreate() {
        this.LIZJ.LIZJ(Long.valueOf(System.currentTimeMillis()), "activity_create_time");
        String str = Logger.LIZ;
    }

    @Override // X.C1EGO
    public final void onPrepareTemplateEnd() {
        this.LIZJ.LIZJ(Long.valueOf(System.currentTimeMillis()), "prepare_template_end");
        String str = Logger.LIZ;
    }

    @Override // X.C1EGO
    public final void onPrepareTemplateStart() {
        this.LIZJ.LIZJ(Long.valueOf(System.currentTimeMillis()), "prepare_template_start");
        String str = Logger.LIZ;
    }

    @Override // X.C1EGO
    public final void LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create_tree_end_");
        sb.append(LJJLIIIJILLIZJL());
        String strRelease = StringBuilderCache.release(sb);
        this.LIZJ.LIZIZ(Long.valueOf(System.currentTimeMillis()), strRelease);
        String str = Logger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onCreateTreeEnd ");
        sb2.append(strRelease);
        String msg = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C1EGO
    public final void LJIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create_tree_start_");
        sb.append(LJJLIIIJILLIZJL());
        String strRelease = StringBuilderCache.release(sb);
        this.LIZJ.LIZIZ(Long.valueOf(System.currentTimeMillis()), strRelease);
        String str = Logger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onCreateTreeStart ");
        sb2.append(strRelease);
        String msg = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C1EGO
    public final Map<String, String> LJ() {
        C18BL c18bl = this.LIZJ;
        c18bl.getClass();
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) c18bl.LIZ).entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (String) entry.getValue());
            }
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.pe.ble16", "getPerformanctLogMap", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[engine][log] getPerformanceLog error", th);
            return new LinkedHashMap();
        }
    }

    @Override // X.C1EGO
    public final JSONObject LJI() {
        C18BL c18bl = this.LIZJ;
        c18bl.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((LinkedHashMap) c18bl.LIZ).entrySet()) {
                jSONObject.put((String) entry.getKey(), (String) entry.getValue());
            }
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.pe.ble16", "gperl", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[engine][log] getPerformanceLog error", th);
            return new JSONObject();
        }
    }

    @Override // X.C1EGO
    public final String LJIILJJIL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZJ.LIZ(key);
    }

    @Override // X.C1EGO
    public final void LJJLI(String requestName) {
        Intrinsics.checkNotNullParameter(requestName, "requestName");
        C18BL c18bl = this.LIZJ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c18bl.getClass();
        c18bl.LIZ.put(StringsKt__StringsJVMKt.replace$default("update_globalprops_apiName_time", "apiName", requestName, false, 4, (Object) null), String.valueOf(jCurrentTimeMillis));
        String str = Logger.LIZ;
    }

    @Override // X.C1EGO
    public final void LJJLIIIIJ(String requestName) {
        Intrinsics.checkNotNullParameter(requestName, "requestName");
        C18BL c18bl = this.LIZJ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c18bl.getClass();
        c18bl.LIZ.put(StringsKt__StringsJVMKt.replace$default("request_apiName_start", "apiName", requestName, false, 4, (Object) null), String.valueOf(jCurrentTimeMillis));
        String str = Logger.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0018  */
    @Override // X.C1EGO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(java.lang.Integer r6) {
        /*
            r5 = this;
            java.lang.String r3 = "load_main_lynx_template_retry_time"
            java.lang.String r2 = r5.LJIILJJIL(r3)     // Catch: java.lang.Throwable -> L33
            if (r6 == 0) goto L14
            int r0 = r6.intValue()     // Catch: java.lang.Throwable -> L33
            if (r0 != 0) goto L11
            if (r2 == 0) goto L28
            return
        L11:
            if (r2 != 0) goto L14
            goto L28
        L14:
            X.18BL r1 = r5.LIZJ     // Catch: java.lang.Throwable -> L33
            if (r2 != 0) goto L1a
            java.lang.String r2 = "0"
        L1a:
            int r0 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L33
            int r0 = r0 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L33
            r1.LIZJ(r0, r3)     // Catch: java.lang.Throwable -> L33
            goto L2d
        L28:
            X.18BL r0 = r5.LIZJ     // Catch: java.lang.Throwable -> L33
            r0.LIZJ(r6, r3)     // Catch: java.lang.Throwable -> L33
        L2d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L33
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L33
            goto L46
        L33:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.bl.ba.co.pe.ble9"
            java.lang.String r2 = "recordTemplateBundleRetryTimes"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L46:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L51
            java.lang.String r0 = "recordTemplateBundleRetryTimes error"
            com.bytedance.android.blender.base.core.util.Logger.LIZLLL(r0)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EGH.LJJJJI(java.lang.Integer):void");
    }

    @Override // X.C1EGO
    public final void LJJIJ(AnnieXLynxView annieXLynxView) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        Long longOrNull;
        Long longOrNull2;
        Long longOrNull3;
        Long longOrNull4;
        Long longOrNull5;
        if (annieXLynxView != null) {
            try {
                TimingHandler.ExtraTimingInfo extraTimingInfo = new TimingHandler.ExtraTimingInfo();
                String strLIZ = this.LIZJ.LIZ("open_time");
                long jLongValue5 = 0;
                if (strLIZ != null && (longOrNull5 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
                    jLongValue = longOrNull5.longValue();
                } else {
                    jLongValue = 0;
                }
                extraTimingInfo.mOpenTime = jLongValue;
                String strLIZ2 = this.LIZJ.LIZ("container_init_start");
                if (strLIZ2 != null && (longOrNull4 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ2)) != null) {
                    jLongValue2 = longOrNull4.longValue();
                } else {
                    jLongValue2 = 0;
                }
                extraTimingInfo.mContainerInitStart = jLongValue2;
                String strLIZ3 = this.LIZJ.LIZ("container_init_end");
                if (strLIZ3 != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ3)) != null) {
                    jLongValue3 = longOrNull3.longValue();
                } else {
                    jLongValue3 = 0;
                }
                extraTimingInfo.mContainerInitEnd = jLongValue3;
                String strLIZ4 = this.LIZJ.LIZ("prepare_template_start");
                if (strLIZ4 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ4)) != null) {
                    jLongValue4 = longOrNull2.longValue();
                } else {
                    jLongValue4 = 0;
                }
                extraTimingInfo.mPrepareTemplateStart = jLongValue4;
                String strLIZ5 = this.LIZJ.LIZ("prepare_template_end");
                if (strLIZ5 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ5)) != null) {
                    jLongValue5 = longOrNull.longValue();
                }
                extraTimingInfo.mPrepareTemplateEnd = jLongValue5;
                annieXLynxView.setExtraTiming(extraTimingInfo);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.pe.ble9", "obelolyv", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.LIZJ(th);
            }
        }
    }

    @Override // X.C1EGO
    public final void LJIJI(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZJ.LIZJ(value, key);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EGH(WeakReference<C1EGP> blenderContext, Map<String, String> map) {
        super(blenderContext);
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        this.LIZIZ = map;
        this.LIZJ = new C18BL();
    }

    @Override // X.C1EGO
    public final void LJJJLL(String requestName, String configSource, C358040Du3 c358040Du3) {
        Intrinsics.checkNotNullParameter(requestName, "requestName");
        Intrinsics.checkNotNullParameter(configSource, "configSource");
        C18BL c18bl = this.LIZJ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c18bl.getClass();
        c18bl.LIZ.put(StringsKt__StringsJVMKt.replace$default("request_apiName_end", "apiName", requestName, false, 4, (Object) null), String.valueOf(jCurrentTimeMillis));
        c18bl.LIZ.put("api_config_source", configSource);
        if (c358040Du3 != null) {
            C18BL c18bl2 = this.LIZJ;
            c18bl2.getClass();
            c18bl2.LIZ.put(StringsKt__StringsJVMKt.replace$default("request_apiName_net_detail", "apiName", requestName, false, 4, (Object) null), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(c358040Du3.LIZ.LIZ())));
        }
        String str = Logger.LIZ;
    }
}
