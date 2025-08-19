package X;

import com.bytedance.android.ec.yata.store.frontier.FrontierMessageHandleType;

/* renamed from: X.0E6V, reason: invalid class name */
/* loaded from: classes53.dex */
public final /* synthetic */ class C0E6V {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[FrontierMessageHandleType.values().length];
        LIZ = iArr;
        FrontierMessageHandleType frontierMessageHandleType = FrontierMessageHandleType.CACHE;
        iArr[frontierMessageHandleType.ordinal()] = 1;
        FrontierMessageHandleType frontierMessageHandleType2 = FrontierMessageHandleType.CACHE_AND_CONSUME;
        iArr[frontierMessageHandleType2.ordinal()] = 2;
        int[] iArr2 = new int[FrontierMessageHandleType.values().length];
        LIZIZ = iArr2;
        iArr2[frontierMessageHandleType.ordinal()] = 1;
        iArr2[FrontierMessageHandleType.DISCARD.ordinal()] = 2;
        iArr2[frontierMessageHandleType2.ordinal()] = 3;
    }
}
