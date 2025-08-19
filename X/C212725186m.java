package X;

import com.google.common.collect.AbstractIterator;

/* renamed from: X.186m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public /* synthetic */ class C212725186m {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AbstractIterator.State.values().length];
        LIZ = iArr;
        try {
            iArr[AbstractIterator.State.DONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[AbstractIterator.State.READY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
