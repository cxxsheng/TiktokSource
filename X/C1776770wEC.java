package X;

import android.graphics.Bitmap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wEC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776770wEC {
    public final Bitmap LIZ;
    public final Pair<Integer, Integer> LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public C1776770wEC(Bitmap bitmap, Pair<Integer, Integer> targetRatio, boolean z, int i, int i2) {
        Intrinsics.checkNotNullParameter(targetRatio, "targetRatio");
        this.LIZ = bitmap;
        this.LIZIZ = targetRatio;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
