package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.setting.StartPageAbConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0myU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421070myU {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0018 A[PHI: r2
      0x0018: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:10:0x0016, B:8:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZIZ(com.bytedance.android.live.broadcast.api.model.PreviewSourceParam r4) {
        /*
            boolean r0 = com.bytedance.android.livesdk.config.setting.StartPageAbConfig.LIZLLL()
            java.lang.String r3 = ""
            if (r0 != 0) goto Ld
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r3)
            return r0
        Ld:
            if (r4 == 0) goto L15
            java.lang.String r2 = r4.getQuickLiveSource()
            if (r2 != 0) goto L18
        L15:
            r2 = r3
            if (r4 == 0) goto L1f
        L18:
            java.lang.String r0 = r4.getQuickStartBizParams()
            if (r0 == 0) goto L1f
            r3 = r0
        L1f:
            int r1 = r2.length()
            r0 = 0
            if (r1 != 0) goto L2c
            java.lang.String r3 = LIZ(r0)
            java.lang.String r2 = "normal_live"
        L2c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "pre request with: "
            r1.append(r0)
            r1.append(r2)
            r0 = 32
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PreInitFragmentContext"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1421070myU.LIZIZ(com.bytedance.android.live.broadcast.api.model.PreviewSourceParam):kotlin.Pair");
    }

    public static String LIZ(boolean z) {
        Object objCreateFailure;
        try {
            Lazy lazy = StartPageAbConfig.LIZ;
            C458601jh c458601jh = C458601jh.LIZ;
            HashMap<String, Object> value = c458601jh.getValue();
            if (value == null) {
                value = new HashMap<>();
            }
            if (!(!value.isEmpty())) {
                objCreateFailure = "";
            } else {
                Pair[] pairArr = new Pair[1];
                HashMap<String, Object> value2 = c458601jh.getValue();
                if (value2 == null) {
                    value2 = new HashMap<>();
                }
                pairArr[0] = TuplesKt.to("ab_test_param", value2);
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                if (C1421080myV.LIZ.getValue().intValue() > 0 && z) {
                    mapHashMapOf.put("is_full_page", Boolean.TRUE);
                    ALogger.i("PreInitFragmentContext", "add restart key");
                }
                objCreateFailure = GsonHelper.get().toJson(mapHashMapOf);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.vie1.QuickSourceAndBizParamsUtil", "getDefaultQuickStartBizParams", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static void LIZJ(PreviewSourceParam previewSourceParam, boolean z) {
        if (previewSourceParam == null) {
            return;
        }
        String quickLiveSource = previewSourceParam.getQuickLiveSource();
        if (quickLiveSource == null || quickLiveSource.length() == 0) {
            previewSourceParam.setQuickLiveSource("normal_live");
            previewSourceParam.setQuickStartBizParams(LIZ(z));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startlivescene with: ");
        String quickLiveSource2 = previewSourceParam.getQuickLiveSource();
        String str = "";
        if (quickLiveSource2 == null) {
            quickLiveSource2 = "";
        }
        sb.append(quickLiveSource2);
        sb.append(' ');
        String quickStartBizParams = previewSourceParam.getQuickStartBizParams();
        if (quickStartBizParams != null) {
            str = quickStartBizParams;
        }
        sb.append(str);
        ALogger.i("NewStartLiveFragmentTag", StringBuilderCache.release(sb));
    }
}
