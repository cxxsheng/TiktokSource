package X;

import com.scwang.smartrefresh.layout.constant.RefreshState;

/* renamed from: X.0O8O, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0O8O {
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
