package X;

import com.ss.android.ugc.aweme.R;

/* renamed from: X.0hRq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208630hRq extends C791730Uuu {
    public final int a;
    public final boolean b;
    public final int c;

    public C1208630hRq() {
        this(0, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1208630hRq(int i, int i2) {
        boolean z;
        i = (i2 & 1) != 0 ? R.layout.__res_0x7f0d01fd : i;
        if ((i2 & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(i, z, (i2 & 4) != 0 ? R.color.transparent : 0);
    }

    public C1208630hRq(int i, boolean z, int i2) {
        this.a = i;
        this.b = z;
        this.c = i2;
    }
}
