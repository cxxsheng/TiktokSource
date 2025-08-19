package X;

import com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler;
import com.bytedance.android.ec.adapter.api.handler.toolbar.ECToolbarComponentCheckInterface;
import com.bytedance.android.ec.adapter.api.handler.toolbar.ECToolbarMatchInterface;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalButton;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalViewGroup;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECStartLivePreviewButton;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECViewGroupId;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.IECLayoutConstraint;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconModel;
import com.bytedance.android.ec.adapter.impl.adapters.views.IconModelAdapter;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GiX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344061GiX extends AbstractC2271081Do7<InterfaceC2344361Gj1, IECLiveRoomViewHandler> {
    public static final C2344061GiX LIZIZ = new C2344061GiX();

    @Override // X.AbstractC2271081Do7
    public final IECLiveRoomViewHandler LIZJ(InterfaceC2344361Gj1 interfaceC2344361Gj1) {
        final InterfaceC2344361Gj1 source = interfaceC2344361Gj1;
        Intrinsics.checkNotNullParameter(source, "source");
        return new IECLiveRoomViewHandler(source) { // from class: X.1Giz
            public final InterfaceC2344361Gj1 LIZ;

            @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler
            public final String getToolbarButtonNames() {
                return this.LIZ.getToolbarButtonNames();
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler
            public final void loadLegacyModel() {
                this.LIZ.loadLegacyModel();
            }

            {
                Intrinsics.checkNotNullParameter(source, "realHandler");
                this.LIZ = source;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler
            public final void registerToolbarButtonView(IECExternalButton viewProvider) {
                Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
                this.LIZ.LIZLLL(C2271151DoE.LIZ(viewProvider));
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler
            public final void requestDismiss(IECExternalButton button) {
                Intrinsics.checkNotNullParameter(button, "button");
                this.LIZ.LJFF(C2271151DoE.LIZ(button));
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler
            public final void requestShow(IECExternalButton button) {
                Intrinsics.checkNotNullParameter(button, "button");
                this.LIZ.LIZ(C2271151DoE.LIZ(button));
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler
            public final <M> void loadIconModel(IECExternalIconModel<M> iconModel) {
                Intrinsics.checkNotNullParameter(iconModel, "iconModel");
                this.LIZ.LJIIIZ((IExternalIconModel) new AbstractC2271081Do7<IECExternalIconModel<STATE>, IExternalIconModel<STATE>>() { // from class: X.0sM4
                    @Override // X.AbstractC2271081Do7
                    public final Object LIZJ(Object obj) {
                        IECExternalIconModel source2 = (IECExternalIconModel) obj;
                        Intrinsics.checkNotNullParameter(source2, "source");
                        return new IconModelAdapter(source2);
                    }
                }.LIZ(iconModel));
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler
            public final void registerToolbarLoadFilter(ECToolbarComponentCheckInterface loadFilter) {
                Intrinsics.checkNotNullParameter(loadFilter, "loadFilter");
                this.LIZ.LJI(NewToolbarButtonConstants.CommerceCart.INSTANCE, new AbstractC2271081Do7<ECToolbarComponentCheckInterface, ToolbarComponentCheckInterface>() { // from class: X.0sM5
                    @Override // X.AbstractC2271081Do7
                    public final ToolbarComponentCheckInterface LIZJ(ECToolbarComponentCheckInterface eCToolbarComponentCheckInterface) {
                        final ECToolbarComponentCheckInterface source2 = eCToolbarComponentCheckInterface;
                        Intrinsics.checkNotNullParameter(source2, "source");
                        return new ToolbarComponentCheckInterface() { // from class: X.0sF6
                            @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
                            public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
                                Intrinsics.checkNotNullParameter(model, "model");
                                Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                                Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                                return source2.checkThenLoad(new ECToolbarMatchInterface(model) { // from class: X.0sF5
                                    public final ToolbarMatchInterface LIZ;

                                    @Override // com.bytedance.android.ec.adapter.api.handler.toolbar.ECToolbarMatchInterface
                                    public final String getComponentExtra() {
                                        return this.LIZ.getComponentExtra();
                                    }

                                    @Override // com.bytedance.android.ec.adapter.api.handler.toolbar.ECToolbarMatchInterface
                                    public final int getComponentGroupId() {
                                        return this.LIZ.getComponentGroupId();
                                    }

                                    @Override // com.bytedance.android.ec.adapter.api.handler.toolbar.ECToolbarMatchInterface
                                    public final int getComponentId() {
                                        return this.LIZ.getComponentId();
                                    }

                                    @Override // com.bytedance.android.ec.adapter.api.handler.toolbar.ECToolbarMatchInterface
                                    public final String getComponentName() {
                                        return this.LIZ.getComponentName();
                                    }

                                    @Override // com.bytedance.android.ec.adapter.api.handler.toolbar.ECToolbarMatchInterface
                                    public final int getSource() {
                                        return this.LIZ.getSource();
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(model, "realHandler");
                                        this.LIZ = model;
                                    }

                                    @Override // com.bytedance.android.ec.adapter.api.handler.toolbar.ECToolbarMatchInterface
                                    public final void updateExtraData(String extra) {
                                        Intrinsics.checkNotNullParameter(extra, "extra");
                                        this.LIZ.updateExtraData(extra);
                                    }

                                    @Override // com.bytedance.android.ec.adapter.api.handler.toolbar.ECToolbarMatchInterface
                                    public final void setExtraDataAfterCheck(Object obj) {
                                        if (obj instanceof IECExternalButton) {
                                            this.LIZ.setExtraDataAfterCheck(C2271151DoE.LIZ((IECExternalButton) obj));
                                        } else {
                                            this.LIZ.setExtraDataAfterCheck(obj);
                                        }
                                    }
                                }, loadButton, stopLoadCallback);
                            }
                        };
                    }
                }.LIZ(loadFilter));
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler
            public final void requestDismiss(IECExternalWidget widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                this.LIZ.requestDismiss(C2271151DoE.LIZIZ(widget, false));
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler
            public final IECExternalViewGroup findViewGroupById(ECViewGroupId id) throws Exception {
                Intrinsics.checkNotNullParameter(id, "id");
                InterfaceC2344361Gj1 interfaceC2344361Gj12 = this.LIZ;
                if (id instanceof ECStartLivePreviewButton) {
                    IExternalViewGroup iExternalViewGroupLJII = interfaceC2344361Gj12.LJII();
                    Intrinsics.checkNotNullParameter(iExternalViewGroupLJII, "<this>");
                    return C2271321DoV.LIZIZ.LIZ(iExternalViewGroupLJII);
                }
                throw new Exception("unknown view group id!!");
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler
            public final void requestShow(IECExternalWidget widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                this.LIZ.requestShow(C2271151DoE.LIZIZ(widget, false));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestShow: ");
                sb.append(widget.getClass().getName());
                ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "LiveRoomViewHandlerAdapter", false);
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler
            public final void provideToolbarButton(IECExternalButton button, IECLayoutConstraint constraint) {
                Intrinsics.checkNotNullParameter(button, "button");
                Intrinsics.checkNotNullParameter(constraint, "constraint");
                this.LIZ.LJ(C2271151DoE.LIZ(button), C2344161Gih.LIZ(constraint));
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler
            public final void removeToolbarButton(IECExternalButton button, IECLayoutConstraint constraint) {
                Intrinsics.checkNotNullParameter(button, "button");
                Intrinsics.checkNotNullParameter(constraint, "constraint");
                this.LIZ.LJIIIIZZ(C2271151DoE.LIZ(button), C2344161Gih.LIZ(constraint));
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler
            public final void removeWidget(IECExternalWidget widget, IECLayoutConstraint constraint) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Intrinsics.checkNotNullParameter(constraint, "constraint");
                this.LIZ.LIZJ(C2271151DoE.LIZIZ(widget, true), C2344161Gih.LIZ(constraint));
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler
            public final void provideWidget(IECExternalWidget widget, IECLayoutConstraint constraint) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Intrinsics.checkNotNullParameter(constraint, "constraint");
                this.LIZ.LIZIZ(C2271151DoE.LIZIZ(widget, false), C2344161Gih.LIZ(constraint));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("provideWidget: ");
                sb.append(widget.getClass().getName());
                ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "LiveRoomViewHandlerAdapter", false);
            }
        };
    }
}
