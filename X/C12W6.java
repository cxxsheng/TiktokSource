package X;

import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.ss.android.ad.applinksdk.constant.AppLinkSettingValues;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12W6, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12W6 extends BaseSdkServiceManager {
    public static final C12W6 a = new C12W6();

    @Override // com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager
    public final <T> T getService(Class<T> cls, Object obj) {
        T t2;
        Intrinsics.checkNotNullParameter(cls, "cls");
        if (((Boolean) AppLinkSettingValues.LIZLLL.getValue()).booleanValue() && (t2 = (T) BDASdkServiceManager.Companion.getService(cls, obj)) != null) {
            return t2;
        }
        return (T) super.getService(cls, obj);
    }
}
