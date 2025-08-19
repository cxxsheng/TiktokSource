package X;

import com.ttnet.org.chromium.base.Callback;
import com.ttnet.org.chromium.base.Promise;

/* renamed from: X.0HUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C446180HUv implements Callback {
    public final /* synthetic */ Promise a;

    public /* synthetic */ C446180HUv(Promise promise) {
        this.a = promise;
    }

    @Override // com.ttnet.org.chromium.base.Callback
    public final /* synthetic */ Runnable bind(Object obj) {
        return Callback.CC.$default$bind(this, obj);
    }

    @Override // com.ttnet.org.chromium.base.Callback
    public final void onResult(Object obj) {
        this.a.reject((Exception) obj);
    }
}
