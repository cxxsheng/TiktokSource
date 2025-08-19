package X;

import com.bytedance.ies.xbridge.api.IBizNativeStorage;
import com.bytedance.ies.xbridge.api.INativeStorage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525640Kch {
    public static final Object LIZ(INativeStorage iNativeStorage, String str, String str2) {
        Intrinsics.checkNotNullParameter(iNativeStorage, "<this>");
        if (str != null && str.length() != 0 && (iNativeStorage instanceof IBizNativeStorage)) {
            Intrinsics.checkNotNull(str);
            return ((IBizNativeStorage) iNativeStorage).getBizStorageItem(str, str2);
        }
        return iNativeStorage.getStorageItem(str2);
    }

    public static final boolean LIZIZ(INativeStorage iNativeStorage, String str, String str2) {
        Intrinsics.checkNotNullParameter(iNativeStorage, "<this>");
        if (str != null && str.length() != 0 && (iNativeStorage instanceof IBizNativeStorage)) {
            Intrinsics.checkNotNull(str);
            return ((IBizNativeStorage) iNativeStorage).removeBizStorageItem(str, str2);
        }
        return iNativeStorage.removeStorageItem(str2);
    }

    public static final boolean LIZJ(INativeStorage iNativeStorage, String str, String str2, Object obj) {
        Intrinsics.checkNotNullParameter(iNativeStorage, "<this>");
        if (str != null && str.length() != 0 && (iNativeStorage instanceof IBizNativeStorage)) {
            Intrinsics.checkNotNull(str);
            return ((IBizNativeStorage) iNativeStorage).setBizStorageItem(str, str2, obj);
        }
        return iNativeStorage.setStorageItem(str2, obj);
    }
}
