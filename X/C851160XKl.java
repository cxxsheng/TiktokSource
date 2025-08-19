package X;

import Y.AObjectS157S0100000_19;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg.SideBarNotificationCellComponent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851160XKl implements InterfaceC829820Wa9 {
    public final AbstractC21647719h2 a;
    public final List<InterfaceC565180LzN> b = new ArrayList();

    @Override // X.InterfaceC851170XKm
    public final int LIZ() {
        return 0;
    }

    @Override // X.C0XJ0
    public final String LJI() {
        return "";
    }

    @Override // X.C0XJ0
    public final String LJIIL() {
        return "";
    }

    @Override // X.InterfaceC851170XKm
    public final C0WY0 LJIL() {
        return null;
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJ(String businessId, String businessScene) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
    }

    @Override // X.C0XJ0
    public final String LJJIIJZLJL() {
        return "";
    }

    @Override // X.C0XJ0
    public final boolean LJJIIZI() {
        return false;
    }

    @Override // X.C0XJ0
    public final void LJJIJLIJ(String businessId, String text, IHomePageBubbleListener iHomePageBubbleListener, String str) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJI(Object obj, String businessId, String key) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.C0XJ0
    public final long LJJJJIZL() {
        return -1L;
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJLI(String str, boolean z) {
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJLL(AObjectS157S0100000_19 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJLZIJ(String businessId, String key, LifecycleOwner lifecycleOwner, Observer<Object> observer) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.C0XJ0
    public final long LJJLI() {
        return 0L;
    }

    @Override // X.C0XJ0
    public final void LJJLIIIIJ(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLIIIJ(String str, String targetBusinessId, boolean z) {
        Intrinsics.checkNotNullParameter(targetBusinessId, "targetBusinessId");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLIIIJLJLI(SideBarNotificationCellComponent self) {
        Intrinsics.checkNotNullParameter(self, "self");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLIIJ(String enterFrom, String enterEntrancePendantStatus, String businessId, String componentId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterEntrancePendantStatus, "enterEntrancePendantStatus");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLJ(String method, boolean z) {
        Intrinsics.checkNotNullParameter(method, "method");
    }

    @Override // X.C0XJ0
    public final void LJJLL(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJLIL(AObjectS157S0100000_19 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC851170XKm
    public final void LLD(C852460XPl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.C0XJ0
    public final String getEnterFrom() {
        return "";
    }

    @Override // X.C0XJ0
    public final String getEnterMethod() {
        return "";
    }

    @Override // X.InterfaceC851170XKm
    public final void x1(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
    }

    @Override // X.InterfaceC851170XKm
    public final boolean LJIILIIL() {
        AbstractC21647719h2 abstractC21647719h2 = this.a;
        if (abstractC21647719h2 != null) {
            return abstractC21647719h2.isCurrentPager("page_side_bar");
        }
        return false;
    }

    @Override // X.C0XJ0
    public final C0XOJ LJJIL() {
        return new C0XOJ(0L, "", "");
    }

    @Override // X.InterfaceC851170XKm
    public final boolean LJJIJL(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return false;
    }

    @Override // X.InterfaceC851170XKm
    public final void LJLJJLL(InterfaceC565180LzN interfaceC565180LzN) {
        LJIJJLI(null, interfaceC565180LzN);
    }

    @Override // X.C0XJ0
    public final int LJLLI(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return 1;
    }

    @Override // X.C0XJ0
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    public C851160XKl(AbstractC21647719h2 abstractC21647719h2) {
        this.a = abstractC21647719h2;
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJZ(InterfaceC565180LzN interfaceC565180LzN) {
        if (interfaceC565180LzN != null) {
            ((ArrayList) this.b).remove(interfaceC565180LzN);
        }
    }

    @Override // X.C0XJ0
    public final void setEnterMethod(String enterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJIJJLI(final LifecycleOwner lifecycleOwner, InterfaceC565180LzN interfaceC565180LzN) {
        Lifecycle.State currentState;
        Lifecycle lifecycle;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            currentState = lifecycle.getCurrentState();
        } else {
            currentState = null;
        }
        if (currentState != Lifecycle.State.DESTROYED && !CollectionsKt___CollectionsKt.contains(this.b, interfaceC565180LzN) && interfaceC565180LzN != null) {
            ((ArrayList) this.b).add(interfaceC565180LzN);
            if (lifecycleOwner != null) {
                final WeakReference weakReference = new WeakReference(interfaceC565180LzN);
                lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver(this, lifecycleOwner, weakReference) { // from class: X.0UqG
                    public final LifecycleOwner a;
                    public final WeakReference<InterfaceC565180LzN> b;
                    public final /* synthetic */ C851160XKl c;

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        InterfaceC565180LzN interfaceC565180LzN2;
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED && (interfaceC565180LzN2 = this.b.get()) != null) {
                            this.c.LJJJJZ(interfaceC565180LzN2);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(lifecycleOwner, "mOwner");
                        Intrinsics.checkNotNullParameter(weakReference, "mWrapped");
                        this.c = this;
                        this.a = lifecycleOwner;
                        this.b = weakReference;
                    }
                });
            }
        }
    }
}
