package X;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1601520rfX {
    public ArrayList<Integer> LIZ;
    public final ArrayList<AbstractC1601710rfq> LIZIZ;
    public final int[] LIZJ;
    public final int LIZLLL;
    public final int[] LJ;

    public C1601520rfX(C1600980ref initialConfig) {
        Intrinsics.checkNotNullParameter(initialConfig, "initialConfig");
        this.LIZ = new ArrayList<>();
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = new int[]{3, 9};
        this.LIZLLL = RangesKt___RangesKt.random(new IntRange(18, 36), Random.Default);
        this.LJ = new int[]{3, 9, 0, 6, 2, 4, 8, 10, 1, 5, 7, 11};
        int i = 0;
        do {
            this.LIZIZ.add(new C1601530rfY(i));
            i++;
        } while (i < 12);
    }
}
