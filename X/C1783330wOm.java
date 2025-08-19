package X;

import com.lynx.animax.setting.AnimaXSettingValue;

/* renamed from: X.0wOm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1783330wOm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AnimaXSettingValue.SettingType.values().length];
        LIZ = iArr;
        try {
            iArr[AnimaXSettingValue.SettingType.STRING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[AnimaXSettingValue.SettingType.COLLECTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[AnimaXSettingValue.SettingType.BOOLEAN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[AnimaXSettingValue.SettingType.LONG.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[AnimaXSettingValue.SettingType.DOUBLE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
