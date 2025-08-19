package X;

import Y.ACallableS4S1000000_12;
import Y.AContinuationS666S0100000_17;
import android.text.TextUtils;
import bolts.Task;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SH1, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SH1 {
    @JvmStatic
    public static boolean LIZJ(float[] fArr) {
        if (fArr == null || fArr.length == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean LIZIZ(java.lang.String r7) {
        /*
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.HashMap<java.lang.String, com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean> r4 = X.C0SH0.LJII
            java.lang.Object r0 = r4.get(r7)
            com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean r0 = (com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean) r0
            if (r0 == 0) goto L14
            com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean r0 = X.C0SH0.LIZIZ(r0)
            return r0
        L14:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.1AOH r0 = r0.LJLJLLL()
            r1 = 0
            int r6 = r0.LJJJJZI(r1, r7)
            r0 = -1
            if (r6 > r0) goto L25
            return r1
        L25:
            r0 = 90000(0x15f90, float:1.26117E-40)
            if (r6 <= r0) goto L2b
            return r1
        L2b:
            r5 = 2000(0x7d0, float:2.803E-42)
            if (r6 <= 0) goto L4c
            X.0SH0 r0 = X.C0SH0.LJI
            int r3 = r0.LIZLLL
            if (r3 <= 0) goto L4c
            int r2 = r0.LIZ
            int r1 = r0.LIZIZ
            int r2 = r2 + r1
            if (r2 <= 0) goto L4c
            int r0 = r0.LJ
            int r0 = r0 + r1
            int r0 = r0 / r2
            float r2 = (float) r0
            r0 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 * r0
            float r1 = (float) r6
            float r1 = r1 * r0
            float r0 = (float) r3
            float r1 = r1 / r0
            float r2 = r2 * r1
            int r1 = (int) r2
            if (r1 >= r5) goto L4e
        L4c:
            r1 = 2000(0x7d0, float:2.803E-42)
        L4e:
            r0 = 0
            com.ss.android.ttve.model.VEMusicWaveBean r0 = com.ss.android.vesdk.VEUtils.getMusicWaveData(r7, r0, r1)
            com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean r1 = X.C0SH0.LIZJ(r0)
            com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean r0 = X.C0SH0.LIZIZ(r1)
            r4.put(r7, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SH1.LIZIZ(java.lang.String):com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean");
    }

    @JvmStatic
    public static AVMusicWaveBean LIZ(String str, boolean z, C0SH4 c0sh4) {
        if (z) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Intrinsics.checkNotNull(str);
            return LIZIZ(str);
        }
        Task.callInBackground(new ACallableS4S1000000_12(str, 4)).continueWith(new AContinuationS666S0100000_17(c0sh4, 6), Task.UI_THREAD_EXECUTOR);
        return null;
    }
}
