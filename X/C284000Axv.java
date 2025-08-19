package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Axv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284000Axv {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Intrinsics.checkNotNull(str);
        if (StringsKt__StringsJVMKt.startsWith$default(str, "{", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(str, "}", false, 2, null)) {
            return true;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "[", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(str, "]", false, 2, null)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015 A[Catch: Exception -> 0x0025, TryCatch #0 {Exception -> 0x0025, blocks: (B:6:0x000d, B:9:0x001a, B:11:0x0020, B:8:0x0015), top: B:16:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LIZIZ(java.lang.String r7) {
        /*
            java.lang.String r2 = "ts"
            boolean r0 = LIZ(r7)
            r5 = 0
            if (r0 != 0) goto Lb
            return r5
        Lb:
            if (r7 == 0) goto L15
            com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil r0 = com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil.INSTANCE     // Catch: java.lang.Exception -> L25
            org.json.JSONObject r1 = r0.getRawSeiJsonObject(r7)     // Catch: java.lang.Exception -> L25
            if (r1 != 0) goto L1a
        L15:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L25
            r1.<init>(r7)     // Catch: java.lang.Exception -> L25
        L1a:
            boolean r0 = r1.has(r2)     // Catch: java.lang.Exception -> L25
            if (r0 == 0) goto L31
            long r5 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getLong(r1, r2)     // Catch: java.lang.Exception -> L25
            return r5
        L25:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.ms.SeiTsUtils"
            java.lang.String r2 = "pasei"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L31:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C284000Axv.LIZIZ(java.lang.String):long");
    }
}
