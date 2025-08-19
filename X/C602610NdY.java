package X;

import com.bytedance.android.ec.store.common.datachannel.ECSShopSourceMethod;
import com.bytedance.android.ec.store.common.datachannel.ECShopStoreType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602610NdY {
    public final ECShopStoreType LIZ;
    public final ECSShopSourceMethod LIZIZ;

    public C602610NdY(ECShopStoreType store_type, ECSShopSourceMethod source_method) {
        Intrinsics.checkNotNullParameter(store_type, "store_type");
        Intrinsics.checkNotNullParameter(source_method, "source_method");
        this.LIZ = store_type;
        this.LIZIZ = source_method;
    }
}
