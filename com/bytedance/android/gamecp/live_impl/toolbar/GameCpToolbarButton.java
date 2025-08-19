package com.bytedance.android.gamecp.live_impl.toolbar;

import X.AbstractC19830312ba;
import X.C1627510sLS;
import X.C183P;
import X.C19647211n9;
import X.C19650311ne;
import X.C19699211vX;
import X.InterfaceC1162304Zu;
import X.InterfaceC19702011vz;
import X.ViewOnClickListenerC1230604kv;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.live_impl.GamePromoteRoomController;
import com.bytedance.android.gamecp.live_impl.animation.AudienceToolbarAnimHelper;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameCpToolbarButton extends AbstractC19830312ba {
    public final View a;
    public final String b;
    public final ILiveRoomControllerProvider.ProviderSource c;
    public final String d;
    public boolean e;

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IBaseExternalButton
    public final String getTargetButtonName() {
        return "GAME_PROMOTE";
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final View getView() {
        View view = this.a;
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Override // X.AbstractC19830312ba, com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public final void onHide() {
        KeyEvent.Callback callback = this.a;
        if (callback instanceof InterfaceC19702011vz) {
            ((InterfaceC19702011vz) callback).onHide();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onUnload() {
        KeyEvent.Callback callback = this.a;
        if (callback instanceof InterfaceC19702011vz) {
            ((InterfaceC19702011vz) callback).onUnload();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onLoad() {
        View view = this.a;
        if (view instanceof InterfaceC19702011vz) {
            Long value = new SettingKey<Long>() { // from class: X.0Fq1
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            long jLongValue = value.longValue();
            ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(view, 364);
            Intrinsics.checkNotNullParameter(view, "<this>");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ViewOnClickListenerC1230604kv(jLongValue, aLambdaS923S0100000_39));
            ((InterfaceC19702011vz) view).onLoad();
        }
    }

    @Override // X.AbstractC19830312ba, com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public final void onShow(ToolbarMatchInterface toolbarMatchInterface) {
        IExternalButton.DefaultImpls.onShow(this, toolbarMatchInterface);
        KeyEvent.Callback callback = this.a;
        if (callback instanceof InterfaceC19702011vz) {
            ((InterfaceC19702011vz) callback).onShow(toolbarMatchInterface);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public final boolean onTriggerAnimation(long j) {
        AudienceToolbarAnimHelper toolbarAnimHelper;
        if (this.e) {
            return false;
        }
        C19647211n9 c19647211n9 = C19699211vX.P0;
        String str = this.d;
        String str2 = this.b;
        c19647211n9.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19647211n9.LIZ(str, str2));
        if (!(c1627510sLSLJFF instanceof C19699211vX)) {
            c1627510sLSLJFF = null;
        }
        C19699211vX c19699211vX = (C19699211vX) c1627510sLSLJFF;
        if (c19699211vX == null || c19699211vX.isCleared() || ((Boolean) ((InterfaceC1162304Zu) c19699211vX.o.LIZ(c19699211vX, C19699211vX.V0[11])).getValue()).booleanValue()) {
            return false;
        }
        GamePromoteRoomController gamePromoteRoomControllerLIZ = C19650311ne.LIZ(this.d, this.b, this.c);
        if (gamePromoteRoomControllerLIZ != null) {
            View view = gamePromoteRoomControllerLIZ.l;
            if ((view instanceof AudienceToolbarView) && (toolbarAnimHelper = ((AudienceToolbarView) view).getToolbarAnimHelper()) != null) {
                toolbarAnimHelper.LIZJ();
            }
        }
        this.e = true;
        return true;
    }

    public GameCpToolbarButton(Context context, View view, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source, String roomId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.a = view;
        this.b = uniqueKey;
        this.c = source;
        this.d = roomId;
    }
}
