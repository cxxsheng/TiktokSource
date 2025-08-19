package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.GlobalElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayCastLandscapeFeedBackBehaviorForByteCast;
import com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayCastScreenToolbarBehaviorForByteCast;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06JF, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06JF implements C06J0, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C06J0
    public final LayerDescriptor<? extends LayerContext> LIZ() {
        if (AnonymousClass0701.LIZLLL().isSaas()) {
            return new C067E<C06IF>() { // from class: X.06JB
                @Override // X.C06LK
                public final boolean loadAsync() {
                    return false;
                }

                @Override // X.C06LK
                public final Class<? extends Widget> LIZIZ() {
                    return AnonymousClass0701.LJJIII().getWidgetClass(8);
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    return LayerIndex.INDEX_0;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final ElementType LJIILLIIL(LayerContext layerContext) {
                    C06IF layerContext2 = (C06IF) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    layerContext2.LJ.getClass();
                    return C06IK.LJJIJIL;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
                public final C1627306Iq LJIJJ(LayerContext layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    C1627306Iq c1627306Iq = new C1627306Iq();
                    c1627306Iq.LIZLLL();
                    return c1627306Iq;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final boolean LJIILL(LayerContext layerContext) {
                    Episode episode;
                    C06IF layerContext2 = (C06IF) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    C06JK c06jkLJIJJLI = AnonymousClass0701.LJIJJLI();
                    if (c06jkLJIJJLI != null) {
                        C1819006xd c1819006xdLIZ = C06JH.LIZ();
                        if (c1819006xdLIZ != null && (episode = c1819006xdLIZ.a) != null) {
                            episode.isMatchEpisode();
                        }
                        return c06jkLJIJJLI.LIZJ();
                    }
                    return false;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
                public final ElementConstraint LJIJI(LayerContext layerContext) {
                    VideoViewParams videoViewParams;
                    C06IF layerContext2 = (C06IF) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    DataCenter dataCenter = layerContext2.LIZLLL;
                    boolean z = true;
                    if (dataCenter != null && !DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
                        return C15961066q.LIZ();
                    }
                    DataCenter dataCenter2 = layerContext2.LIZLLL;
                    if (dataCenter2 == null || (videoViewParams = (VideoViewParams) dataCenter2.get("live_render_view_params", (String) null)) == null || videoViewParams.a <= videoViewParams.b) {
                        z = false;
                    }
                    if (z) {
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
                    ElementConstraint elementConstraint2 = new ElementConstraint(0.0f, 211.0f);
                    ElementConstraint.Side side5 = ElementConstraint.Side.TOP;
                    elementConstraint2.LJ(side5, side5, 160.0f);
                    return elementConstraint2;
                }
            };
        }
        return new TetrisDescriptor<C06IF>() { // from class: X.06IG
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
            public final Tetris LIZ() {
                return new C06IH();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_0;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IF layerContext2 = (C06IF) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                layerContext2.LJ.getClass();
                return C06IK.LJJIJIL;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final C1627306Iq LJIJJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                C1627306Iq c1627306Iq = new C1627306Iq();
                c1627306Iq.LIZLLL();
                return c1627306Iq;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                C06IF layerContext2 = (C06IF) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                ElementConstraint elementConstraint = new ElementConstraint(0.0f, 0.0f);
                ElementConstraint.Side side = ElementConstraint.Side.LEFT;
                elementConstraint.LJ(side, side, 0.0f);
                ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
                elementConstraint.LJ(side2, side2, 0.0f);
                ElementConstraint.Side side3 = ElementConstraint.Side.BOTTOM;
                layerContext2.LJ.getClass();
                GlobalElementType globalElementType = C06IK.LJIILLIIL;
                elementConstraint.LIZJ(side3, globalElementType, side3, 0.0f);
                ElementConstraint.Side side4 = ElementConstraint.Side.TOP;
                layerContext2.LJ.getClass();
                elementConstraint.LIZJ(side4, globalElementType, side4, 0.0f);
                return elementConstraint;
            }
        };
    }

    @Override // X.C06J0
    public final C078W LIZJ(DataCenter dataCenter) {
        Episode episode;
        if (AnonymousClass0701.LIZLLL().isSaas()) {
            C06JK c06jkLJIJJLI = AnonymousClass0701.LJIJJLI();
            if (c06jkLJIJJLI != null) {
                C1819006xd c1819006xdLIZ = C06JH.LIZ();
                if (c1819006xdLIZ != null && (episode = c1819006xdLIZ.a) != null) {
                    episode.isMatchEpisode();
                }
                return c06jkLJIJJLI.LIZLLL();
            }
            return null;
        }
        return new ReplayCastLandscapeFeedBackBehaviorForByteCast();
    }

    @Override // X.C06J0
    public final C078W LIZIZ(DataCenter dataCenter, boolean z, Boolean bool, boolean z2) {
        Episode episode;
        if (AnonymousClass0701.LIZLLL().isSaas()) {
            C06JK c06jkLJIJJLI = AnonymousClass0701.LJIJJLI();
            if (c06jkLJIJJLI != null) {
                C1819006xd c1819006xdLIZ = C06JH.LIZ();
                if (c1819006xdLIZ != null && (episode = c1819006xdLIZ.a) != null) {
                    episode.isMatchEpisode();
                }
                return c06jkLJIJJLI.LIZIZ();
            }
            return null;
        }
        if (z) {
            return new ReplayCastScreenToolbarBehaviorForByteCast(dataCenter, false, false);
        }
        return new ReplayCastScreenToolbarBehaviorForByteCast(dataCenter, true, z2);
    }
}
