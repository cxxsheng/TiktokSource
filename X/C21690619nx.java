package X;

import com.baichuan.nb_trade.core.Environment;

/* renamed from: X.19nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public /* synthetic */ class C21690619nx {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Environment.values().length];
        LIZ = iArr;
        try {
            iArr[Environment.PRE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[Environment.TEST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[Environment.ONLINE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
