package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_preview_setting_fetch_opt")
/* renamed from: X.0ZRg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903890ZRg {
    public static final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "live_preview_setting_fetch_opt", 31744, false);

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020 A[PHI: r0
      0x0020: PHI (r0v5 java.lang.Object) = (r0v4 java.lang.Object), (r0v10 java.lang.Object) binds: [B:12:0x002b, B:7:0x001e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZ(java.lang.Object r1, java.lang.String r2) {
        /*
            java.lang.String r0 = "settingKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "defaultValue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = X.C903890ZRg.LIZ
            if (r0 == 0) goto L21
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZ
            java.lang.Class<X.0a5L> r0 = X.InterfaceC925600a5L.class
            X.0698 r0 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZIZ(r0)
            X.0a5L r0 = (X.InterfaceC925600a5L) r0
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r0.getLiveSettingValue(r2, r1)
            if (r0 == 0) goto L2e
        L20:
            return r0
        L21:
            com.bytedance.android.livesdkapi.service.ILiveService r0 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r0.getLiveSettingValue(r2, r1)
            if (r0 != 0) goto L20
            return r1
        L2e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C903890ZRg.LIZ(java.lang.Object, java.lang.String):java.lang.Object");
    }
}
