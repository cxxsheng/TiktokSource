package X;

import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0obN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483620obN implements InterfaceC1939807c1 {
    public final DataCenter a;

    @Override // X.InterfaceC1939807c1
    public final void attachWidget(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
    }

    @Override // X.InterfaceC1939807c1
    public final void detachWidget(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
    }

    public C1483620obN(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
    }

    @Override // X.InterfaceC1939807c1
    public final void requestDismiss(InterfaceC1721506hu widget) {
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(widget, "widget");
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJII(0, "show_flash_shop_type");
        }
        this.a.lambda$put$1("data_commerce_flash_info", new InterfaceC1481580oY5() { // from class: X.0obO
            @Override // X.InterfaceC1481580oY5
            public final boolean hasAuth() {
                return false;
            }

            @Override // X.InterfaceC1481580oY5
            public final boolean isOpen() {
                return false;
            }
        });
    }

    @Override // X.InterfaceC1939807c1
    public final void requestShow(InterfaceC1721506hu widget) {
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(widget, "widget");
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJII(1, "show_flash_shop_type");
        }
        this.a.lambda$put$1("data_commerce_flash_info", new InterfaceC1481580oY5() { // from class: X.0obP
            @Override // X.InterfaceC1481580oY5
            public final boolean hasAuth() {
                return true;
            }

            @Override // X.InterfaceC1481580oY5
            public final boolean isOpen() {
                return true;
            }
        });
    }
}
