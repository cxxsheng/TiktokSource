package X;

import android.view.View;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.AbsECPublicScreenBottomWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECRect;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalButton;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECPublicScreenBottomListener;
import com.bytedance.android.livesdkapi.publicscreen.AbsPublicScreenBottomWidget;
import com.bytedance.android.livesdkapi.publicscreen.IPublicScreenBottomListener;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DoE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271151DoE {
    public static final IExternalButton LIZ(IECExternalButton iECExternalButton) {
        Intrinsics.checkNotNullParameter(iECExternalButton, "<this>");
        return new AbstractC2271081Do7<IECExternalButton, IExternalButton>() { // from class: X.1DoF
            @Override // X.AbstractC2271081Do7
            public final IExternalButton LIZJ(IECExternalButton iECExternalButton2) {
                final IECExternalButton source = iECExternalButton2;
                Intrinsics.checkNotNullParameter(source, "source");
                return new IExternalButton(source) { // from class: X.1GoW
                    public final IECExternalButton a;

                    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IBaseExternalButton
                    public final View getButtonViewInMore() {
                        return this.a.getButtonViewInMore();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IBaseExternalButton
                    public final String getTargetButtonName() {
                        return this.a.getTargetButtonName();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
                    public final View getView() {
                        return this.a.getView();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
                    public final void onHide() {
                        this.a.onHide();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
                    public final void onLoad() {
                        this.a.onLoad();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
                    public final void onShow() {
                        this.a.onShow();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
                    public final void onUnload() {
                        this.a.onUnload();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
                    public final void onViewDetached() {
                        this.a.onViewDetached();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
                    public final void onViewWillDetach() {
                        this.a.onViewWillDetach();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
                    public final void onShow(ToolbarMatchInterface toolbarMatchInterface) {
                        IExternalButton.DefaultImpls.onShow(this, toolbarMatchInterface);
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
                    public final void onBehaviorUpdate(String extraData) {
                        Intrinsics.checkNotNullParameter(extraData, "extraData");
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
                    public final boolean onTriggerAnimation(long j) {
                        return this.a.onTriggerAnimation(j);
                    }

                    {
                        Intrinsics.checkNotNullParameter(source, "realButton");
                        this.a = source;
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
                    public final void onViewAttached(Rect viewContainerLayoutParam) {
                        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
                        this.a.onViewAttached(new ECRect(viewContainerLayoutParam.getLeft(), viewContainerLayoutParam.getTop(), viewContainerLayoutParam.getWidth(), viewContainerLayoutParam.getHeight()));
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
                    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
                        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
                        this.a.onViewWillAttach(new ECRect(viewContainerLayoutParam.getLeft(), viewContainerLayoutParam.getTop(), viewContainerLayoutParam.getWidth(), viewContainerLayoutParam.getHeight()));
                    }
                };
            }
        }.LIZ(iECExternalButton);
    }

    public static final InterfaceC1721506hu LIZIZ(IECExternalWidget iECExternalWidget, boolean z) {
        InterfaceC1721506hu interfaceC1721506huLIZIZ;
        AbsPublicScreenBottomWidget absPublicScreenBottomWidgetLIZIZ;
        Intrinsics.checkNotNullParameter(iECExternalWidget, "<this>");
        if (iECExternalWidget instanceof AbsECPublicScreenBottomWidget) {
            if (!z) {
                absPublicScreenBottomWidgetLIZIZ = new AbstractC2271081Do7<AbsECPublicScreenBottomWidget, AbsPublicScreenBottomWidget>() { // from class: X.1DoC
                    @Override // X.AbstractC2271081Do7
                    public final AbsPublicScreenBottomWidget LIZJ(AbsECPublicScreenBottomWidget absECPublicScreenBottomWidget) {
                        AbsECPublicScreenBottomWidget source = absECPublicScreenBottomWidget;
                        Intrinsics.checkNotNullParameter(source, "source");
                        return new AbsPublicScreenBottomWidget(source) { // from class: X.15ZR
                            public final AbsECPublicScreenBottomWidget c;

                            @Override // com.bytedance.android.livesdkapi.publicscreen.AbsPublicScreenBottomWidget
                            public final String getBusinessName() {
                                return this.c.getBusinessName();
                            }

                            @Override // com.bytedance.android.livesdkapi.publicscreen.AbsPublicScreenBottomWidget, X.InterfaceC1447650nfM
                            public final View getView() {
                                return this.c.getView();
                            }

                            @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
                            public final void onLoad() {
                                this.c.onLoad();
                            }

                            @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
                            public final void onShow() {
                                this.c.onShow();
                            }

                            @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
                            public final void onUnload() {
                                this.c.onUnload();
                            }

                            @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
                            public final void onViewDetached() {
                                this.c.onViewDetached();
                            }

                            @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
                            public final void onViewWillDetach() {
                                this.c.onViewWillDetach();
                            }

                            @Override // com.bytedance.android.livesdkapi.publicscreen.AbsPublicScreenBottomWidget
                            public final void onInit() {
                                this.c.onInit(getBiz(), new IECPublicScreenBottomListener(getCallback()) { // from class: X.15ZP
                                    public final IPublicScreenBottomListener LIZ;

                                    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECPublicScreenBottomListener
                                    public final void onFail() {
                                        IPublicScreenBottomListener iPublicScreenBottomListener = this.LIZ;
                                        if (iPublicScreenBottomListener != null) {
                                            iPublicScreenBottomListener.onFail();
                                        }
                                    }

                                    {
                                        this.LIZ = iPublicScreenBottomListener;
                                    }
                                });
                            }

                            {
                                Intrinsics.checkNotNullParameter(source, "realWidget");
                                this.c = source;
                            }

                            @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
                            public final void onViewAttached(Rect viewContainerLayoutParam) {
                                Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
                                this.c.onViewAttached(new ECRect(viewContainerLayoutParam.getLeft(), viewContainerLayoutParam.getTop(), viewContainerLayoutParam.getWidth(), viewContainerLayoutParam.getHeight()));
                            }

                            @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
                            public final void onViewWillAttach(Rect viewContainerLayoutParam) {
                                Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
                                this.c.onViewWillAttach(new ECRect(viewContainerLayoutParam.getLeft(), viewContainerLayoutParam.getTop(), viewContainerLayoutParam.getWidth(), viewContainerLayoutParam.getHeight()));
                            }
                        };
                    }
                }.LIZ(iECExternalWidget);
            } else {
                absPublicScreenBottomWidgetLIZIZ = new AbstractC2271081Do7<AbsECPublicScreenBottomWidget, AbsPublicScreenBottomWidget>() { // from class: X.1DoC
                    @Override // X.AbstractC2271081Do7
                    public final AbsPublicScreenBottomWidget LIZJ(AbsECPublicScreenBottomWidget absECPublicScreenBottomWidget) {
                        AbsECPublicScreenBottomWidget source = absECPublicScreenBottomWidget;
                        Intrinsics.checkNotNullParameter(source, "source");
                        return new AbsPublicScreenBottomWidget(source) { // from class: X.15ZR
                            public final AbsECPublicScreenBottomWidget c;

                            @Override // com.bytedance.android.livesdkapi.publicscreen.AbsPublicScreenBottomWidget
                            public final String getBusinessName() {
                                return this.c.getBusinessName();
                            }

                            @Override // com.bytedance.android.livesdkapi.publicscreen.AbsPublicScreenBottomWidget, X.InterfaceC1447650nfM
                            public final View getView() {
                                return this.c.getView();
                            }

                            @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
                            public final void onLoad() {
                                this.c.onLoad();
                            }

                            @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
                            public final void onShow() {
                                this.c.onShow();
                            }

                            @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
                            public final void onUnload() {
                                this.c.onUnload();
                            }

                            @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
                            public final void onViewDetached() {
                                this.c.onViewDetached();
                            }

                            @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
                            public final void onViewWillDetach() {
                                this.c.onViewWillDetach();
                            }

                            @Override // com.bytedance.android.livesdkapi.publicscreen.AbsPublicScreenBottomWidget
                            public final void onInit() {
                                this.c.onInit(getBiz(), new IECPublicScreenBottomListener(getCallback()) { // from class: X.15ZP
                                    public final IPublicScreenBottomListener LIZ;

                                    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECPublicScreenBottomListener
                                    public final void onFail() {
                                        IPublicScreenBottomListener iPublicScreenBottomListener = this.LIZ;
                                        if (iPublicScreenBottomListener != null) {
                                            iPublicScreenBottomListener.onFail();
                                        }
                                    }

                                    {
                                        this.LIZ = iPublicScreenBottomListener;
                                    }
                                });
                            }

                            {
                                Intrinsics.checkNotNullParameter(source, "realWidget");
                                this.c = source;
                            }

                            @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
                            public final void onViewAttached(Rect viewContainerLayoutParam) {
                                Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
                                this.c.onViewAttached(new ECRect(viewContainerLayoutParam.getLeft(), viewContainerLayoutParam.getTop(), viewContainerLayoutParam.getWidth(), viewContainerLayoutParam.getHeight()));
                            }

                            @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
                            public final void onViewWillAttach(Rect viewContainerLayoutParam) {
                                Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
                                this.c.onViewWillAttach(new ECRect(viewContainerLayoutParam.getLeft(), viewContainerLayoutParam.getTop(), viewContainerLayoutParam.getWidth(), viewContainerLayoutParam.getHeight()));
                            }
                        };
                    }
                }.LIZIZ(iECExternalWidget);
            }
            return absPublicScreenBottomWidgetLIZIZ;
        }
        if (!z) {
            interfaceC1721506huLIZIZ = new AbstractC2271081Do7<IECExternalWidget, InterfaceC1721506hu>() { // from class: X.1DoG
                @Override // X.AbstractC2271081Do7
                public final InterfaceC1721506hu LIZJ(IECExternalWidget iECExternalWidget2) {
                    IECExternalWidget source = iECExternalWidget2;
                    Intrinsics.checkNotNullParameter(source, "source");
                    return new C2347781GoX(source);
                }
            }.LIZ(iECExternalWidget);
        } else {
            interfaceC1721506huLIZIZ = new AbstractC2271081Do7<IECExternalWidget, InterfaceC1721506hu>() { // from class: X.1DoG
                @Override // X.AbstractC2271081Do7
                public final InterfaceC1721506hu LIZJ(IECExternalWidget iECExternalWidget2) {
                    IECExternalWidget source = iECExternalWidget2;
                    Intrinsics.checkNotNullParameter(source, "source");
                    return new C2347781GoX(source);
                }
            }.LIZIZ(iECExternalWidget);
        }
        return interfaceC1721506huLIZIZ;
    }
}
