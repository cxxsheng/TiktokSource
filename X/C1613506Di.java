package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickRecordWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickShotLayerWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickShotWidget;
import com.bytedance.android.livesdk.chatroom.widget.quickshot.QuickShotParam;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Di, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1613506Di implements InterfaceC1608806Bn, InterfaceC1154204Wr, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06DL] */
    @Override // X.InterfaceC1608806Bn
    public final C06DL LIZ() {
        return new C067E<MiddlewareBaseLayerContext>() { // from class: X.06DL
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return C1958807f5.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_7;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getQuickShotLayer();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C06DN.LIZJ(layerContext2) && C06DN.LIZLLL(layerContext2)) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                ElementConstraint elementConstraint = new ElementConstraint(0.0f, 0.0f);
                ElementConstraint.Side side = ElementConstraint.Side.LEFT;
                elementConstraint.LJ(side, side, 0.0f);
                ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
                elementConstraint.LJ(side2, side2, 0.0f);
                ElementConstraint.Side side3 = ElementConstraint.Side.BOTTOM;
                elementConstraint.LJ(side3, side3, 0.0f);
                ElementConstraint.Side side4 = ElementConstraint.Side.TOP;
                elementConstraint.LJ(side4, side4, 0.0f);
                return elementConstraint;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06DO] */
    @Override // X.InterfaceC1608806Bn
    public final C06DO LJII() {
        return new TetrisDescriptor<MiddlewareBaseLayerContext>() { // from class: X.06DO
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
            public final Tetris LIZ() {
                return new LiveTetris() { // from class: X.06Gz
                    public ViewGroup o;
                    public ViewGroup p;

                    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
                    public final void LJJIJLIJ() {
                        boolean z;
                        IRoom iRoomLJ;
                        IRoomAuthStatus roomAuthStatus;
                        IRoom iRoomLJ2;
                        IRoomAuthStatus roomAuthStatus2;
                        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
                        if (dataCenter != null && (iRoomLJ2 = DataCenterExtensionsKt.LJ(dataCenter)) != null && (roomAuthStatus2 = iRoomLJ2.getRoomAuthStatus()) != null && roomAuthStatus2.enableLandscapeQuickRecord()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            ViewGroup viewGroup = this.p;
                            if (viewGroup != null) {
                                viewGroup.setVisibility(0);
                            }
                            ViewGroup viewGroup2 = this.p;
                            if (viewGroup2 != null) {
                                LJJIL(viewGroup2, LandscapeQuickRecordWidget.class, true, false, null);
                            }
                        } else {
                            ViewGroup viewGroup3 = this.p;
                            if (viewGroup3 != null) {
                                viewGroup3.setVisibility(8);
                            }
                        }
                        DataCenter dataCenter2 = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
                        if (dataCenter2 != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter2)) != null && (roomAuthStatus = iRoomLJ.getRoomAuthStatus()) != null && roomAuthStatus.enableLandscapeQuickShot()) {
                            ViewGroup viewGroup4 = this.o;
                            if (viewGroup4 != null) {
                                viewGroup4.setVisibility(0);
                            }
                            ViewGroup viewGroup5 = this.o;
                            if (viewGroup5 != null) {
                                LJJIL(viewGroup5, LandscapeQuickShotWidget.class, true, false, null);
                                return;
                            }
                            return;
                        }
                        ViewGroup viewGroup6 = this.o;
                        if (viewGroup6 == null) {
                            return;
                        }
                        viewGroup6.setVisibility(8);
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
                    public final View LJJIIZ(C1699506eM inflater) {
                        Intrinsics.checkNotNullParameter(inflater, "inflater");
                        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d408e);
                        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.vaa);
                        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.var);
                        return viewLIZJ;
                    }
                };
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_4;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getLandscapeRecordAndShot();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return LJIJ(new ALambdaS887S0100000_3(layerContext2, 986));
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                boolean z;
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (!C06DN.LIZIZ(layerContext2) && !PadConfigUtils.LIZJ()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!C06DN.LIZ(layerContext2) && z && C06DN.LIZLLL(layerContext2) && !PadConfigUtils.LIZJ()) {
                    return true;
                }
                return false;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06Dj] */
    @Override // X.InterfaceC1608806Bn
    public final C1613606Dj LJIIIZ() {
        return new C067E<MiddlewareBaseLayerContext>() { // from class: X.06Dj
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return LandscapeQuickShotLayerWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_6;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getQuickShotLayer();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                IRoom iRoomLJ;
                boolean z;
                IRoomAuthStatus roomAuthStatus;
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                DataCenter dataCenter = layerContext2.getDataCenter();
                if (dataCenter != null) {
                    iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter);
                } else {
                    iRoomLJ = null;
                }
                if (!C06DN.LIZIZ(layerContext2) && !PadConfigUtils.LIZJ()) {
                    z = false;
                } else {
                    z = true;
                }
                if ((iRoomLJ == null || !iRoomLJ.isMergeVSRoom() || !PadConfigUtils.LIZJ()) && !C06DN.LIZ(layerContext2) && iRoomLJ != null && (roomAuthStatus = iRoomLJ.getRoomAuthStatus()) != null && roomAuthStatus.enableLandscapeQuickShot() && z && iRoomLJ.isMergeVSRoom()) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                ElementConstraint elementConstraint = new ElementConstraint(0.0f, 0.0f);
                ElementConstraint.Side side = ElementConstraint.Side.RIGHT;
                elementConstraint.LIZJ(side, layerContext2.getElementList().getShadowPlayer(), side, 0.0f);
                ElementConstraint.Side side2 = ElementConstraint.Side.TOP;
                elementConstraint.LIZJ(side2, layerContext2.getElementList().getShadowPlayer(), side2, 0.0f);
                ElementConstraint.Side side3 = ElementConstraint.Side.LEFT;
                elementConstraint.LIZJ(side3, layerContext2.getElementList().getShadowPlayer(), side3, 0.0f);
                ElementConstraint.Side side4 = ElementConstraint.Side.BOTTOM;
                elementConstraint.LIZJ(side4, layerContext2.getElementList().getShadowPlayer(), side4, 0.0f);
                return elementConstraint;
            }
        };
    }

    @Override // X.InterfaceC1154204Wr
    public final int LIZIZ(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        return C1428360nAF.LIZ(throwable);
    }

    @Override // X.InterfaceC1154204Wr
    public final String LJIIIIZZ(Context context, Bitmap bitmap) {
        return C0IJT.LIZ(context, bitmap, "douyin_photo_share");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.06ou] */
    @Override // X.InterfaceC1608806Bn
    public final C1764906ou LIZLLL(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new AbstractC1941107cE(context, dataCenter) { // from class: X.06ou
            public final Context LJFF;
            public final DataCenter LJI;

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return C1765306oy.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                ToolbarButton toolbarButton = ToolbarButton.QUICK_SCREEN_SHOT;
                return new C1940907cC(toolbarButton, toolbarButton, null, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 7);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LJFF = context;
                this.LJI = dataCenter;
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(button, "button");
                DataCenter dataCenter2 = this.LJI;
                Boolean bool = Boolean.TRUE;
                Boolean bool2 = (Boolean) dataCenter2.get("data_is_portrait", (String) bool);
                if (DataCenterExtensionsKt.LJ(this.LJI).isMergeVSRoom() && bool2.booleanValue()) {
                    Boolean bool3 = (Boolean) this.LJI.get("data_is_portrait", (String) bool);
                    Context context2 = this.LJFF;
                    IRoom iRoomLJ = DataCenterExtensionsKt.LJ(this.LJI);
                    Intrinsics.checkNotNull(bool3);
                    return new C1767006pF(iRoomLJ, context2, bool3.booleanValue());
                }
                return null;
            }
        };
    }

    @Override // X.InterfaceC1608806Bn
    public final void LJFF(DataCenter dataCenter, QuickShotParam param) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(param, "param");
        dataCenter.lambda$put$1("data_live_quickshot_auto_observe", param);
    }

    @Override // X.InterfaceC1608806Bn
    public final C1767006pF LIZJ(Room room, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        return new C1767006pF(room, context, z);
    }
}
