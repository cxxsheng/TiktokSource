package X;

import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.datasource.ECStoreDataSource;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NWu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599570NWu implements InterfaceC599590NWw {
    public final ECStoreDataSource LIZ = new ECStoreDataSource();

    @Override // X.InterfaceC599590NWw
    public final Observable<ECStoreHomeTabResponseTabkit> LIZ(ECStoreParam storeParam, int i, String path) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ.getClass();
        return ECStoreDataSource.LJIIIZ(storeParam, i, path);
    }

    @Override // X.InterfaceC599590NWw
    public final Observable<ECShopHeadInfoBlock> LIZIZ(ECStoreParam storeParam, int i, String path) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ.getClass();
        return ECStoreDataSource.LJIIIIZZ(storeParam, i, path);
    }
}
