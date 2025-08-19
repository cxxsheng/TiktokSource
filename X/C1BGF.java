package X;

import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimConfig;

/* renamed from: X.1BGF, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BGF extends DetailFeedAnimConfig {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final int LJ;

    public C1BGF() {
        this(0, null, null, null, 31);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BGF(int i, Integer num, Integer num2, Integer num3, int i2) {
        super(0);
        num = (i2 & 1) != 0 ? null : num;
        num2 = (i2 & 2) != 0 ? null : num2;
        num3 = (i2 & 8) != 0 ? null : num3;
        i = (i2 & 16) != 0 ? 0 : i;
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = null;
        this.LIZLLL = num3;
        this.LJ = i;
    }
}
