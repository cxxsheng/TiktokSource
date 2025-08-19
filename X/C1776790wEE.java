package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.closefriends.moment3.utils.FillStrategy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wEE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776790wEE {
    public final Bitmap LIZ;
    public final Pair<Integer, Integer> LIZIZ;
    public final FillStrategy LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final int LJFF;

    public C1776790wEE(Bitmap bitmap, Pair targetRatio, FillStrategy fillStrategy, boolean z) {
        Intrinsics.checkNotNullParameter(targetRatio, "targetRatio");
        Intrinsics.checkNotNullParameter(fillStrategy, "fillStrategy");
        this.LIZ = bitmap;
        this.LIZIZ = targetRatio;
        this.LIZJ = fillStrategy;
        this.LIZLLL = z;
        this.LJ = 2;
        this.LJFF = 150;
    }
}
