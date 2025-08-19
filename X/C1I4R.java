package X;

import com.bytedance.wave.core.DispatchPath;

/* renamed from: X.1I4R, reason: invalid class name */
/* loaded from: classes49.dex */
public final /* synthetic */ class C1I4R {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DispatchPath.values().length];
        LIZ = iArr;
        iArr[DispatchPath.RUNNABLE.ordinal()] = 1;
        iArr[DispatchPath.ALL.ordinal()] = 2;
        iArr[DispatchPath.OUTER.ordinal()] = 3;
        iArr[DispatchPath.CHILD.ordinal()] = 4;
    }
}
