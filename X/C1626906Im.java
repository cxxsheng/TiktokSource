package X;

import android.content.Context;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.GlobalElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayLandscapeGestureWidget;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayPlayControlWidget;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayPlayerViewLockGuideWidget;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayPlayerVisibilityControllerWidget;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.thumbprogress.ThumbProcessWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1626906Im {
    public final Map<String, LayerDescriptor<? extends LayerContext>> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("DES_VideoPlayerTetrisDescriptor", new C06J9() { // from class: X.06JI
        @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
        public final Tetris LIZ() {
            return new C1701006eb();
        }
    }), TuplesKt.to("DES_LandscapeVideoPlayerTetrisDescriptor", new C06J8() { // from class: X.06JJ
        @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
        public final Tetris LIZ() {
            return new C1701106ec();
        }
    }), TuplesKt.to("DES_VSLandscapeGestureWidgetDescriptor", new ReplayWidgetDescriptor<C06IF>() { // from class: X.06JA
        @Override // X.C06LK
        public final boolean loadAsync() {
            return true;
        }

        @Override // X.C06LK
        public final Class<? extends Widget> LIZIZ() {
            return ReplayLandscapeGestureWidget.class;
        }

        @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
        public final ElementType LJIILLIIL(LayerContext layerContext) {
            C06IF layerContext2 = (C06IF) layerContext;
            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
            layerContext2.LJ.getClass();
            return C06IK.LJJIJL;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final LayerIndex LJJIFFI(LayerContext layerContext, Function1 isState) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            return LayerIndex.INDEX_4;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final boolean LJJ(LayerContext layerContext, Function1 isState) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C06JY.class);
            if (abstractC1711206gFLIZ.LIZJ() && !abstractC1711206gFLIZ.LJIIL()) {
                return true;
            }
            return false;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final ElementConstraint LJJI(LayerContext layerContext, Function1 isState) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            ElementConstraint elementConstraint = new ElementConstraint(-1.0f, -1.0f);
            ElementConstraint.Side side = ElementConstraint.Side.TOP;
            elementConstraint.LJ(side, side, 0.0f);
            ElementConstraint.Side side2 = ElementConstraint.Side.LEFT;
            elementConstraint.LJ(side2, side2, 0.0f);
            ElementConstraint.Side side3 = ElementConstraint.Side.RIGHT;
            elementConstraint.LJ(side3, side3, 0.0f);
            ElementConstraint.Side side4 = ElementConstraint.Side.BOTTOM;
            elementConstraint.LJ(side4, side4, 0.0f);
            return elementConstraint;
        }
    }), TuplesKt.to("DES_LandscapeThumbProcessWidgetDescriptor", new ReplayWidgetDescriptor<C06IF>() { // from class: X.06Io
        @Override // X.C06LK
        public final boolean loadAsync() {
            return true;
        }

        @Override // X.C06LK
        public final Class<? extends Widget> LIZIZ() {
            return ThumbProcessWidget.class;
        }

        @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
        public final ElementType LJIILLIIL(LayerContext layerContext) {
            C06IF layerContext2 = (C06IF) layerContext;
            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
            layerContext2.LJ.getClass();
            return C06IK.LJJ;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final LayerIndex LJJIFFI(LayerContext layerContext, Function1 isState) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            return LayerIndex.INDEX_3;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final boolean LJJ(LayerContext layerContext, Function1 isState) {
            C06IF layerContext2 = (C06IF) layerContext;
            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            DataCenter dataCenter = layerContext2.LIZLLL;
            if (dataCenter != null && DataCenterExtensionsKt.LIZLLL(dataCenter, true) && (!((Boolean) isState.invoke(2)).booleanValue() || ((Boolean) isState.invoke(1)).booleanValue())) {
                return false;
            }
            return true;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final ElementConstraint LJJI(LayerContext layerContext, Function1 isState) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            ElementConstraint elementConstraint = new ElementConstraint(-1.0f, -1.0f);
            ElementConstraint.Side side = ElementConstraint.Side.LEFT;
            elementConstraint.LJ(side, side, 0.0f);
            ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
            elementConstraint.LJ(side2, side2, 0.0f);
            ElementConstraint.Side side3 = ElementConstraint.Side.TOP;
            elementConstraint.LJ(side3, side3, 0.0f);
            ElementConstraint.Side side4 = ElementConstraint.Side.BOTTOM;
            elementConstraint.LJ(side4, side4, 0.0f);
            return elementConstraint;
        }
    }), TuplesKt.to("DES_VSLandscapePlayControlWidgetDescriptor", new ReplayWidgetDescriptor<C06IF>() { // from class: X.06J5
        @Override // X.C06LK
        public final boolean loadAsync() {
            return false;
        }

        @Override // X.C06LK
        public final Class<? extends Widget> LIZIZ() {
            return ReplayPlayControlWidget.class;
        }

        @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
        public final ElementType LJIILLIIL(LayerContext layerContext) {
            C06IF layerContext2 = (C06IF) layerContext;
            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
            layerContext2.LJ.getClass();
            return C06IK.LJIILIIL;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final LayerIndex LJJIFFI(LayerContext layerContext, Function1 isState) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            return LayerIndex.INDEX_4;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final boolean LJJ(LayerContext layerContext, Function1 isState) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            if (((Boolean) isState.invoke(4)).booleanValue() || (((Boolean) isState.invoke(2)).booleanValue() && !((Boolean) isState.invoke(1)).booleanValue())) {
                return true;
            }
            return false;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final ElementConstraint LJJI(LayerContext layerContext, Function1 isState) {
            float f;
            C06IF layerContext2 = (C06IF) layerContext;
            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            C1666106Xo c1666106XoLIZ = C06Y0.LIZ(layerContext2.LIZLLL);
            ElementConstraint elementConstraint = new ElementConstraint(-2.0f, 36.0f);
            ElementConstraint.Side side = ElementConstraint.Side.LEFT;
            layerContext2.LJ.getClass();
            GlobalElementType globalElementType = C06IK.LJIILLIIL;
            c1666106XoLIZ.getClass();
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class);
            Context context = layerContext2.LIZ;
            abstractC1711206gFLIZ.getClass();
            elementConstraint.LIZJ(side, globalElementType, side, C1701206ed.LJIILLIIL(context) + 12.0f);
            if (PadConfigUtils.LIZJ()) {
                ElementConstraint.Side side2 = ElementConstraint.Side.BOTTOM;
                if (PadConfigUtils.LIZJ()) {
                    f = 20.0f;
                } else {
                    f = 8.0f;
                }
                elementConstraint.LJ(side2, side2, f);
                return elementConstraint;
            }
            ElementConstraint.Side side3 = ElementConstraint.Side.BOTTOM;
            layerContext2.LJ.getClass();
            elementConstraint.LIZJ(side3, globalElementType, side3, 23.0f);
            return elementConstraint;
        }
    }), TuplesKt.to("DES_VSPlayerVisibilityDescriptor", new C06FY<C06IF>() { // from class: X.06IT
        @Override // X.C06LK
        public final Class<? extends Widget> LIZIZ() {
            return ReplayPlayerVisibilityControllerWidget.class;
        }

        @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
        public final boolean LJIILL(LayerContext layerContext) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            return true;
        }

        @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
        public final ElementType LJIILLIIL(LayerContext layerContext) {
            C06IF layerContext2 = (C06IF) layerContext;
            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
            layerContext2.LJ.getClass();
            return C06IK.LJIILL;
        }
    }), TuplesKt.to("DES_VSPlayerViewLockGuideWidgetDescriptor", new ReplayWidgetDescriptor<C06IF>() { // from class: X.06In
        @Override // X.C06LK
        public final boolean loadAsync() {
            return false;
        }

        @Override // X.C06LK
        public final Class<? extends Widget> LIZIZ() {
            return ReplayPlayerViewLockGuideWidget.class;
        }

        @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
        public final ElementType LJIILLIIL(LayerContext layerContext) {
            C06IF layerContext2 = (C06IF) layerContext;
            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
            layerContext2.LJ.getClass();
            return C06IK.LJIIJ;
        }

        @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
        public final C1627306Iq LJIJJ(LayerContext layerContext) {
            C06IF layerContext2 = (C06IF) layerContext;
            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
            C1627306Iq c1627306Iq = new C1627306Iq();
            layerContext2.LJ.getClass();
            c1627306Iq.LIZ(C06IK.LJIIL);
            return c1627306Iq;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final LayerIndex LJJIFFI(LayerContext layerContext, Function1 isState) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            return LayerIndex.INDEX_4;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final boolean LJJ(LayerContext layerContext, Function1 isState) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            if (((Boolean) isState.invoke(4)).booleanValue() && AnonymousClass0731.LJIILIIL.LIZ().booleanValue()) {
                return true;
            }
            return false;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final ElementConstraint LJJI(LayerContext layerContext, Function1 isState) {
            C06IF layerContext2 = (C06IF) layerContext;
            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
            ElementConstraint.Side side = ElementConstraint.Side.LEFT;
            layerContext2.LJ.getClass();
            GlobalElementType globalElementType = C06IK.LJIILLIIL;
            elementConstraint.LIZJ(side, globalElementType, side, 11.5f);
            ElementConstraint.Side side2 = ElementConstraint.Side.TOP;
            layerContext2.LJ.getClass();
            elementConstraint.LIZJ(side2, globalElementType, side2, 0.0f);
            ElementConstraint.Side side3 = ElementConstraint.Side.BOTTOM;
            layerContext2.LJ.getClass();
            elementConstraint.LIZJ(side3, globalElementType, side3, 0.0f);
            return elementConstraint;
        }
    }), TuplesKt.to("DES_VSPortraitGestureWidgetDescriptor", new ReplayWidgetDescriptor<C06IF>() { // from class: X.06Ib
        @Override // X.C06LK
        public final boolean loadAsync() {
            return true;
        }

        @Override // X.C06LK
        public final Class<? extends Widget> LIZIZ() {
            return ViewOnTouchListenerC1729906jG.class;
        }

        @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
        public final ElementType LJIILLIIL(LayerContext layerContext) {
            C06IF layerContext2 = (C06IF) layerContext;
            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
            layerContext2.LJ.getClass();
            return C06IK.LJJIL;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final LayerIndex LJJIFFI(LayerContext layerContext, Function1 isState) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            return LayerIndex.INDEX_0;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final boolean LJJ(LayerContext layerContext, Function1 isState) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            if (!((Boolean) isState.invoke(4)).booleanValue() || !((Boolean) isState.invoke(1)).booleanValue()) {
                return true;
            }
            return false;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
        public final ElementConstraint LJJI(LayerContext layerContext, Function1 isState) {
            C06IF layerContext2 = (C06IF) layerContext;
            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
            Intrinsics.checkNotNullParameter(isState, "isState");
            ElementConstraint elementConstraint = new ElementConstraint(0.0f, 0.0f);
            ElementConstraint.Side side = ElementConstraint.Side.LEFT;
            layerContext2.LJ.getClass();
            GlobalElementType globalElementType = C06IK.LJIILLIIL;
            elementConstraint.LIZJ(side, globalElementType, side, 0.0f);
            ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
            layerContext2.LJ.getClass();
            elementConstraint.LIZJ(side2, globalElementType, side2, 0.0f);
            ElementConstraint.Side side3 = ElementConstraint.Side.BOTTOM;
            layerContext2.LJ.getClass();
            elementConstraint.LIZJ(side3, globalElementType, side3, 0.0f);
            ElementConstraint.Side side4 = ElementConstraint.Side.TOP;
            layerContext2.LJ.getClass();
            elementConstraint.LIZJ(side4, globalElementType, side4, 0.0f);
            return elementConstraint;
        }
    }));
}
