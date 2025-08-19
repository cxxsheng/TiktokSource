package X;

import android.view.View;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nq0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454250nq0 extends AbstractC1617620s5V {
    public final InterfaceC1721506hu a;

    @Override // X.InterfaceC1447650nfM
    public final View getView() {
        return this.a.getView();
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onLoad() {
        this.a.onLoad();
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onUnload() {
        this.a.onUnload();
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onViewDetached() {
        this.a.onViewDetached();
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onViewWillDetach() {
        this.a.onViewWillDetach();
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        this.a.onViewAttached(viewContainerLayoutParam);
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        this.a.onViewWillAttach(viewContainerLayoutParam);
    }

    public C1454250nq0(InterfaceC1721506hu widget, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = widget;
    }
}
