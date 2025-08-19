package X;

import com.ss.android.ugc.aweme.miniapp_api.api.MicroAppApi;
import java.util.concurrent.Callable;

/* renamed from: X.12qK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class CallableC19921712qK<V> implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ C19922012qN d;

    public CallableC19921712qK(int i, int i2, int i3, C19922012qN c19922012qN) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = c19922012qN;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return MicroAppApi.getLandingPageMiniAppList(this.a, this.b, this.c, this.d.b);
    }
}
