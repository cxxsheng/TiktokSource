package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryInfo;

/* renamed from: X.0GGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416950GGk {
    public static final C416940GGj LIZIZ(AigcRetryInfo aigcRetryInfo) {
        if (aigcRetryInfo == null) {
            return null;
        }
        return new C416940GGj(aigcRetryInfo.getImageRetryResourceListImpl(), aigcRetryInfo.getReqJsonImpl(), aigcRetryInfo.getRetryTaskIdImpl());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022 A[PHI: r1 r2 r3
      0x0022: PHI (r1v3 int) = (r1v1 int), (r1v4 int) binds: [B:12:0x0020, B:17:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x0022: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:12:0x0020, B:17:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x0022: PHI (r3v4 java.lang.String) = (r3v2 java.lang.String), (r3v5 java.lang.String) binds: [B:12:0x0020, B:17:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0028 A[PHI: r2 r3
      0x0028: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:9:0x0016, B:7:0x0010] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r3v5 java.lang.String) = (r3v1 java.lang.String), (r3v6 java.lang.String) binds: [B:9:0x0016, B:7:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0012 A[PHI: r2 r3
      0x0012: PHI (r2v0 java.lang.String) = (r2v5 java.lang.String), (r2v6 java.lang.String) binds: [B:7:0x0010, B:5:0x000c] A[DONT_GENERATE, DONT_INLINE]
      0x0012: PHI (r3v1 java.lang.String) = (r3v6 java.lang.String), (r3v7 java.lang.String) binds: [B:7:0x0010, B:5:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C0GID LIZ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail r5) {
        /*
            X.0GID r4 = new X.0GID
            if (r5 == 0) goto L2c
            java.lang.String r3 = r5.getToastContentyImpl()
            java.lang.String r2 = r5.getButtonContentImpl()
            if (r2 != 0) goto L12
        Le:
            java.lang.String r2 = "重试"
            if (r5 == 0) goto L28
        L12:
            java.lang.Integer r0 = r5.getRetryPolicyImpl()
            if (r0 == 0) goto L28
            int r1 = r0.intValue()
        L1c:
            java.lang.String r0 = r5.getRetrySceneImpl()
            if (r0 != 0) goto L24
        L22:
            java.lang.String r0 = ""
        L24:
            r4.<init>(r3, r2, r1, r0)
            return r4
        L28:
            r1 = 1
            if (r5 == 0) goto L22
            goto L1c
        L2c:
            r3 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C416950GGk.LIZ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail):X.0GID");
    }
}
