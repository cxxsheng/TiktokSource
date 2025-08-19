package X;

import com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525710Kco {
    public static final boolean LIZ(INativeStorage iNativeStorage, String str, String str2) {
        Intrinsics.checkNotNullParameter(iNativeStorage, "<this>");
        if (str != null && str.length() != 0 && (iNativeStorage instanceof InterfaceC525700Kcn)) {
            Intrinsics.checkNotNull(str);
            return ((InterfaceC525700Kcn) iNativeStorage).removeBizStorageItem(str, str2);
        }
        return iNativeStorage.removeStorageItem(str2);
    }
}
