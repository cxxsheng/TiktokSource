package X;

import com.facebook.imagepipeline.common.ResizeOptions;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0QMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C673410QMu {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final ResizeOptions LIZIZ(int i, int i2, boolean z) {
        int i3 = C673240QMd.LIZ;
        if (i3 == 0) {
            i3 = C673240QMd.LIZIZ.getInt("album_cell_width_key", 0);
            C673240QMd.LIZ = i3;
        }
        return LIZ(i, i2, i3, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.imagepipeline.common.ResizeOptions LIZ(int r6, int r7, int r8, boolean r9) {
        /*
            if (r8 != 0) goto Lc
            if (r6 <= 0) goto L56
            if (r7 <= 0) goto L56
            com.facebook.imagepipeline.common.ResizeOptions r0 = new com.facebook.imagepipeline.common.ResizeOptions
            r0.<init>(r6, r7)
            return r0
        Lc:
            if (r6 <= 0) goto L56
            if (r7 <= 0) goto L56
            r4 = 4605380978949069210(0x3fe999999999999a, double:0.8)
            if (r9 != 0) goto L53
            int r7 = r7 * r8
            int r7 = r7 / r6
            r2 = 4603579539098121011(0x3fe3333333333333, double:0.6)
            if (r8 < r7) goto L4d
            double r0 = (double) r8
            double r0 = r0 * r2
            int r8 = (int) r0
            double r0 = (double) r7
            double r0 = r0 * r4
        L25:
            int r3 = (int) r0
        L26:
            r1 = 512(0x200, float:7.175E-43)
            if (r8 > 0) goto L2c
            r8 = 512(0x200, float:7.175E-43)
        L2c:
            r0 = 384(0x180, float:5.38E-43)
            if (r3 > 0) goto L32
            r3 = 384(0x180, float:5.38E-43)
        L32:
            com.facebook.imagepipeline.common.ResizeOptions r2 = new com.facebook.imagepipeline.common.ResizeOptions
            r2.<init>(r8, r3)
            boolean r0 = X.C1887840z7L.isImageBigEnough(r1, r0, r2)
            if (r0 == 0) goto L58
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canProvideImageForSize return true for "
            r1.append(r0)
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r2
        L4d:
            double r0 = (double) r8
            double r0 = r0 * r4
            int r8 = (int) r0
            double r0 = (double) r7
            double r0 = r0 * r2
            goto L25
        L53:
            double r0 = (double) r8
            double r0 = r0 * r4
            int r8 = (int) r0
        L56:
            r3 = r8
            goto L26
        L58:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canProvideImageForSize return false for "
            r1.append(r0)
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C673410QMu.LIZ(int, int, int, boolean):com.facebook.imagepipeline.common.ResizeOptions");
    }
}
