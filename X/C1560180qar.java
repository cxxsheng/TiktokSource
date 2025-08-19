package X;

import com.bytedance.geckox.GeckoGlobalConfig;

/* renamed from: X.0qar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final /* synthetic */ class C1560180qar {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GeckoGlobalConfig.ENVType.values().length];
        LIZ = iArr;
        iArr[GeckoGlobalConfig.ENVType.DEV.ordinal()] = 1;
        iArr[GeckoGlobalConfig.ENVType.PROD.ordinal()] = 2;
        iArr[GeckoGlobalConfig.ENVType.BOE.ordinal()] = 3;
    }
}
