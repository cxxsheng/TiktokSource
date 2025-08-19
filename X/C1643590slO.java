package X;

import com.bytedance.android.livesdk.gift.model.IGift;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0slO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643590slO {
    public final long LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public final long LJ;
    public String LJFF;
    public final int LJI;

    public C1643590slO(IGift gift, int i, long j, int i2) {
        Intrinsics.checkNotNullParameter(gift, "gift");
        long id = gift.getId();
        int diamondCount = gift.getDiamondCount();
        String sortExtra = gift.getSortExtra();
        this.LIZ = id;
        this.LIZIZ = diamondCount;
        this.LIZJ = i;
        this.LIZLLL = 0;
        this.LJ = j;
        this.LJFF = sortExtra;
        this.LJI = i2;
    }
}
