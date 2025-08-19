package X;

import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.window.shop.search.router.ECWindowSearchParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598810NTw extends BaseViewModel {
    public ECWindowSearchParam a;
    public long b;
    public final Intent c;
    public boolean d;
    public Uri e;

    public final ECWindowSearchParam Yk1() {
        ECWindowSearchParam eCWindowSearchParam = this.a;
        if (eCWindowSearchParam != null) {
            return eCWindowSearchParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchParam");
        return null;
    }

    public C598810NTw() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.b = SystemClock.elapsedRealtime();
        new C612650Ntk(7, false);
        this.c = new Intent();
        this.d = true;
    }
}
