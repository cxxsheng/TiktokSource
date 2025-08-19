package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1IOt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386801IOt {
    public static final void LIZ(C2386751IOo c2386751IOo, int i, int i2) {
        int i3 = 1 << i;
        int i4 = c2386751IOo.LJI;
        if ((i4 & i3) == 0) {
            c2386751IOo.LJI = i4 | i3;
            c2386751IOo.LIZJ[(c2386751IOo.LIZLLL - c2386751IOo.LIZLLL().LIZ) + i] = i2;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Already pushed argument ");
        sb.append(c2386751IOo.LIZLLL().LIZIZ(i));
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public static final <T> void LIZIZ(C2386751IOo c2386751IOo, int i, T t2) {
        int i2 = 1 << i;
        int i3 = c2386751IOo.LJII;
        if ((i3 & i2) == 0) {
            c2386751IOo.LJII = i3 | i2;
            c2386751IOo.LJ[(c2386751IOo.LJFF - c2386751IOo.LIZLLL().LIZIZ) + i] = t2;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Already pushed argument ");
        sb.append(c2386751IOo.LIZLLL().LIZJ(i));
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
