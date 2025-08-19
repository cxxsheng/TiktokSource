package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.065t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15938065t implements InterfaceC1939807c1 {
    public final DataCenter a;

    @Override // X.InterfaceC1939807c1
    public final void attachWidget(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
    }

    @Override // X.InterfaceC1939807c1
    public final void detachWidget(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
    }

    public C15938065t(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
    }

    @Override // X.InterfaceC1939807c1
    public final void requestDismiss(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.a.lambda$put$1("DATA_RANK_SHOP_SHOW", Boolean.FALSE);
    }

    @Override // X.InterfaceC1939807c1
    public final void requestShow(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.a.lambda$put$1("DATA_RANK_SHOP_SHOW", Boolean.TRUE);
    }
}
