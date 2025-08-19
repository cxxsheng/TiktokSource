package X;

import com.bytedance.ies.ugc.aweme.evil.lifecycle.Lifecycle;

/* renamed from: X.0ycP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final /* synthetic */ class C1868660ycP {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[Lifecycle.State.values().length];
        LIZ = iArr;
        Lifecycle.State state = Lifecycle.State.LOADED;
        iArr[state.ordinal()] = 1;
        Lifecycle.State state2 = Lifecycle.State.SHOWED;
        iArr[state2.ordinal()] = 2;
        Lifecycle.State.values();
        Lifecycle.State.UNLOADED.ordinal();
        state.ordinal();
        int[] iArr2 = new int[Lifecycle.State.values().length];
        LIZIZ = iArr2;
        iArr2[Lifecycle.State.INITIALIZED.ordinal()] = 1;
        iArr2[state.ordinal()] = 2;
        Lifecycle.State.values();
        state.ordinal();
        state2.ordinal();
    }
}
