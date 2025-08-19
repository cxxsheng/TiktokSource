package com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2;

import X.C1HOW;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.chatroom.model.GameTemplate01StickerInfo;
import com.bytedance.android.livesdk.chatroom.model.StickerDataT01;
import com.bytedance.android.livesdk.chatroom.model.T01GameTemplate;
import com.bytedance.android.livesdk.chatroom.model.T01RoleInfo;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameStickerView;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameViewController;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.gamestickerv2.config.ComponentMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class GameStickerTemplate01ComponentV2 implements C1HOW {
    public final Context LIZ;
    public ComponentState LIZIZ;
    public GameStickerInfo LIZJ;
    public T01GameViewController LIZLLL;
    public T01GameStickerView LJ;
    public int LJFF;
    public Function0<Unit> LJI;
    public Function0<Unit> LJII;

    @Override // X.C1HOW
    public final int LIZJ() {
        return this.LJFF;
    }

    @Override // X.C1HOW
    public final GameStickerInfo LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.C1HOW
    public final ComponentMode mode() {
        return ComponentMode.TEMPLATE_01;
    }

    @Override // X.C1HOW
    public final ComponentState state() {
        return this.LIZIZ;
    }

    @Override // X.C1HOW
    public final void unload() {
        this.LIZIZ = ComponentState.NONE;
        this.LJ = null;
        this.LIZJ = null;
        T01GameViewController t01GameViewController = this.LIZLLL;
        if (t01GameViewController != null) {
            t01GameViewController.destroy();
        }
        this.LJFF = -1;
        this.LJI = null;
        this.LJII = null;
    }

    @Override // X.C1HOW
    public final void LIZ(int i) {
        T01GameViewController t01GameViewController = this.LIZLLL;
        if (t01GameViewController != null) {
            t01GameViewController.onOrientationChanged(i);
        }
    }

    public static GameTemplate01StickerInfo LJI(GameStickerInfo gameStickerInfo) {
        try {
            StickerDataT01 stickerDataT01 = (StickerDataT01) GsonHelper.get().fromJson(gameStickerInfo.LJ, StickerDataT01.class);
            if (stickerDataT01 != null) {
                GameTemplate01StickerInfo sticker = stickerDataT01.getSticker();
                if (sticker != null) {
                    return sticker;
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerTemplate01ComponentV2", "pagastii", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.C1HOW
    public final void LIZIZ(Function0<Unit> onVisible, Function0<Unit> onGone) {
        Intrinsics.checkNotNullParameter(onVisible, "onVisible");
        Intrinsics.checkNotNullParameter(onGone, "onGone");
        this.LJI = onVisible;
        this.LJII = onGone;
    }

    public GameStickerTemplate01ComponentV2(Context context, String roomId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = context;
        this.LIZIZ = ComponentState.NONE;
        this.LJFF = -1;
    }

    @Override // X.C1HOW
    public final void LJ(GameStickerInfo info, Function2<? super Integer, ? super String, Unit> onSuccess, Function2<? super Integer, ? super String, Unit> onFailure) {
        T01RoleInfo roleInfo;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        GameTemplate01StickerInfo gameTemplate01StickerInfoLJI = LJI(info);
        if (gameTemplate01StickerInfoLJI == null) {
            return;
        }
        this.LIZJ = info;
        T01GameTemplate template = gameTemplate01StickerInfoLJI.getTemplate();
        if (template != null && (roleInfo = template.getRoleInfo()) != null && roleInfo.isLogin()) {
            this.LIZIZ = ComponentState.SUCCESS;
            this.LJFF = 0;
            onSuccess.invoke(0, "");
            T01GameViewController t01GameViewController = this.LIZLLL;
            if (t01GameViewController != null) {
                t01GameViewController.handleStickerInfo(gameTemplate01StickerInfoLJI);
                return;
            }
            return;
        }
        this.LIZIZ = ComponentState.SUCCESS;
        this.LJFF = 10001;
        onSuccess.invoke(10001, "role info is not login");
    }

    @Override // X.C1HOW
    public final void LJFF(GameStickerInfo info, Function3<? super View, ? super Integer, ? super String, Unit> onSuccess, Function2<? super Integer, ? super String, Unit> onFailure) {
        T01RoleInfo roleInfo;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        GameTemplate01StickerInfo gameTemplate01StickerInfoLJI = LJI(info);
        if (gameTemplate01StickerInfoLJI == null) {
            this.LIZIZ = ComponentState.FAIL;
            this.LJFF = -4000;
            onFailure.invoke(-4000, "parseGameStickerInfo is null");
            return;
        }
        this.LIZJ = info;
        T01GameStickerView t01GameStickerView = new T01GameStickerView(this.LIZ);
        this.LJ = t01GameStickerView;
        this.LIZLLL = new T01GameViewController(t01GameStickerView);
        T01GameStickerView t01GameStickerView2 = this.LJ;
        if (t01GameStickerView2 != null) {
            t01GameStickerView2.setVisibilityChangeListener(new ALambdaS934S0100000_50(this, 42));
        }
        T01GameTemplate template = gameTemplate01StickerInfoLJI.getTemplate();
        if (template != null && (roleInfo = template.getRoleInfo()) != null && roleInfo.isLogin()) {
            this.LIZIZ = ComponentState.SUCCESS;
            this.LJFF = 0;
            onSuccess.invoke(t01GameStickerView, 0, "");
            T01GameViewController t01GameViewController = this.LIZLLL;
            if (t01GameViewController != null) {
                t01GameViewController.handleStickerInfo(gameTemplate01StickerInfoLJI);
                return;
            }
            return;
        }
        this.LJFF = 10001;
        this.LIZIZ = ComponentState.SUCCESS;
        onSuccess.invoke(t01GameStickerView, 10001, "role info is not login");
    }
}
