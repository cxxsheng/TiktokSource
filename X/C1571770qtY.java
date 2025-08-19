package X;

import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qtY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571770qtY extends BaseSdkServiceManager {
    public static final C1571770qtY a = new C1571770qtY();

    @Override // com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager
    public final <T> T getService(Class<T> cls, Object obj) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        T t2 = (T) super.getService(cls, obj);
        if (t2 == null) {
            return (T) BDASdkServiceManager.Companion.getService(cls, obj);
        }
        return t2;
    }
}
