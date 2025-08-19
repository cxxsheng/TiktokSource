package X;

import android.view.View;
import com.bytedance.android.live.room.api.panel.PanelName;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nzy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460430nzy extends AbstractC1617620s5V {
    public final InterfaceC1721506hu a;
    public final DataCenter b;
    public final C300920Bk7 c;

    @Override // X.InterfaceC1447650nfM
    public final View getView() {
        return this.a.getView();
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onLoad() {
        this.a.onLoad();
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onShow() {
        this.a.onShow();
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onUnload() {
        this.a.onUnload();
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onViewWillDetach() {
        this.a.onViewWillDetach();
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onViewDetached() {
        this.a.onViewDetached();
        this.b.lambda$put$1("data_promotion_right_card_container_show", Boolean.FALSE);
        C07YI c07yiLIZ = C1460470o02.LIZ(this.b, 0L);
        if (c07yiLIZ != null) {
            c07yiLIZ.HO0(PanelName.RightCard, this.c);
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RightCardWidgetWrapper(");
        sb.append(this.a.getClass().getName());
        sb.append(")[");
        sb.append(hashCode());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        this.a.onViewAttached(viewContainerLayoutParam);
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        this.b.lambda$put$1("data_promotion_right_card_container_show", Boolean.TRUE);
        this.a.onViewWillAttach(viewContainerLayoutParam);
        C07YI c07yiLIZ = C1460470o02.LIZ(this.b, 0L);
        if (c07yiLIZ != null) {
            c07yiLIZ.Nl(PanelName.RightCard, this.c);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Bk7] */
    public C1460430nzy(InterfaceC1721506hu widget, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = widget;
        this.b = dataCenter;
        this.c = new InterfaceC1484970odY() { // from class: X.0Bk7
            @Override // X.InterfaceC1484970odY
            public final PanelName LIZIZ() {
                return PanelName.RightCard;
            }

            @Override // X.InterfaceC1484970odY
            public final int getUnionId() {
                return hashCode();
            }

            @Override // X.InterfaceC1484970odY
            public final void LIZ(Function1<? super Integer, Unit> continueAction, Function1<? super String, Unit> stopAction) {
                Intrinsics.checkNotNullParameter(continueAction, "continueAction");
                Intrinsics.checkNotNullParameter(stopAction, "stopAction");
                continueAction.invoke(0);
            }
        };
    }
}
