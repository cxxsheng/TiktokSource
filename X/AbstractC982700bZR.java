package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.NearbyC2FeedPlayStrategy;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bZR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC982700bZR implements InterfaceC984800bcp {
    public final C982690bZQ a;
    public final InterfaceC983250baK b;
    public final List<NearbyC2CardData> c;
    public final LifecycleOwner d;
    public final NearbyC2FeedPlayStrategy e;
    public final InterfaceC973680bKt f;
    public final NearbyPageType g;
    public final C983450bae h;
    public final NearbyC2FmpManager i;

    @Override // X.InterfaceC984800bcp
    public void LIZ() {
    }

    @Override // X.InterfaceC984800bcp
    public void LIZJ() {
    }

    @Override // X.InterfaceC984800bcp
    public InterfaceC985210bdU LJIJI() {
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
    public void onPause() {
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
    public final void LJJJJZI(C973470bKY data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public AbstractC982700bZR(C982690bZQ feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.a = feedContext;
        this.b = feedContext.LJIILIIL;
        this.c = feedContext.LJIILL;
        this.d = feedContext.LJ;
        this.e = feedContext.LJIILLIIL;
        InterfaceC973680bKt interfaceC973680bKt = feedContext.LIZJ;
        this.f = interfaceC973680bKt;
        this.g = interfaceC973680bKt.getPageType();
        this.h = feedContext.LIZIZ;
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        this.i = C973550bKg.LIZIZ(interfaceC973680bKt.getPageType());
    }
}
