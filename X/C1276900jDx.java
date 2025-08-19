package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276900jDx {
    public final long[] LIZ;
    public boolean LIZIZ;
    public InterfaceC1276910jDy LIZJ;
    public InterfaceC1017640cTn LIZLLL;
    public boolean LJ;
    public String LJFF;
    public final Context LJI;

    public C1276900jDx(Context context) {
        this.LJI = context;
        long[] jArr = new long[8];
        int i = 0;
        do {
            jArr[i] = 0;
            i++;
        } while (i < 8);
        this.LIZ = jArr;
        this.LIZIZ = true;
        this.LIZJ = new C534780KrR();
    }

    public final void LIZ(int i) {
        if (i <= 255 && i >= 0) {
            int i2 = i >>> 5;
            long[] jArr = this.LIZ;
            jArr[i2] = jArr[i2] | (1 << (i & 31));
            this.LIZIZ = false;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Resource must in [0x00, 0xff], you are now set ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
