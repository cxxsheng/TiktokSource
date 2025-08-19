package X;

import com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECExternalViewGroupAction;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalViewGroup;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECStartLivePreviewButton;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECToolbarMain;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.IECLayoutConstraint;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.ShoppingCart;
import com.bytedance.android.livesdk.livecommerce.room.widgets.start_live.StartLivePromotionButton;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344351Gj0 implements InterfaceC2344371Gj2 {
    public final Object LIZ;

    public C2344351Gj0(Object handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = handler;
    }

    @Override // X.InterfaceC2344371Gj2
    public final void LIZ(InterfaceC2271211DoK widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomViewHandler) {
            ((IECLiveRoomViewHandler) obj).requestShow(widget);
        } else {
            if (!(obj instanceof InterfaceC2344361Gj1)) {
                return;
            }
            ((InterfaceC2344361Gj1) obj).requestShow(widget);
        }
    }

    @Override // X.InterfaceC2344371Gj2
    public final void LIZLLL(C2347421Gnx iconModel) {
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomViewHandler) {
            ((IECLiveRoomViewHandler) obj).loadIconModel(iconModel);
        }
    }

    @Override // X.InterfaceC2344371Gj2
    public final void LJI(C0OXW loadFilter) {
        Intrinsics.checkNotNullParameter(loadFilter, "loadFilter");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomViewHandler) {
            ((IECLiveRoomViewHandler) obj).registerToolbarLoadFilter(loadFilter);
        } else {
            if (!(obj instanceof InterfaceC2344361Gj1)) {
                return;
            }
            ((InterfaceC2344361Gj1) obj).LJI(NewToolbarButtonConstants.CommerceCart.INSTANCE, loadFilter);
        }
    }

    @Override // X.InterfaceC2344371Gj2
    public final void LJII(InterfaceC2271211DoK widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomViewHandler) {
            ((IECLiveRoomViewHandler) obj).requestDismiss(widget);
        } else {
            if (!(obj instanceof InterfaceC2344361Gj1)) {
                return;
            }
            ((InterfaceC2344361Gj1) obj).requestDismiss(widget);
        }
    }

    @Override // X.InterfaceC2344371Gj2
    public final void LJIIIIZZ(C2344381Gj3 viewProvider) {
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomViewHandler) {
            ((IECLiveRoomViewHandler) obj).registerToolbarButtonView(viewProvider);
        } else {
            if (!(obj instanceof InterfaceC2344361Gj1)) {
                return;
            }
            ((InterfaceC2344361Gj1) obj).LIZLLL(viewProvider);
        }
    }

    @Override // X.InterfaceC2344371Gj2
    public final void LJIIIZ(C2347431Gny iconModel) {
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        Object obj = this.LIZ;
        if (obj instanceof InterfaceC2344361Gj1) {
            ((InterfaceC2344361Gj1) obj).LJIIIZ(iconModel);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.15ce] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.15ce] */
    @Override // X.InterfaceC2344371Gj2
    public final C20601315ce LJFF(ECStartLivePreviewButton id) throws Exception {
        Intrinsics.checkNotNullParameter(id, "id");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomViewHandler) {
            return new InterfaceC20601115cc(((IECLiveRoomViewHandler) obj).findViewGroupById(id)) { // from class: X.15ce
                public final Object LIZ;

                {
                    Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                    this.LIZ = viewGroup;
                }

                @Override // X.InterfaceC20601115cc
                public final void LIZ(Function3<? super IECExternalViewGroup, ? super IECExternalView, ? super ECExternalViewGroupAction, Unit> listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    Object obj2 = this.LIZ;
                    if (obj2 instanceof IECExternalViewGroup) {
                        ((IECExternalViewGroup) obj2).removeListener(listener);
                    }
                }

                @Override // X.InterfaceC20601115cc
                public final void LIZIZ(Function3<? super IECExternalViewGroup, ? super IECExternalView, ? super ECExternalViewGroupAction, Unit> listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    Object obj2 = this.LIZ;
                    if (obj2 instanceof IECExternalViewGroup) {
                        ((IECExternalViewGroup) obj2).addListener(listener);
                    }
                }

                @Override // X.InterfaceC20601115cc
                public final void LIZJ(StartLivePromotionButton view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Object obj2 = this.LIZ;
                    if (obj2 instanceof IECExternalViewGroup) {
                        ((IECExternalViewGroup) obj2).add(view);
                    } else {
                        if (!(obj2 instanceof IExternalViewGroup)) {
                            return;
                        }
                        ((IExternalViewGroup) obj2).add(view);
                    }
                }

                @Override // X.InterfaceC20601115cc
                public final void LIZLLL(StartLivePromotionButton view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Object obj2 = this.LIZ;
                    if (obj2 instanceof IECExternalViewGroup) {
                        ((IECExternalViewGroup) obj2).remove(view);
                    } else {
                        if (!(obj2 instanceof IExternalViewGroup)) {
                            return;
                        }
                        ((IExternalViewGroup) obj2).remove(view);
                    }
                }
            };
        }
        if (obj instanceof InterfaceC2344361Gj1) {
            InterfaceC2344361Gj1 interfaceC2344361Gj1 = (InterfaceC2344361Gj1) obj;
            if (id instanceof ECStartLivePreviewButton) {
                return new InterfaceC20601115cc(interfaceC2344361Gj1.LJII()) { // from class: X.15ce
                    public final Object LIZ;

                    {
                        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                        this.LIZ = viewGroup;
                    }

                    @Override // X.InterfaceC20601115cc
                    public final void LIZ(Function3<? super IECExternalViewGroup, ? super IECExternalView, ? super ECExternalViewGroupAction, Unit> listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        Object obj2 = this.LIZ;
                        if (obj2 instanceof IECExternalViewGroup) {
                            ((IECExternalViewGroup) obj2).removeListener(listener);
                        }
                    }

                    @Override // X.InterfaceC20601115cc
                    public final void LIZIZ(Function3<? super IECExternalViewGroup, ? super IECExternalView, ? super ECExternalViewGroupAction, Unit> listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        Object obj2 = this.LIZ;
                        if (obj2 instanceof IECExternalViewGroup) {
                            ((IECExternalViewGroup) obj2).addListener(listener);
                        }
                    }

                    @Override // X.InterfaceC20601115cc
                    public final void LIZJ(StartLivePromotionButton view) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Object obj2 = this.LIZ;
                        if (obj2 instanceof IECExternalViewGroup) {
                            ((IECExternalViewGroup) obj2).add(view);
                        } else {
                            if (!(obj2 instanceof IExternalViewGroup)) {
                                return;
                            }
                            ((IExternalViewGroup) obj2).add(view);
                        }
                    }

                    @Override // X.InterfaceC20601115cc
                    public final void LIZLLL(StartLivePromotionButton view) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Object obj2 = this.LIZ;
                        if (obj2 instanceof IECExternalViewGroup) {
                            ((IECExternalViewGroup) obj2).remove(view);
                        } else {
                            if (!(obj2 instanceof IExternalViewGroup)) {
                                return;
                            }
                            ((IExternalViewGroup) obj2).remove(view);
                        }
                    }
                };
            }
            throw new Exception("unknown view group id!!");
        }
        throw new IllegalArgumentException("handler is not IECLiveRoomViewHandler or ILiveRoomViewHandler");
    }

    @Override // X.InterfaceC2344371Gj2
    public final void LIZIZ(ShoppingCart button, ECToolbarMain constraint) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomViewHandler) {
            ((IECLiveRoomViewHandler) obj).provideToolbarButton(button, constraint);
        } else {
            if (!(obj instanceof InterfaceC2344361Gj1)) {
                return;
            }
            ((InterfaceC2344361Gj1) obj).LJ(button, C2344151Gig.LIZ(constraint));
        }
    }

    @Override // X.InterfaceC2344371Gj2
    public final void LIZJ(ShoppingCart button, ECToolbarMain constraint) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomViewHandler) {
            ((IECLiveRoomViewHandler) obj).removeToolbarButton(button, constraint);
        } else {
            if (!(obj instanceof InterfaceC2344361Gj1)) {
                return;
            }
            ((InterfaceC2344361Gj1) obj).LJIIIIZZ(button, C2344151Gig.LIZ(constraint));
        }
    }

    @Override // X.InterfaceC2344371Gj2
    public final void LJ(InterfaceC2271211DoK widget, IECLayoutConstraint constraint) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomViewHandler) {
            ((IECLiveRoomViewHandler) obj).provideWidget(widget, constraint);
        } else {
            if (!(obj instanceof InterfaceC2344361Gj1)) {
                return;
            }
            ((InterfaceC2344361Gj1) obj).LIZIZ(widget, C2344151Gig.LIZ(constraint));
        }
    }
}
