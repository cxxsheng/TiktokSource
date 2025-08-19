package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gh6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343171Gh6 implements InterfaceC1721506hu, InterfaceC2340591Gcw, IWidgetType {
    public final Context a;
    public final InterfaceC2344361Gj1 b;
    public final BehaviorSubject<IRoomState> c;
    public final String d;
    public boolean e;
    public C2342981Ggn f;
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
        C2342951Ggk c2342951Ggk;
        C2342981Ggn c2342981Ggn = this.f;
        if (c2342981Ggn != null && (c2342951Ggk = c2342981Ggn.LIZLLL) != null) {
            c2342951Ggk.LJJ();
        }
    }

    @Override // X.InterfaceC1447650nfM
    public final View getView() {
        C2342951Ggk c2342951Ggk;
        LinearLayout linearLayoutLJII;
        C2342981Ggn c2342981Ggn = this.f;
        if (c2342981Ggn != null && (c2342951Ggk = c2342981Ggn.LIZLLL) != null && (linearLayoutLJII = c2342951Ggk.LJII()) != null) {
            return linearLayoutLJII;
        }
        return new View(this.a);
    }

    @Override // X.InterfaceC1447650nfM
    public final void onUnload() {
        C2342951Ggk c2342951Ggk;
        C2342981Ggn c2342981Ggn = this.f;
        if (c2342981Ggn != null && (c2342951Ggk = c2342981Ggn.LIZLLL) != null) {
            c2342951Ggk.release();
        }
        C2342981Ggn c2342981Ggn2 = this.f;
        if (c2342981Ggn2 != null) {
            c2342981Ggn2.LIZLLL = null;
        }
        this.f = null;
        this.e = false;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        C2321321Fmx.LIZ(getView());
    }

    @Override // X.InterfaceC2340591Gcw
    public final void LJII(C2343331GhM newCardData) {
        Intrinsics.checkNotNullParameter(newCardData, "newCardData");
        IRoomState value = this.c.getValue();
        if (value != null && !value.isPortrait()) {
            LiveGoodShelvesShowAndClickTrackerKt.sendCardShowErrorLog("203");
            return;
        }
        C2342981Ggn c2342981Ggn = this.f;
        if (c2342981Ggn != null && c2342981Ggn.LJ(newCardData)) {
            C2342981Ggn c2342981Ggn2 = this.f;
            if (c2342981Ggn2 != null) {
                c2342981Ggn2.LIZ();
                return;
            }
            return;
        }
        C2342981Ggn c2342981Ggn3 = this.f;
        if (c2342981Ggn3 != null && c2342981Ggn3.LJI(newCardData)) {
            C2342981Ggn c2342981Ggn4 = this.f;
            if (c2342981Ggn4 == null) {
                return;
            }
            c2342981Ggn4.LJIIJ(newCardData);
            return;
        }
        C2342981Ggn c2342981Ggn5 = this.f;
        if (c2342981Ggn5 != null && c2342981Ggn5.LIZLLL(newCardData)) {
            C2342981Ggn c2342981Ggn6 = this.f;
            if (c2342981Ggn6 != null) {
                c2342981Ggn6.LIZIZ();
            }
            InterfaceC2344361Gj1 handler = this.b;
            Intrinsics.checkNotNullParameter(handler, "handler");
            C2342981Ggn c2342981Ggn7 = new C2342981Ggn(handler, this);
            this.f = c2342981Ggn7;
            newCardData.LJIIJ = 1;
            c2342981Ggn7.LJIIIZ(newCardData);
            return;
        }
        C2342981Ggn c2342981Ggn8 = this.f;
        if (c2342981Ggn8 == null || !c2342981Ggn8.LJFF(newCardData)) {
            return;
        }
        newCardData.LJIIJ = 0;
        C2342981Ggn c2342981Ggn9 = this.f;
        if (c2342981Ggn9 == null) {
            return;
        }
        c2342981Ggn9.LJIIIZ(newCardData);
    }

    public C2343171Gh6(Context context, InterfaceC2344361Gj1 handler, BehaviorSubject<IRoomState> roomStateSubject, String uniqueKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(roomStateSubject, "roomStateSubject");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.a = context;
        this.b = handler;
        this.c = roomStateSubject;
        this.d = uniqueKey;
        this.f = new C2342981Ggn(handler, this);
        this.g = SystemClock.elapsedRealtime();
        if (LiveLifeSaaSUtil.LJIIIIZZ()) {
            new C2320941FmL();
        }
    }
}
