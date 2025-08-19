package X;

import com.bytedance.ies.ugc.aweme.evil.lifecycle.Lifecycle;

/* renamed from: X.0ycS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final /* synthetic */ class C1868690ycS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Lifecycle.Event.values().length];
        LIZ = iArr;
        iArr[Lifecycle.Event.ON_LOAD.ordinal()] = 1;
        iArr[Lifecycle.Event.ON_HIDE.ordinal()] = 2;
        iArr[Lifecycle.Event.ON_SHOW.ordinal()] = 3;
        iArr[Lifecycle.Event.ON_OFFLOAD.ordinal()] = 4;
        iArr[Lifecycle.Event.ON_ANY.ordinal()] = 5;
    }
}
