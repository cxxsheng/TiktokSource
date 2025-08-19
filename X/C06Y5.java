package X;

import android.view.View;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayGestureGuideWidget;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayPlayerVisibilityControllerWidget;
import com.bytedance.android.livesdk.chatroom.replay.player.tips.impl.ReplayPlayerTipServiceImpl;
import com.bytedance.android.livesdk.chatroom.replay.player.viewcontrol.ReplayPlayerBackgroundWidget;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplaySpeedUpPlayBehavior;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs.widget.landscape.VSRoomLandscapeResetPlayerViewWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayABSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.player.ReplayPlayManageService;
import com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Y5, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06Y5 implements InterfaceC1667106Xy, C07VH {
    public final VSApplicationScope a;
    public final C1626906Im b;
    public final Map<Integer, InterfaceC1734406jz> c;
    public final Map<Integer, C06YM> d;
    public final Map<Integer, InterfaceC1679906bC> e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06JD] */
    @Override // X.InterfaceC1667106Xy
    public final C06JD LIZIZ() {
        return new ReplayWidgetDescriptor<C06IF>() { // from class: X.06JD
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return ReplayGestureGuideWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IF layerContext2 = (C06IF) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                layerContext2.LJ.getClass();
                return C06IK.LJJIJLIJ;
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
                if (ReplayRoomFragmentScopeUtil.LIZ(C06JY.class).LJFF()) {
                    if (LivePluginProperties.REPLAY_SHOW_ENLARGE_GESTURE_GUIDE.LIZ().booleanValue() || LivePluginProperties.REPLAY_SHOW_FAST_FORWARD_GESTURE_GUIDE.LIZ().booleanValue()) {
                        return true;
                    }
                    return false;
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
        };
    }

    @Override // X.InterfaceC1667106Xy
    public final ReplayPlayerBackgroundWidget LIZJ() {
        return new ReplayPlayerBackgroundWidget();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06JC] */
    @Override // X.InterfaceC1667106Xy
    public final C06JC LIZLLL() {
        return new ReplayWidgetDescriptor<C06IF>() { // from class: X.06JC
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return VSRoomLandscapeResetPlayerViewWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IF layerContext2 = (C06IF) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                layerContext2.LJ.getClass();
                return C06IK.LJIIJJI;
            }

            @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
            public final LayerIndex LJJIFFI(LayerContext layerContext, Function1 isState) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                Intrinsics.checkNotNullParameter(isState, "isState");
                return LayerIndex.INDEX_4;
            }

            @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
            public final ElementConstraint LJJI(LayerContext layerContext, Function1 isState) {
                C06IF layerContext2 = (C06IF) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                Intrinsics.checkNotNullParameter(isState, "isState");
                ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
                ElementConstraint.Side side = ElementConstraint.Side.LEFT;
                layerContext2.LJ.getClass();
                elementConstraint.LIZJ(side, C06IK.LJIIIIZZ, ElementConstraint.Side.RIGHT, 0.0f);
                ElementConstraint.Side side2 = ElementConstraint.Side.BOTTOM;
                layerContext2.LJ.getClass();
                elementConstraint.LIZJ(side2, C06IK.LJIIL, side2, 26.0f);
                return elementConstraint;
            }

            @Override // com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor
            public final boolean LJJ(LayerContext layerContext, Function1 isState) {
                C1819006xd c1819006xdLIZ;
                Episode episode;
                IRoomAuthStatus roomAuthStatus;
                C06IF layerContext2 = (C06IF) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                Intrinsics.checkNotNullParameter(isState, "isState");
                if (PadConfigUtils.LIZJ() || !ReplayABSettingKeys.REPLAY_GESTURE_CONFIG.getValue().LIZIZ() || (c1819006xdLIZ = C06JH.LIZ()) == null || (episode = c1819006xdLIZ.a) == null || (roomAuthStatus = episode.getRoomAuthStatus()) == null || roomAuthStatus.getVideoAmplificationType() != 1 || (LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && ((Boolean) isState.invoke(16)).booleanValue())) {
                    return false;
                }
                return ((Boolean) isState.invoke(8)).booleanValue();
            }
        };
    }

    @Override // X.InterfaceC1667106Xy
    public final C078V LJII() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (ReplayRoomFragmentScopeUtil.LIZ(C06Y8.class).LJII()) {
            C078V c078vLJFF = C1673506aA.LJFF();
            Intrinsics.checkNotNull(c078vLJFF);
            return c078vLJFF;
        }
        C06RT c06rtLIZLLL = C1673506aA.LIZLLL();
        Intrinsics.checkNotNull(c06rtLIZLLL);
        return c06rtLIZLLL;
    }

    @Override // X.InterfaceC1667106Xy
    public final LayerDescriptor<? extends LayerContext> LJFF(String singleKey) {
        Intrinsics.checkNotNullParameter(singleKey, "singleKey");
        C1626906Im c1626906Im = this.b;
        c1626906Im.getClass();
        return c1626906Im.LIZ.get(singleKey);
    }

    @Override // X.InterfaceC1667106Xy
    public final ReplaySpeedUpPlayBehavior LJIIIIZZ(ToolbarButton toolbarButton) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        if (C06Y7.LIZ[toolbarButton.ordinal()] == 1) {
            return new ReplaySpeedUpPlayBehavior();
        }
        return null;
    }

    public C06Y5(VSApplicationScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        this.b = new C1626906Im();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
    }

    @Override // X.InterfaceC1667106Xy
    public final InterfaceC1679906bC LIZ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return null;
        }
        InterfaceC1679906bC interfaceC1679906bC = (InterfaceC1679906bC) ((LinkedHashMap) this.e).get(Integer.valueOf(dataCenter.hashCode()));
        if (interfaceC1679906bC == null) {
            ReplayPlayManageService replayPlayManageService = new ReplayPlayManageService(dataCenter);
            this.e.put(Integer.valueOf(dataCenter.hashCode()), replayPlayManageService);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create IReplayPlayManageService for dataCenter:");
            sb.append(dataCenter.hashCode());
            sb.append(",now size:");
            sb.append(this.e.size());
            ALogger.w("ReplayPlayerServiceImpl", StringBuilderCache.release(sb));
            return replayPlayManageService;
        }
        return interfaceC1679906bC;
    }

    @Override // X.InterfaceC1667106Xy
    public final InterfaceC1734406jz provideVSPlayerTipService(DataCenter dataCenter) {
        if (dataCenter == null) {
            return null;
        }
        InterfaceC1734406jz interfaceC1734406jz = (InterfaceC1734406jz) ((LinkedHashMap) this.c).get(Integer.valueOf(dataCenter.hashCode()));
        if (interfaceC1734406jz == null) {
            ReplayPlayerTipServiceImpl replayPlayerTipServiceImpl = new ReplayPlayerTipServiceImpl();
            this.c.put(Integer.valueOf(dataCenter.hashCode()), replayPlayerTipServiceImpl);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create IReplayPlayerTipService for dataCenter:");
            sb.append(dataCenter.hashCode());
            sb.append(",now size:");
            sb.append(this.c.size());
            ALogger.w("ReplayPlayerServiceImpl", StringBuilderCache.release(sb));
            return replayPlayerTipServiceImpl;
        }
        return interfaceC1734406jz;
    }

    @Override // X.InterfaceC1667106Xy
    public final C06YM provideVSPlayerViewControlService(DataCenter dataCenter) {
        if (dataCenter == null) {
            return null;
        }
        C06YM c06ym = (C06YM) ((LinkedHashMap) this.d).get(Integer.valueOf(dataCenter.hashCode()));
        if (c06ym == null) {
            C06YM c06ym2 = new C06YM() { // from class: X.06YD
                public final C06YB LIZ = new C06YB();
                public ReplayPlayerVisibilityControllerWidget LIZIZ;
                public WidgetManager LIZJ;

                @Override // X.C06YM
                public final WidgetManager getWidgetManager() {
                    return this.LIZJ;
                }

                @Override // X.C06YM
                public final C06YB provideContext() {
                    return this.LIZ;
                }

                @Override // X.C06YM
                public final void clearControlWidget() {
                    this.LIZIZ = null;
                    ALogger.w(LJIIIIZZ(), "clear activeWidget!");
                }

                @Override // X.C06YM
                public final void markVisibilityStatusChangeByUser() {
                    this.LIZ.dl1().setValue(Boolean.TRUE);
                }

                @Override // X.C06YM
                public final void releaseService() {
                    this.LIZIZ = null;
                    this.LIZJ = null;
                    ALogger.w(LJIIIIZZ(), "release service");
                }

                @Override // X.C06YM
                public final void resetHideTask() {
                    this.LIZ.el1().LIZ(Unit.INSTANCE);
                }

                public final String LJIIIIZZ() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VSPlayerViewControlService#");
                    sb.append(hashCode());
                    return StringBuilderCache.release(sb);
                }

                @Override // X.C06YM
                public final void changeVisibilityStatus() {
                    this.LIZ.cl1().setValue(Boolean.valueOf(!this.LIZ.cl1().getValue().booleanValue()));
                }

                @Override // X.C06YM
                public final boolean getLockStatus() {
                    return this.LIZ.fl1().getValue().booleanValue();
                }

                @Override // X.C06YM
                public final boolean getVisibilityStatus() {
                    return this.LIZ.cl1().getValue().booleanValue();
                }

                @Override // X.C06YM
                public final void LJII(C1705606fL manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    this.LIZIZ = null;
                    this.LIZJ = manager;
                }

                @Override // X.C06YM
                public final void setVisibilityStatus(boolean z) {
                    this.LIZ.cl1().setValue(Boolean.valueOf(z));
                }

                @Override // X.C06YM
                public final NextLiveData<Integer> LJI(PlayerViewControl.KEY key) {
                    C06YQ c06yq;
                    Intrinsics.checkNotNullParameter(key, "key");
                    ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget = this.LIZIZ;
                    if (replayPlayerVisibilityControllerWidget == null || (c06yq = (C06YQ) ((LinkedHashMap) replayPlayerVisibilityControllerWidget.k).get(key)) == null) {
                        return null;
                    }
                    return c06yq.LJIILJJIL;
                }

                @Override // X.C06YM
                public final void LJ(PlayerViewControl.KEY key) {
                    int iHashCode;
                    Intrinsics.checkNotNullParameter(key, "key");
                    ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget = this.LIZIZ;
                    if (replayPlayerVisibilityControllerWidget != null) {
                        replayPlayerVisibilityControllerWidget.Ih(key);
                        String strLJIIIIZZ = LJIIIIZZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("activeWidget[");
                        ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget2 = this.LIZIZ;
                        if (replayPlayerVisibilityControllerWidget2 != null) {
                            iHashCode = replayPlayerVisibilityControllerWidget2.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        sb.append(iHashCode);
                        sb.append("] not null,do remove, key:");
                        sb.append(key.getDescribe());
                        ALogger.d(strLJIIIIZZ, StringBuilderCache.release(sb));
                    }
                }

                @Override // X.C06YM
                public final void LJFF(Widget widget) {
                    int iHashCode;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    this.LIZIZ = (ReplayPlayerVisibilityControllerWidget) widget;
                    String strLJIIIIZZ = LJIIIIZZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("register activeWidget![");
                    ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget = this.LIZIZ;
                    if (replayPlayerVisibilityControllerWidget != null) {
                        iHashCode = replayPlayerVisibilityControllerWidget.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    sb.append(iHashCode);
                    sb.append(']');
                    ALogger.w(strLJIIIIZZ, StringBuilderCache.release(sb));
                }

                @Override // X.C06YM
                public final void LIZIZ(C06YQ item) {
                    int iHashCode;
                    Intrinsics.checkNotNullParameter(item, "item");
                    ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget = this.LIZIZ;
                    if (replayPlayerVisibilityControllerWidget != null) {
                        replayPlayerVisibilityControllerWidget.Jg(item);
                        String strLJIIIIZZ = LJIIIIZZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("activeWidget[");
                        ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget2 = this.LIZIZ;
                        if (replayPlayerVisibilityControllerWidget2 != null) {
                            iHashCode = replayPlayerVisibilityControllerWidget2.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        sb.append(iHashCode);
                        sb.append("] not null,do direct add, key:");
                        sb.append(item.LIZ.getDescribe());
                        ALogger.d(strLJIIIIZZ, StringBuilderCache.release(sb));
                        return;
                    }
                    ((ArrayList) this.LIZ.f).add(item);
                    String strLJIIIIZZ2 = LJIIIIZZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("activeWidget null,add to tmp list,key:");
                    sb2.append(item.LIZ.getDescribe());
                    ALogger.w(strLJIIIIZZ2, StringBuilderCache.release(sb2));
                }

                @Override // X.C06YM
                public final void LIZ(PlayerViewControl.KEY key, boolean z) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget = this.LIZIZ;
                    if (replayPlayerVisibilityControllerWidget != null) {
                        replayPlayerVisibilityControllerWidget.Kh(key, z, 300L);
                    }
                }

                @Override // X.C06YM
                public final void LIZJ(PlayerViewControl.KEY key, boolean z) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget = this.LIZIZ;
                    if (replayPlayerVisibilityControllerWidget != null) {
                        replayPlayerVisibilityControllerWidget.Kh(key, z, 0L);
                    }
                }

                @Override // X.C06YM
                public final void LIZLLL(float f, View view, InterfaceC1668106Yi interfaceC1668106Yi, PlayerViewControl.KEY key, PlayerViewControl.Style style, PlayerViewControl.Type type, boolean z, boolean z2, boolean z3) {
                    C06YQ c06yq;
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(style, "style");
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (interfaceC1668106Yi != null && (interfaceC1668106Yi instanceof Widget)) {
                        c06yq = new C06YQ(f, view, interfaceC1668106Yi, key, style, type, z, z2, z3);
                    } else {
                        c06yq = new C06YQ(f, view, null, key, style, type, z, z2, z3);
                    }
                    LIZIZ(c06yq);
                }
            };
            this.d.put(Integer.valueOf(dataCenter.hashCode()), c06ym2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create IReplayPlayerViewControlService for dataCenter:");
            sb.append(dataCenter.hashCode());
            sb.append(",now size:");
            sb.append(this.d.size());
            ALogger.w("ReplayPlayerServiceImpl", StringBuilderCache.release(sb));
            return c06ym2;
        }
        return c06ym;
    }

    @Override // X.InterfaceC1667106Xy
    public final void releaseService(DataCenter dataCenter) {
        if (dataCenter == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start do PlayerControlBrickService release for dataCenter:");
        sb.append(dataCenter.hashCode());
        ALogger.w("ReplayPlayerServiceImpl", StringBuilderCache.release(sb));
        C06YM c06ym = (C06YM) ((LinkedHashMap) this.d).get(Integer.valueOf(dataCenter.hashCode()));
        if (c06ym != null) {
            c06ym.releaseService();
        }
        int iHashCode = dataCenter.hashCode();
        this.c.remove(Integer.valueOf(iHashCode));
        InterfaceC1679906bC interfaceC1679906bCRemove = this.e.remove(Integer.valueOf(iHashCode));
        if (interfaceC1679906bCRemove != null) {
            interfaceC1679906bCRemove.release();
        }
        this.d.remove(Integer.valueOf(iHashCode));
    }
}
