package X;

import com.bytedance.lynx.hybrid.utils.ViewEventUtils;

/* renamed from: X.0qsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final /* synthetic */ class C1571160qsZ {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[ViewEventUtils.State.values().length];
        LIZ = iArr;
        ViewEventUtils.State state = ViewEventUtils.State.DESTROYED;
        iArr[state.ordinal()] = 1;
        ViewEventUtils.State state2 = ViewEventUtils.State.PAUSED;
        iArr[state2.ordinal()] = 2;
        ViewEventUtils.State state3 = ViewEventUtils.State.RESUMED;
        iArr[state3.ordinal()] = 3;
        int[] iArr2 = new int[ViewEventUtils.State.values().length];
        LIZIZ = iArr2;
        iArr2[state2.ordinal()] = 1;
        iArr2[state3.ordinal()] = 2;
        int[] iArr3 = new int[ViewEventUtils.State.values().length];
        LIZJ = iArr3;
        iArr3[state.ordinal()] = 1;
        iArr3[state2.ordinal()] = 2;
        iArr3[state3.ordinal()] = 3;
    }
}
