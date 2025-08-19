package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.progressbar.PlayAreaTetris;
import com.bytedance.android.livesdk.chatroom.progressbar.highlight.MatchHighLightWidget;
import com.bytedance.android.livesdk.chatroom.progressbar.player.PlayerProgressBridge;
import com.bytedance.android.livesdk.chatroom.progressbar.widget.VSPlayerControlWidget;
import com.bytedance.android.livesdk.chatroom.vs.VSRoomLifeCycleObserver;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.chatroom.widget.PlayerShadowWidget;
import com.bytedance.android.livesdk.chatroom.widget.PlayerVisibilityControllerWidget;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1612906Dc implements InterfaceC1608306Bi, C07VH {
    @Override // X.InterfaceC1608306Bi
    public final void LJIILIIL() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1608306Bi
    public final Class<? extends Widget> LJIIIZ() {
        return C1637306Mm.class;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06DX] */
    @Override // X.InterfaceC1608306Bi
    public final C06DX LIZ() {
        return new C06FY<MiddlewareBaseLayerContext>() { // from class: X.06DX
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return PlayerVisibilityControllerWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getMatchLandVisibilityController();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C06DN.LIZIZ(layerContext2)) {
                    if (C06DN.LIZLLL(layerContext2) || C1628506Jc.LJ(layerContext2)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06Dd] */
    @Override // X.InterfaceC1608306Bi
    public final C1613006Dd LIZIZ() {
        return new C06FY<MiddlewareBaseLayerContext>() { // from class: X.06Dd
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return MatchHighLightWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getMatchHighLight();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C06DN.LIZLLL(layerContext2) && VSSettingKeys.LIVE_VS_LIVE_ENABLE_PLAY_BACK.getValue().booleanValue()) {
                    return true;
                }
                return false;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06DK] */
    @Override // X.InterfaceC1608306Bi
    public final C06DK LIZLLL() {
        return new C067E<MiddlewareBaseLayerContext>() { // from class: X.06DK
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return VSPlayerControlWidget.class;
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
                return layerContext2.getElementList().getMatchLandPlayControl();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C06DN.LIZIZ(layerContext2) && C06DN.LIZLLL(layerContext2)) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                ElementConstraint elementConstraint = new ElementConstraint(-2.0f, 36.0f);
                ElementConstraint.Side side = ElementConstraint.Side.LEFT;
                elementConstraint.LIZJ(side, layerContext2.getElementList().getShadowPlayer(), side, 12.0f);
                if (PadConfigUtils.LIZJ()) {
                    ElementConstraint.Side side2 = ElementConstraint.Side.BOTTOM;
                    elementConstraint.LJ(side2, side2, 16.0f);
                    return elementConstraint;
                }
                ElementConstraint.Side side3 = ElementConstraint.Side.BOTTOM;
                elementConstraint.LIZJ(side3, layerContext2.getElementList().getShadowPlayer(), side3, 16.0f);
                return elementConstraint;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06Db] */
    @Override // X.InterfaceC1608306Bi
    public final C1612806Db LJFF() {
        return new TetrisDescriptor<MiddlewareBaseLayerContext>() { // from class: X.06Db
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
            public final Tetris LIZ() {
                return new PlayAreaTetris();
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
                return layerContext2.getElementList().getProgressBar();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audiencePortraitPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.2d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (!C06DN.LIZLLL(layerContext2) && !C1628506Jc.LJ(layerContext2)) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return LJIJ(new ALambdaS887S0100000_3(layerContext2, 216));
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06DY] */
    @Override // X.InterfaceC1608306Bi
    public final C06DY LJII() {
        return new C067E<MiddlewareBaseLayerContext>() { // from class: X.06DY
            @Override // X.C06LK
            public final boolean loadAsync() {
                return false;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return PlayerShadowWidget.class;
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
                return layerContext2.getElementList().getPlayerShadow();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audiencePortraitPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.2d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (!C06DN.LIZLLL(layerContext2) && !C1628506Jc.LJ(layerContext2)) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C06DN.LIZIZ(layerContext2)) {
                    ElementConstraint elementConstraint = new ElementConstraint(0.0f, 0.0f);
                    ElementConstraint.Side side = ElementConstraint.Side.TOP;
                    elementConstraint.LJ(side, side, 0.0f);
                    ElementConstraint.Side side2 = ElementConstraint.Side.LEFT;
                    elementConstraint.LJ(side2, side2, 0.0f);
                    ElementConstraint.Side side3 = ElementConstraint.Side.RIGHT;
                    elementConstraint.LJ(side3, side3, 0.0f);
                    ElementConstraint.Side side4 = ElementConstraint.Side.BOTTOM;
                    elementConstraint.LJ(side4, side4, 0.0f);
                    elementConstraint.LJIIIIZZ = true;
                    return elementConstraint;
                }
                ElementConstraint elementConstraint2 = new ElementConstraint(0.0f, 0.0f);
                ElementConstraint.Side side5 = ElementConstraint.Side.TOP;
                elementConstraint2.LIZJ(side5, layerContext2.getElementList().getShadowPlayer(), side5, 0.0f);
                ElementConstraint.Side side6 = ElementConstraint.Side.BOTTOM;
                elementConstraint2.LIZJ(side6, layerContext2.getElementList().getShadowPlayer(), side6, 0.0f);
                ElementConstraint.Side side7 = ElementConstraint.Side.LEFT;
                ElementType elementType = ElementType.LIZLLL;
                elementConstraint2.LIZJ(side7, elementType, side7, 0.0f);
                ElementConstraint.Side side8 = ElementConstraint.Side.RIGHT;
                elementConstraint2.LIZJ(side8, elementType, side8, 0.0f);
                elementConstraint2.LJIIIIZZ = true;
                return elementConstraint2;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06DZ] */
    @Override // X.InterfaceC1608306Bi
    public final C06DZ LJIIIIZZ() {
        return new C06FY<MiddlewareBaseLayerContext>() { // from class: X.06DZ
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return PlayerVisibilityControllerWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getPortraitVisibilityController();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audiencePortraitPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.2d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C06DN.LIZJ(layerContext2)) {
                    if (C06DN.LIZLLL(layerContext2) || C1628506Jc.LJ(layerContext2)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    @Override // X.InterfaceC1608306Bi
    public final Map<Integer, Class<? extends View>> getPreTetrisLayout() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d4199), null));
    }

    @Override // X.InterfaceC1608306Bi
    public final List<InterfaceC1131904Oc> LIZJ(DataCenter dataCenter) {
        return CollectionsKt__CollectionsJVMKt.listOf(new VSRoomLifeCycleObserver(dataCenter));
    }

    @Override // X.InterfaceC1608306Bi
    public final C1715506gw LJIILJJIL(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new C1715506gw(dataCenter);
    }

    @Override // X.InterfaceC1608306Bi
    public final void LJIIJJI(Bundle bundle, DataCenter dataCenter) {
        if (dataCenter != null && bundle != null) {
            int i = bundle.getInt("first_show_play_from", -1);
            long j = bundle.getLong("first_show_play_position", 0L);
            String string = bundle.getString("vs_highlight_play_from_tips", null);
            long j2 = bundle.getLong("vs_highlight_play_from_tips_duration", 0L);
            if (i != -1) {
                dataCenter.lambda$put$1("cmd_first_show_at_latest", Boolean.FALSE);
                dataCenter.lambda$put$1("data_first_show_play_from", Integer.valueOf(i));
                dataCenter.lambda$put$1("data_first_show_play_position", Long.valueOf(j));
                bundle.remove("first_show_play_from");
                bundle.remove("first_show_play_position");
                if (string != null) {
                    dataCenter.lambda$put$1("data_vs_highlight_tips_params", new C1613106De(string, j2));
                }
            }
        }
    }

    @Override // X.InterfaceC1608306Bi
    public final PlayerProgressBridge LJIIJ(C1718006hL c1718006hL, long j, DataCenter dataCenter, LifecycleOwner owner, C1714906gq config) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(config, "config");
        return new PlayerProgressBridge(c1718006hL, j, dataCenter, owner, config);
    }
}
