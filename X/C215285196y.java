package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;

/* renamed from: X.196y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215285196y {
    public final float LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    public C215285196y() {
        float f = 0.0f;
        this(f, f, f, f, NitaOptAB.OPEN_ALL);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C215285196y(float f, float f2, float f3, float f4, int i) {
        int i2;
        int i3;
        int i4;
        float f5 = f4;
        float f6 = f3;
        float f7 = f2;
        float f8 = (i & 1) != 0 ? 36.0f : f;
        if ((i & 2) != 0) {
            i2 = R.color.ConstTextInverse;
        } else {
            i2 = 0;
        }
        if ((i & 4) != 0) {
            i3 = R.color.__res_0x7f060097;
        } else {
            i3 = 0;
        }
        if ((i & 8) != 0) {
            i4 = R.color.ConstTextInverse;
        } else {
            i4 = 0;
        }
        this(f8, (i & 16) != 0 ? 16.0f : f7, (i & 32) != 0 ? 16.0f : f6, (i & 64) != 0 ? 4.0f : f5, i2, i3, i4);
    }

    public C215285196y(float f, float f2, float f3, float f4, int i, int i2, int i3) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = f2;
        this.LJFF = f3;
        this.LJI = f4;
    }
}
