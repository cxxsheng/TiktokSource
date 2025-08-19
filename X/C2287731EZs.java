package X;

import com.scwang.smartrefresh.layout.constant.RefreshState;

/* renamed from: X.1EZs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public /* synthetic */ class C2287731EZs {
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
        try {
            LIZ[RefreshState.PullUpToLoad.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[RefreshState.PullDownCanceled.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[RefreshState.PullUpCanceled.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            LIZ[RefreshState.ReleaseToRefresh.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            LIZ[RefreshState.ReleaseToLoad.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            LIZ[RefreshState.ReleaseToTwoLevel.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            LIZ[RefreshState.RefreshReleased.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            LIZ[RefreshState.LoadReleased.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            LIZ[RefreshState.Refreshing.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            LIZ[RefreshState.Loading.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            LIZ[RefreshState.RefreshFinish.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            LIZ[RefreshState.LoadFinish.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            LIZ[RefreshState.TwoLevelReleased.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            LIZ[RefreshState.TwoLevelFinish.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            LIZ[RefreshState.TwoLevel.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
    }
}
