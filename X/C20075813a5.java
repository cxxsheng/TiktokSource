package X;

import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13a5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20075813a5 {
    public final C13ZX LIZ;
    public final TreeMap<Double, String> LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3 A[PHI: r2 r3 r10 r12
      0x00a3: PHI (r2v17 int) = (r2v13 int), (r2v19 int) binds: [B:65:0x010d, B:32:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x00a3: PHI (r3v16 int) = (r3v12 int), (r3v18 int) binds: [B:65:0x010d, B:32:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x00a3: PHI (r10v8 int) = (r10v4 int), (r10v10 int) binds: [B:65:0x010d, B:32:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x00a3: PHI (r12v9 int) = (r12v5 int), (r12v11 int) binds: [B:65:0x010d, B:32:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0116 A[PHI: r2 r3 r10 r12
      0x0116: PHI (r2v15 int) = (r2v13 int), (r2v13 int), (r2v19 int), (r2v19 int) binds: [B:64:0x010b, B:65:0x010d, B:31:0x009f, B:32:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r3v14 int) = (r3v12 int), (r3v12 int), (r3v18 int), (r3v18 int) binds: [B:64:0x010b, B:65:0x010d, B:31:0x009f, B:32:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r10v6 int) = (r10v4 int), (r10v4 int), (r10v10 int), (r10v10 int) binds: [B:64:0x010b, B:65:0x010d, B:31:0x009f, B:32:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r12v6 int) = (r12v5 int), (r12v5 int), (r12v11 int), (r12v11 int) binds: [B:64:0x010b, B:65:0x010d, B:31:0x009f, B:32:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LIZIZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20075813a5.LIZIZ():org.json.JSONObject");
    }

    public C20075813a5(C13ZX vpsi) {
        Intrinsics.checkNotNullParameter(vpsi, "vpsi");
        this.LIZ = vpsi;
        this.LIZIZ = new TreeMap<>();
    }

    public final void LIZ(long j, String str) {
        if (j > 0 && str.length() != 0) {
            double d = j;
            while (this.LIZIZ.containsKey(Double.valueOf(d))) {
                d += 0.1d;
            }
            this.LIZIZ.put(Double.valueOf(d), str);
        }
    }
}
