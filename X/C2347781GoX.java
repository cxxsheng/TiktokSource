package X;

import android.view.View;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECRect;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GoX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347781GoX implements InterfaceC1721506hu, IWidgetType {
    public final IECExternalWidget a;

    @Override // X.InterfaceC1447650nfM
    public final View getView() {
        return this.a.getView();
    }

    @Override // X.InterfaceC1447650nfM
    public final void onLoad() {
        this.a.onLoad();
    }

    @Override // X.InterfaceC1447650nfM
    public final void onShow() {
        this.a.onShow();
    }

    @Override // X.InterfaceC1447650nfM
    public final void onUnload() {
        this.a.onUnload();
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewDetached() {
        this.a.onViewDetached();
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillDetach() {
        this.a.onViewWillDetach();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType
    public final IWidgetType.ExternalWidgetType LIZLLL() {
        IECExternalWidget iECExternalWidget = this.a;
        if (iECExternalWidget instanceof IECWidgetType) {
            int value = ((IECWidgetType) iECExternalWidget).LIZJ().getValue();
            IWidgetType.ExternalWidgetType externalWidgetType = IWidgetType.ExternalWidgetType.ECOMMERCE_SIZE_COMPONENTS;
            if (value != externalWidgetType.getValue()) {
                IWidgetType.ExternalWidgetType externalWidgetType2 = IWidgetType.ExternalWidgetType.ECOMMERCE_POP_CARD;
                if (value != externalWidgetType2.getValue()) {
                    IWidgetType.ExternalWidgetType externalWidgetType3 = IWidgetType.ExternalWidgetType.ECOMMERCE_PROPERTY_COMPONENTS;
                    if (value != externalWidgetType3.getValue()) {
                        return IWidgetType.ExternalWidgetType.UNKNOWN;
                    }
                    return externalWidgetType3;
                }
                return externalWidgetType2;
            }
            return externalWidgetType;
        }
        return IWidgetType.ExternalWidgetType.UNKNOWN;
    }

    public C2347781GoX(IECExternalWidget realWidget) {
        Intrinsics.checkNotNullParameter(realWidget, "realWidget");
        this.a = realWidget;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        this.a.onViewAttached(new ECRect(viewContainerLayoutParam.getLeft(), viewContainerLayoutParam.getTop(), viewContainerLayoutParam.getWidth(), viewContainerLayoutParam.getHeight()));
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        this.a.onViewWillAttach(new ECRect(viewContainerLayoutParam.getLeft(), viewContainerLayoutParam.getTop(), viewContainerLayoutParam.getWidth(), viewContainerLayoutParam.getHeight()));
    }
}
