package X;

import com.ss.ugc.live.barrage.barrage.AbsBarrage;

/* renamed from: X.0rod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final /* synthetic */ class C1607160rod {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AbsBarrage.State.values().length];
        LIZ = iArr;
        iArr[AbsBarrage.State.CREATED.ordinal()] = 1;
        iArr[AbsBarrage.State.ADDED.ordinal()] = 2;
        iArr[AbsBarrage.State.PREPARING.ordinal()] = 3;
        iArr[AbsBarrage.State.VISIBLE.ordinal()] = 4;
        iArr[AbsBarrage.State.HIDDEN.ordinal()] = 5;
    }
}
