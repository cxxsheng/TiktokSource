package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0TIJ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TIJ {
    @JvmStatic
    public static final boolean LIZIZ(int i) {
        try {
            int[] iArr = (int[]) SettingsManager.getInstance().getValueSafely("activity_publish_landing_nearby", int[].class, null);
            if (iArr != null) {
                return ArraysKt___ArraysKt.contains(iArr, i);
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.act.act53", "lannea", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r16) {
        /*
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0JWy r0 = r0.getAccountService()
            X.0TIK r0 = r0.getCurrentUser()
            r2 = 1
            r4 = 0
            r3 = r16
            if (r0 == 0) goto L4d
            boolean r0 = r0.isSecret()
            if (r0 != r2) goto L4d
        L18:
            r0 = 0
        L19:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L4c
            r1.booleanValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.ss.ugc.aweme.commerce.NearbyModel r4 = r3.nearbyModel
            if (r4 != 0) goto L43
            com.ss.ugc.aweme.commerce.NearbyModel r4 = new com.ss.ugc.aweme.commerce.NearbyModel
            r5 = 0
            r11 = 0
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
            r6 = r5
            r7 = r5
            r8 = r5
            r9 = r5
            r10 = r5
            r12 = r5
            r13 = r5
            r15 = r5
            r16 = r5
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L43:
            r4.setTc21VideoLandingNearby(r2)
            r3.nearbyModel = r4
            boolean r4 = r1.booleanValue()
        L4c:
            return r4
        L4d:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            com.ss.android.ugc.aweme.port.in.IPublishService r0 = r0.LJJJJIZL()
            r0.getClass()
            X.1IsM r0 = X.C2401111IsM.LIZIZ
            boolean r0 = r0.LLLILZJ()
            if (r0 == 0) goto L18
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r3.getEditContextModel()
            int r0 = r0.getActivityVideoType()
            boolean r0 = LIZIZ(r0)
            if (r0 == 0) goto L18
            int r1 = r3.getPrivateType()
            r0 = 2
            if (r1 == r0) goto L18
            if (r1 == r2) goto L18
            r0 = 1
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TIJ.LIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):boolean");
    }
}
