package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598860rbF {
    public final String LIZ;
    public final boolean LIZIZ;
    public final IImageModel LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final long LJFF;
    public final String LJI;
    public final boolean LJII;
    public Bitmap LJIIIIZZ;
    public long LJIIIZ;
    public final String LJIIJ;

    public C1598860rbF(String giftUniqueKey, boolean z, IImageModel iImageModel, String giftDescription, int i, long j, String giftComboCount, boolean z2) {
        Intrinsics.checkNotNullParameter(giftUniqueKey, "giftUniqueKey");
        Intrinsics.checkNotNullParameter(giftDescription, "giftDescription");
        Intrinsics.checkNotNullParameter(giftComboCount, "giftComboCount");
        this.LIZ = giftUniqueKey;
        this.LIZIZ = z;
        this.LIZJ = iImageModel;
        this.LIZLLL = giftDescription;
        this.LJ = i;
        this.LJFF = j;
        this.LJI = giftComboCount;
        this.LJII = z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uniqueKey: ");
        sb.append(giftUniqueKey);
        sb.append(", desc: ");
        sb.append(giftDescription);
        sb.append(", combo: ");
        sb.append(giftComboCount);
        sb.append(", big: ");
        sb.append(z2);
        this.LJIIJ = StringBuilderCache.release(sb);
    }
}
