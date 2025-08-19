package X;

import com.bytedance.ug.sdk.deeplink.SchemeType;

/* renamed from: X.19uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final /* synthetic */ class C21729919uI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SchemeType.values().length];
        LIZ = iArr;
        iArr[SchemeType.ALL.ordinal()] = 1;
        iArr[SchemeType.APP_LINK.ordinal()] = 2;
        iArr[SchemeType.SINGLE_SCHEME.ordinal()] = 3;
        iArr[SchemeType.MULTI_SCHEME.ordinal()] = 4;
    }
}
