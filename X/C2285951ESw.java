package X;

import com.lynx.smartrefresh.layout.constant.RefreshState;

/* renamed from: X.1ESw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public /* synthetic */ class C2285951ESw {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RefreshState.values().length];
        LIZ = iArr;
        try {
            iArr[RefreshState.None.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[RefreshState.PullDownToRefresh.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
