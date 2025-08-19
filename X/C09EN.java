package X;

import androidx.lifecycle.Lifecycle;

/* renamed from: X.09EN, reason: invalid class name */
/* loaded from: classes45.dex */
public final /* synthetic */ class C09EN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Lifecycle.Event.values().length];
        LIZ = iArr;
        iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
        iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
        iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
        iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
        iArr[Lifecycle.Event.ON_STOP.ordinal()] = 5;
        iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
        iArr[Lifecycle.Event.ON_ANY.ordinal()] = 7;
    }
}
