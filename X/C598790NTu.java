package X;

import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NTu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598790NTu extends BaseViewModel {
    public ECShopSearchParam a;
    public long b;
    public final Intent c;
    public boolean d;
    public Uri e;

    public final ECShopSearchParam Yk1() {
        ECShopSearchParam eCShopSearchParam = this.a;
        if (eCShopSearchParam != null) {
            return eCShopSearchParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchParam");
        return null;
    }

    public C598790NTu() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.b = SystemClock.elapsedRealtime();
        new C602430NdG(7, false);
        this.c = new Intent();
        this.d = true;
    }
}
