package com.bytedance.android.livesdk.castscreen.api;

import X.C04OL;
import X.C04YG;
import X.C067E;
import X.C06FY;
import X.C1567305y8;
import X.C1616406El;
import X.C1627510sLS;
import X.C183P;
import X.C2273021DrF;
import android.view.View;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.GlobalElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil;
import com.bytedance.android.livesdk.castscreen.views.PortraitStreamCastScreenMaskWidget;
import com.bytedance.android.livesdk.castscreen.views.bytecast.GameCastScreenEntryWidgetForByteCast;
import com.bytedance.android.livesdk.castscreen.views.bytecast.GameCastScreenLiveConnectWidgetForByteCast;
import com.bytedance.android.livesdk.castscreen.views.bytecast.MultiDeviceEntryWidget;
import com.bytedance.android.livesdk.castscreen.views.bytecast.PortraitCastScreenServiceWidgetForByteCast;
import com.bytedance.android.livesdk.castscreen.views.bytecast.ToolbarGameCastBehaviorForByteCast;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class CastScreenDependence {
    public final <T> Class<T> LIZIZ() {
        if (LiveByteCastUIManager.LJIILJJIL()) {
            return GameCastScreenLiveConnectWidgetForByteCast.class;
        }
        return null;
    }

    public final LayerDescriptorList LIZJ() {
        LayerDescriptorList layerDescriptorList = new LayerDescriptorList();
        layerDescriptorList.add(new C1616406El());
        layerDescriptorList.add(new C067E<C1567305y8>() { // from class: X.06DD
            @Override // X.C06LK
            public final boolean loadAsync() {
                return false;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return PortraitStreamCastScreenMaskWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final LayerType LJIJJLI() {
                return C15821061g.LIZJ;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_0;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getCastScreenPortraitStreamMask();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return C15961066q.LIZ();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final C1627306Iq LJIJJ(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                C1627306Iq c1627306Iq = new C1627306Iq();
                c1627306Iq.LIZ(layerContext2.getElementList().getCastScreen());
                return c1627306Iq;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Room roomLJIJ;
                Room roomLJIJ2;
                RoomAuthStatus roomAuthStatus;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C06AF.LIZ(layerContext2) || (roomLJIJ = C1618306Fe.LJIJ(layerContext2)) == null || roomLJIJ.isStar() || !C07NN.LIZLLL(layerContext2.getDataCenter()).Hg(PaidSceneEnum.PAID_ROOM) || (roomLJIJ2 = C1618306Fe.LJIJ(layerContext2)) == null || (roomAuthStatus = roomLJIJ2.mRoomAuthStatus) == null || roomAuthStatus.castScreen != 1 || !C1618306Fe.LJIIJ(layerContext2) || LiveByteCastUIManager.LJIILJJIL()) {
                    return false;
                }
                return true;
            }
        });
        layerDescriptorList.add(new C067E<C1567305y8>() { // from class: X.06Ej
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final LayerType LJIJJLI() {
                return C15821061g.LIZJ;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                if (LiveByteCastUIManager.LJIILJJIL()) {
                    return GameCastScreenEntryWidgetForByteCast.class;
                }
                return null;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_2;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getCastScreenEntry();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                C1567305y8 layerContext2 = (C1567305y8) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return LJIJ(new ALambdaS887S0100000_3(layerContext2, BalanceExecutionNormalLow.ID));
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final C1627306Iq LJIJJ(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                C1627306Iq c1627306Iq = new C1627306Iq();
                c1627306Iq.LIZ(layerContext2.getElementList().getMultiEffectWidget());
                return c1627306Iq;
            }

            /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x00fe  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x0100  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x010c  */
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJIILL(com.bytedance.android.live.core.tetris.layer.LayerContext r8) {
                /*
                    Method dump skipped, instructions count: 274
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1616206Ej.LJIILL(com.bytedance.android.live.core.tetris.layer.LayerContext):boolean");
            }
        });
        layerDescriptorList.add(new C067E<C1567305y8>() { // from class: X.06CC
            @Override // X.C06LK
            public final boolean loadAsync() {
                return false;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return C06HI.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final LayerType LJIJJLI() {
                return C15821061g.LIZJ;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_1;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getShadowLivePlayerBottom();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return !DataCenterExtensionsKt.isAnchor(layerContext2.getDataCenter(), false);
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                ElementConstraint elementConstraint = new ElementConstraint(0.0f, 0.0f);
                ElementConstraint.Side side = ElementConstraint.Side.LEFT;
                elementConstraint.LIZJ(side, layerContext2.getElementList().getShadowPlayer(), side, 0.0f);
                ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
                elementConstraint.LIZJ(side2, layerContext2.getElementList().getShadowPlayer(), side2, 0.0f);
                ElementConstraint.Side side3 = ElementConstraint.Side.TOP;
                GlobalElementType shadowPlayer = layerContext2.getElementList().getShadowPlayer();
                ElementConstraint.Side side4 = ElementConstraint.Side.BOTTOM;
                elementConstraint.LIZJ(side3, shadowPlayer, side4, 0.0f);
                elementConstraint.LJ(side4, side4, 0.0f);
                return elementConstraint;
            }
        });
        layerDescriptorList.add(new C06FY<C1567305y8>() { // from class: X.06Ek
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return PortraitCastScreenServiceWidgetForByteCast.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final LayerType LJIJJLI() {
                return C15821061g.LIZJ;
            }

            @Override // X.C06FY, com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_SERVICE;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getPortraitCastScreenConnect();
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJIILL(com.bytedance.android.live.core.tetris.layer.LayerContext r7) {
                /*
                    r6 = this;
                    X.05y7 r7 = (X.C1567205y7) r7
                    java.lang.String r0 = "layerContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    boolean r0 = X.C1618306Fe.LIZJ(r7)
                    r5 = 0
                    if (r0 != 0) goto L8d
                    boolean r0 = com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager.LJIILLIIL()
                    if (r0 != 0) goto L8d
                    boolean r0 = X.C1618306Fe.LJIIJ(r7)
                    if (r0 == 0) goto L8d
                    com.bytedance.android.livesdk.chatroom.RoomContext r0 = r7.LIZIZ()
                    if (r0 == 0) goto Lfc
                    X.04Zt r0 = r0.getRoom()
                    if (r0 == 0) goto Lfc
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
                    if (r0 == 0) goto Lfc
                    com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r0.getStreamUrl()
                    if (r0 == 0) goto Lfc
                    int r0 = r0.streamOrientation
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                L3a:
                    boolean r0 = X.C1618306Fe.LJIIL(r7)
                    r2 = 1
                    if (r0 == 0) goto Lc8
                    boolean r0 = X.C1618306Fe.LJIILL(r7)
                    if (r0 != 0) goto Lf9
                L47:
                    r1 = 1
                L48:
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = X.C1618306Fe.LJIJ(r7)
                    if (r0 == 0) goto L8e
                    com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r0.getRoomAuthStatus()
                    if (r0 == 0) goto L8e
                    int r0 = r0.castScreenExplicit
                    if (r0 != r2) goto L8e
                L58:
                    r4 = 1
                L59:
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "orientation = "
                    r2.append(r0)
                    r2.append(r3)
                    java.lang.String r0 = ", isHorizontal = "
                    r2.append(r0)
                    r2.append(r1)
                    java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    java.lang.String r0 = "PortraitLiveCastScreenWidgetDescriptor"
                    com.bytedance.android.live.core.log.ALogger.i(r0, r2)
                    if (r1 != 0) goto L7e
                    boolean r0 = X.C1618306Fe.LIZLLL(r7)
                    if (r0 == 0) goto L84
                L7e:
                    boolean r0 = X.C1618306Fe.LIZLLL(r7)
                    if (r0 == 0) goto L8d
                L84:
                    if (r4 == 0) goto L8d
                    boolean r0 = com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager.LJIILJJIL()
                    if (r0 == 0) goto L8d
                    r5 = 1
                L8d:
                    return r5
                L8e:
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = X.C1618306Fe.LJIJ(r7)
                    if (r0 == 0) goto L9f
                    com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r0.getRoomAuthStatus()
                    if (r0 == 0) goto L9f
                    int r0 = r0.castScreen
                    if (r0 != r2) goto L9f
                    goto L58
                L9f:
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.getDataCenter()
                    X.07PA r0 = X.C07NN.LIZLLL(r0)
                    boolean r0 = r0.ch()
                    if (r0 == 0) goto Lc6
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = X.C1618306Fe.LJIJ(r7)
                    if (r0 == 0) goto Lc6
                    com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r0.getRoomAuthStatus()
                    if (r0 == 0) goto Lc6
                    com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus$RoomAuthSpecialStyle r0 = r0.roomAuthSpecialStyle
                    if (r0 == 0) goto Lc6
                    com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus$Style r0 = r0.castScreenAuth
                    if (r0 == 0) goto Lc6
                    int r0 = r0.unableStyle
                    if (r0 != r2) goto Lc6
                    goto L58
                Lc6:
                    r4 = 0
                    goto L59
                Lc8:
                    if (r3 == 0) goto Lf9
                    int r0 = r3.intValue()
                    if (r0 != 0) goto Lf0
                    com.bytedance.android.livesdk.chatroom.RoomContext r0 = r7.LIZIZ()
                    if (r0 == 0) goto Lf9
                    X.04Zy r0 = r0.Sn1()
                    if (r0 == 0) goto Lf9
                    java.lang.Object r0 = r0.getValue()
                    kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                    if (r0 == 0) goto Lf9
                    java.lang.Object r0 = r0.invoke()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r1 = r0.booleanValue()
                    goto L48
                Lf0:
                    int r1 = r3.intValue()
                    r0 = 2
                    if (r1 != r0) goto Lf9
                    goto L47
                Lf9:
                    r1 = 0
                    goto L48
                Lfc:
                    r3 = 0
                    goto L3a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1616306Ek.LJIILL(com.bytedance.android.live.core.tetris.layer.LayerContext):boolean");
            }
        });
        layerDescriptorList.add(new C067E<C1567305y8>() { // from class: X.06Em
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return MultiDeviceEntryWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final LayerType LJIJJLI() {
                return C15821061g.LIZJ;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_2;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                layerContext2.getElementList().getClass();
                return MiddlewareBaseLayerContext.MiddlewareElements.LLILII;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                C1567305y8 layerContext2 = (C1567305y8) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return LJIJ(new ALambdaS887S0100000_3(layerContext2, 161));
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                DataCenter dataCenter;
                Room room;
                StreamUrl streamUrl;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (!C1616606En.LIZ.getValue().booleanValue() || PadConfigUtils.LIZ() || DataCenterExtensionsKt.isAnchor(layerContext2.getDataCenter(), false) || !LivePlatformPlayerManager.INSTANCE.isVideoHorizontal() || (((dataCenter = layerContext2.getDataCenter()) != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (streamUrl = room.getStreamUrl()) != null && streamUrl.streamOrientation == 1) || C1618306Fe.LJIIL(layerContext2) || VSMediaUIConfigHelper.LIZ(layerContext2))) {
                    return false;
                }
                if ((!LivePadAndPcPlayUtil.LJFF() || !LivePadAndPcPlayUtil.LJI(layerContext2.getDataCenter())) && !LivePadAndPcPlayUtil.LJIIIIZZ(layerContext2.getDataCenter())) {
                    return false;
                }
                return true;
            }
        });
        return layerDescriptorList;
    }

    public final List<Pair<C1627510sLS, Disposable>> LIZ(DataCenter dataCenter) {
        boolean z;
        Pair pairLIZ;
        Pair pairLIZ2;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ArrayList arrayList = new ArrayList();
        int iHashCode = 0;
        if (C04OL.LIZ && C04OL.LJ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Object objLookup = C2273021DrF.b.lookup(C04OL.LJIIIIZZ, Pair.class, AFLambdaS299S0000000_3.get$arr$(58));
            Intrinsics.checkNotNull(objLookup, "null cannot be cast to non-null type kotlin.Pair<com.bytedance.live.datacontext.DataContext, io.reactivex.disposables.Disposable>");
            pairLIZ = (Pair) objLookup;
        } else {
            pairLIZ = C183P.LIZ(AFLambdaS299S0000000_3.get$arr$(59));
        }
        C183P.LIZLLL(Integer.valueOf(dataCenter.hashCode() - 1897823386), (C1627510sLS) pairLIZ.getFirst());
        if (C04OL.LIZ && C04OL.LJFF) {
            Object objLookup2 = C2273021DrF.b.lookup(C04OL.LJIIIZ, Pair.class, AFLambdaS299S0000000_3.get$arr$(55));
            Intrinsics.checkNotNull(objLookup2, "null cannot be cast to non-null type kotlin.Pair<com.bytedance.live.datacontext.DataContext, io.reactivex.disposables.Disposable>");
            pairLIZ2 = (Pair) objLookup2;
        } else {
            pairLIZ2 = C183P.LIZ(AFLambdaS299S0000000_3.get$arr$(56));
        }
        C183P.LIZLLL(Integer.valueOf(dataCenter.hashCode() + 1242957593), (C1627510sLS) pairLIZ2.getFirst());
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ2.getFirst();
        StringBuilder sb = StringBuilderCache.get();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null) {
            iHashCode = roomContextLIZLLL.hashCode();
        }
        sb.append(iHashCode);
        sb.append("CastScreenViewModel");
        C183P.LIZLLL(StringBuilderCache.release(sb), c1627510sLS);
        arrayList.add(pairLIZ);
        arrayList.add(pairLIZ2);
        return arrayList;
    }

    public final ToolbarGameCastBehaviorForByteCast LIZLLL(Room room, View.OnClickListener onClickListener, RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(room, "room");
        if (LiveByteCastUIManager.LJIILJJIL() && LiveByteCastManager.LIZ()) {
            return new ToolbarGameCastBehaviorForByteCast(onClickListener);
        }
        return null;
    }
}
