package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bZN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC982660bZN implements InterfaceC984800bcp {
    public final C982670bZO a;
    public final InterfaceC983250baK b;
    public final LifecycleOwner c;
    public final InterfaceC973680bKt d;
    public final NearbyPageType e;
    public final C983450bae f;
    public final NearbyC2FmpManager g;

    @Override // X.InterfaceC984800bcp
    public void LIZ() {
    }

    @Override // X.InterfaceC984800bcp
    public void LIZJ() {
    }

    @Override // X.InterfaceC984800bcp
    public final InterfaceC985210bdU LJIJI() {
        return null;
    }

    @Override // X.InterfaceC984800bcp
    public void LJJIJLIJ(boolean z) {
    }

    @Override // X.InterfaceC984800bcp
    public final void LJJJJJL(boolean z) {
    }

    @Override // X.InterfaceC984800bcp
    public void LJJJJLL() {
    }

    @Override // X.InterfaceC984800bcp
    public void onDestroy() {
    }

    @Override // X.InterfaceC984800bcp
    public final void onPause() {
    }

    @Override // X.InterfaceC984800bcp
    public void onResume() {
    }

    @Override // X.InterfaceC984800bcp
    public void LIZLLL(NearbyC2FeedData<?> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC984800bcp
    public void LJI(C973470bKY data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC984800bcp
    public void LJJJJI(NearbyC2FeedData<?> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC984800bcp
    public void LJJJJZI(C973470bKY data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public AbstractC982660bZN(C982670bZO feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.a = feedContext;
        this.b = feedContext.LJIIJJI;
        this.c = feedContext.LIZLLL;
        InterfaceC973680bKt interfaceC973680bKt = feedContext.LIZIZ;
        this.d = interfaceC973680bKt;
        this.e = interfaceC973680bKt.getPageType();
        this.f = feedContext.LIZ;
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        this.g = C973550bKg.LIZIZ(interfaceC973680bKt.getPageType());
    }
}
