package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gh7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343181Gh7 implements InterfaceC1721506hu, InterfaceC2340611Gcy, IWidgetType {
    public final Context a;
    public final InterfaceC2344361Gj1 b;
    public final BehaviorSubject<IRoomState> c;
    public final String d;
    public boolean e;
    public C2342991Ggo f;
    public final long g;

    @Override // X.InterfaceC1447650nfM
    public final void onLoad() {
        this.e = true;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onShow() {
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewDetached() {
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType
    public final IWidgetType.ExternalWidgetType LIZLLL() {
        return IWidgetType.ExternalWidgetType.LOCAL_LIFE_POP_CARD;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillDetach() {
        C2342921Ggh c2342921Ggh;
        C2342991Ggo c2342991Ggo = this.f;
        if (c2342991Ggo != null && (c2342921Ggh = c2342991Ggo.LIZLLL) != null) {
            c2342921Ggh.LJJ();
        }
    }

    @Override // X.InterfaceC1447650nfM
    public final View getView() {
        C2342921Ggh c2342921Ggh;
        LinearLayout linearLayoutLJII;
        C2342991Ggo c2342991Ggo = this.f;
        if (c2342991Ggo != null && (c2342921Ggh = c2342991Ggo.LIZLLL) != null && (linearLayoutLJII = c2342921Ggh.LJII()) != null) {
            return linearLayoutLJII;
        }
        return new View(this.a);
    }

    @Override // X.InterfaceC1447650nfM
    public final void onUnload() {
        C2342921Ggh c2342921Ggh;
        C2342991Ggo c2342991Ggo = this.f;
        if (c2342991Ggo != null && (c2342921Ggh = c2342991Ggo.LIZLLL) != null) {
            c2342921Ggh.release();
        }
        C2342991Ggo c2342991Ggo2 = this.f;
        if (c2342991Ggo2 != null) {
            c2342991Ggo2.LIZLLL = null;
        }
        this.f = null;
        this.e = false;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        C1FZO.LIZ(getView());
    }

    @Override // X.InterfaceC2340611Gcy
    public final void LJII(C2343341GhN newCardData) {
        Intrinsics.checkNotNullParameter(newCardData, "newCardData");
        IRoomState value = this.c.getValue();
        if (value != null && !value.isPortrait()) {
            C2343131Gh2.LJIIL("203");
            return;
        }
        C2342991Ggo c2342991Ggo = this.f;
        if (c2342991Ggo != null && c2342991Ggo.LJ(newCardData)) {
            C2342991Ggo c2342991Ggo2 = this.f;
            if (c2342991Ggo2 != null) {
                c2342991Ggo2.LIZ();
                return;
            }
            return;
        }
        C2342991Ggo c2342991Ggo3 = this.f;
        if (c2342991Ggo3 != null && c2342991Ggo3.LJI(newCardData)) {
            C2342991Ggo c2342991Ggo4 = this.f;
            if (c2342991Ggo4 == null) {
                return;
            }
            c2342991Ggo4.LJIIJ(newCardData);
            return;
        }
        C2342991Ggo c2342991Ggo5 = this.f;
        if (c2342991Ggo5 != null && c2342991Ggo5.LIZLLL(newCardData)) {
            C2342991Ggo c2342991Ggo6 = this.f;
            if (c2342991Ggo6 != null) {
                c2342991Ggo6.LIZIZ();
            }
            InterfaceC2344361Gj1 handler = this.b;
            Intrinsics.checkNotNullParameter(handler, "handler");
            C2342991Ggo c2342991Ggo7 = new C2342991Ggo(handler, this);
            this.f = c2342991Ggo7;
            newCardData.LJIIJ = 1;
            c2342991Ggo7.LJIIIZ(newCardData);
            return;
        }
        C2342991Ggo c2342991Ggo8 = this.f;
        if (c2342991Ggo8 == null || !c2342991Ggo8.LJFF(newCardData)) {
            return;
        }
        newCardData.LJIIJ = 0;
        C2342991Ggo c2342991Ggo9 = this.f;
        if (c2342991Ggo9 == null) {
            return;
        }
        c2342991Ggo9.LJIIIZ(newCardData);
    }

    public C2343181Gh7(Context context, InterfaceC2344361Gj1 handler, BehaviorSubject<IRoomState> roomStateSubject, String uniqueKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(roomStateSubject, "roomStateSubject");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.a = context;
        this.b = handler;
        this.c = roomStateSubject;
        this.d = uniqueKey;
        this.f = new C2342991Ggo(handler, this);
        this.g = SystemClock.elapsedRealtime();
    }
}
