package X;

import com.ixigua.nestedswiperefreshlayout.TouchEventHelper;

/* renamed from: X.1Eog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public /* synthetic */ class C2296911Eog {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TouchEventHelper.State.values().length];
        LIZ = iArr;
        try {
            iArr[TouchEventHelper.State.NOTHING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[TouchEventHelper.State.REFRESHING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[TouchEventHelper.State.LOADING_MORE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
