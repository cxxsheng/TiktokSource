package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.Command;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGamePromoteView;
import com.bytedance.android.livesdk.floatwindow.DummyViewStateListener;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nmr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452300nmr extends C1452490nnA implements InterfaceC1452640nnP {
    public final C1452540nnF a;
    public LiveGamePromoteView b;
    public LiveFloatWindow c;

    @Override // X.InterfaceC1452640nnP
    public final boolean LJI() {
        return true;
    }

    @Override // X.InterfaceC1452640nnP
    public final LiveFloatWindow LJIIJ() {
        return this.c;
    }

    @Override // X.InterfaceC1452640nnP
    public final void dismiss() {
        LiveFloatWindow liveFloatWindow = this.c;
        if (liveFloatWindow != null) {
            liveFloatWindow.dismiss();
        }
    }

    @Override // X.InterfaceC1452640nnP
    public final void hide() {
        LiveFloatWindow liveFloatWindow = this.c;
        if (liveFloatWindow != null) {
            liveFloatWindow.hide();
        }
    }

    @Override // X.InterfaceC1452640nnP
    public final void onRegister() {
        C1452540nnF c1452540nnF = this.a;
        if (c1452540nnF != null) {
            c1452540nnF.LIZ(this);
        }
    }

    @Override // X.InterfaceC1452640nnP
    public final int getWidth() {
        LiveGamePromoteView liveGamePromoteView = this.b;
        if (liveGamePromoteView != null) {
            return liveGamePromoteView.getWidth();
        }
        return 0;
    }

    @Override // X.InterfaceC1452640nnP
    public final boolean isShowing() {
        LiveFloatWindow liveFloatWindow = this.c;
        if (liveFloatWindow != null) {
            return liveFloatWindow.isShowing();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009e A[PHI: r5
      0x009e: PHI (r5v1 com.bytedance.android.livesdkapi.depend.model.gamecp.AnchorFloatBallGamePromoteNoticeData) = 
      (r5v0 com.bytedance.android.livesdkapi.depend.model.gamecp.AnchorFloatBallGamePromoteNoticeData)
      (r5v3 com.bytedance.android.livesdkapi.depend.model.gamecp.AnchorFloatBallGamePromoteNoticeData)
     binds: [B:6:0x003a, B:11:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1452640nnP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void show() {
        /*
            r9 = this;
            java.lang.String r1 = "open"
            java.lang.String r0 = "promote_page"
            X.C1456350ntO.LJIIIZ(r1, r0)
            com.bytedance.android.livesdk.floatwindow.LiveFloatWindow r0 = r9.c
            if (r0 == 0) goto Le
            r0.show()
        Le:
            r2 = 1
            java.lang.String r1 = "current_page"
            java.lang.String r0 = "gamelive_recording"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            org.json.JSONObject r0 = X.C934340aJR.LIZJ(r0)
            java.lang.String r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.String r4 = "gamelive_recording_operator"
            r5 = 0
            r7 = 56
            r6 = r5
            X.C934340aJR.LIZLLL(r2, r3, r4, r5, r6, r7)
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1 = 0
            r0 = 3
            com.bytedance.android.livesdk.chatroom.RoomContext r1 = X.C04YG.LIZLLL(r3, r5, r1, r0)
            if (r1 == 0) goto L9e
            X.04Zy r0 = r1.Vn1()
            if (r0 == 0) goto L48
            java.lang.Object r5 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.gamecp.AnchorFloatBallGamePromoteNoticeData r5 = (com.bytedance.android.livesdkapi.depend.model.gamecp.AnchorFloatBallGamePromoteNoticeData) r5
        L48:
            X.04Zt r0 = r1.Zk1()
            if (r0 == 0) goto L9e
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r2 = r0.booleanValue()
        L58:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "old "
            r1.append(r0)
            r1.append(r5)
            r0 = 32
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "Promote"
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog.LIZIZ(r1, r0)
            if (r5 == 0) goto L91
            if (r2 != 0) goto L91
            com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGamePromoteView r3 = r9.b
            if (r3 == 0) goto L90
            java.lang.String r6 = r5.getGameId()
            java.lang.String r7 = r5.getGameIcon()
            java.lang.String r8 = r5.getGameName()
            long r4 = r5.getBizMode()
            r3.LIZIZ(r4, r6, r7, r8)
        L90:
            return
        L91:
            java.lang.String r0 = "old requestPromoteList"
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog.LIZIZ(r1, r0)
            com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGamePromoteView r0 = r9.b
            if (r0 == 0) goto L90
            r0.LJII()
            return
        L9e:
            r2 = 0
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1452300nmr.show():void");
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LIZIZ(Command cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        int i = C1452370nmy.LIZ[cmd.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3 && !isShowing()) {
                show();
                C1452540nnF c1452540nnF = this.a;
                if (c1452540nnF != null) {
                    LiveFloatWindow liveFloatWindow = this.c;
                    int iLJI = c1452540nnF.LJI();
                    this.a.getClass();
                    c1452540nnF.LIZJ(liveFloatWindow, iLJI);
                    return;
                }
                return;
            }
            return;
        }
        hide();
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LJIILIIL(C1452550nnG currentState, C1452550nnG newState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        super.LJIILIIL(currentState, newState);
        if (Intrinsics.areEqual(currentState.LIZ, "snappedState")) {
            hide();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LJIILJJIL(C1452550nnG oldState, C1452550nnG currentState) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        super.LJIILJJIL(oldState, currentState);
        String str = currentState.LIZ;
        switch (str.hashCode()) {
            case -1611014101:
                if (str.equals("floatingState") && TextUtils.equals(oldState.LIZ, "hiddenState")) {
                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GAME_PROMOTE_SHOWN_BEFORE_FLOAT_HIDDEN;
                    if (pluginProperty.LIZ().booleanValue()) {
                        C289910BHu.LJ(pluginProperty, Boolean.FALSE);
                        show();
                        break;
                    }
                }
                break;
            case -1325719369:
                if (str.equals("destroyState")) {
                    dismiss();
                    break;
                }
                break;
            case -854904569:
                if (str.equals("hiddenState")) {
                    PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_GAME_PROMOTE_SHOWN_BEFORE_FLOAT_HIDDEN;
                    Boolean boolValueOf = Boolean.valueOf(isShowing());
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, boolValueOf);
                    hide();
                    break;
                }
                break;
            case -576980340:
                if (str.equals("snappedState")) {
                    hide();
                    break;
                }
                break;
        }
    }

    public C1452300nmr(Context context, Room room, final C1452540nnF c1452540nnF) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c1452540nnF;
        LiveGamePromoteView liveGamePromoteView = new LiveGamePromoteView(context, room, false);
        this.b = liveGamePromoteView;
        liveGamePromoteView.setOnGamePromoteClickListener(new InterfaceC289780BHh() { // from class: X.0nnB
            @Override // X.InterfaceC289780BHh
            public final void LIZ(int i) {
                InterfaceC1452680nnT interfaceC1452680nnT;
                LinkedHashMap<String, InterfaceC1452640nnP> linkedHashMap;
                C1452540nnF c1452540nnF2 = c1452540nnF;
                InterfaceC1452640nnP interfaceC1452640nnP = null;
                if (c1452540nnF2 != null && (linkedHashMap = c1452540nnF2.LJI) != null) {
                    interfaceC1452640nnP = linkedHashMap.get("control_view");
                }
                if ((interfaceC1452640nnP instanceof InterfaceC1452680nnT) && (interfaceC1452680nnT = (InterfaceC1452680nnT) interfaceC1452640nnP) != null) {
                    interfaceC1452680nnT.LJII(true);
                }
            }
        });
        LiveGamePromoteView liveGamePromoteView2 = this.b;
        if (liveGamePromoteView2 != null) {
            liveGamePromoteView2.setOnRvDrawCompleteListener(new InterfaceC1452750nna() { // from class: X.0nnD
                @Override // X.InterfaceC1452750nna
                public final void onComplete() {
                    C1452540nnF c1452540nnF2 = c1452540nnF;
                    if (c1452540nnF2 != null) {
                        c1452540nnF2.LJFF(this.c);
                    }
                }
            });
        }
        LiveFloatWindowManager.Builder builderWith = LiveFloatWindowManager.with(C1621630sBy.LJI());
        builderWith.setView(this.b);
        builderWith.setTag("game_promote_view");
        builderWith.setMoveType(2);
        builderWith.setMargin(0, 0);
        builderWith.setMoveStyle(300L, new AccelerateDecelerateInterpolator());
        builderWith.setDesktopShow(true);
        builderWith.setFlag(C1458730nxE.LIZIZ());
        builderWith.setTitle(C1458730nxE.LIZJ());
        builderWith.setViewStateListener(new DummyViewStateListener() { // from class: X.0nmk
            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onShow() {
                super.onShow();
                C1456350ntO.LJIIL("game_promote_view");
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onMoveEnd() {
                C1452540nnF c1452540nnF2 = c1452540nnF;
                if (c1452540nnF2 != null) {
                    c1452540nnF2.LJIIJ(Command.CMD_DRAG_MOVE_END);
                }
                C1451130nky.LIZJ(true);
                C1451120nkx.LIZJ(true);
                FloatWindowTrace.LJII(0, "game_float_window_drag_float_window", "");
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onPosUpdate(int i, int i2) {
                C1452660nnR c1452660nnR = new C1452660nnR(false, i, i2);
                Command command = Command.CMD_DRAG_ONGOING;
                command.setParam(c1452660nnR);
                C1452540nnF c1452540nnF2 = c1452540nnF;
                if (c1452540nnF2 != null) {
                    c1452540nnF2.LJIIJ(command);
                }
            }
        });
        builderWith.build();
        this.c = (LiveFloatWindow) LiveFloatWindowManager.get("game_promote_view");
    }
}
