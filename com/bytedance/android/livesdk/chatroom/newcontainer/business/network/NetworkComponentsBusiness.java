package com.bytedance.android.livesdk.chatroom.newcontainer.business.network;

import X.C04Q7;
import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import X.C1486070ofK;
import X.C1713006gX;
import X.C274540Aif;
import X.C274560Aih;
import X.InterfaceC272730Afk;
import X.InterfaceC273290Age;
import Y.AObjectS137S0000000_46;
import android.content.Context;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.network.NetworkComponentsBusiness;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class NetworkComponentsBusiness extends C04Q7<LiveContext> {
    public static boolean e = true;
    public static boolean f = true;
    public static boolean g;
    public static final TokenCert h;
    public static final TokenCert i;
    public C1161304Zk b;
    public final LiveNetworkBroadcastReceiver c = new LiveNetworkBroadcastReceiver();
    public final C274540Aif d = new LiveNetworkBroadcastReceiver.OnNetworkChangeListener() { // from class: X.0Aif
        @Override // com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver.OnNetworkChangeListener
        public final void onNetworkTypeChange(NetworkUtils.NetworkType networkType) {
            Context context;
            InterfaceC275220Ajl currentFragment;
            InterfaceC275220Ajl realAction;
            ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
            ILivePlayerClient iLivePlayerClientPlayer;
            C1161304Zk c1161304Zk = this.LIZ.b;
            Context context2 = null;
            if (c1161304Zk != null && (currentFragment = ((InterfaceC272500AfN) c1161304Zk.LIZ(InterfaceC272500AfN.class)).getCurrentFragment()) != null && (realAction = currentFragment.getRealAction()) != null && (iLivePlatformPlayerRoomPlayerContext = realAction.roomPlayerContext()) != null && (iLivePlayerClientPlayer = iLivePlatformPlayerRoomPlayerContext.player()) != null && C274570Aii.LIZ.getValue().booleanValue() && networkType != NetworkUtils.NetworkType.WIFI && networkType != NetworkUtils.NetworkType.NONE && (iLivePlayerClientPlayer.getCurrentState() instanceof State.Background) && iLivePlayerClientPlayer.getLiveMode() != LiveMode.AUDIO) {
                iLivePlayerClientPlayer.stop();
                C2359291HGy.LIZLLL().sendLog("livesdk_background_networkchange_cut");
            }
            if (networkType == NetworkUtils.NetworkType.NONE) {
                C18501076i.LIZ(1);
            }
            C1161304Zk c1161304Zk2 = this.LIZ.b;
            if (c1161304Zk2 != null) {
                context = c1161304Zk2.LJIILIIL;
            } else {
                context = null;
            }
            if (NetworkUtils.LIZJ(context, NetworkComponentsBusiness.i)) {
                this.LIZ.LJIIIZ();
                return;
            }
            C1161304Zk c1161304Zk3 = this.LIZ.b;
            if (c1161304Zk3 != null) {
                context2 = c1161304Zk3.LJIILIIL;
            }
            if (!NetworkUtils.LJFF(context2)) {
                return;
            }
            NetworkComponentsBusiness.e = true;
            NetworkComponentsBusiness.f = true;
            InterfaceC273290Age interfaceC273290Age = (InterfaceC273290Age) C1713006gX.LIZLLL().LIZIZ().LIZ(InterfaceC273290Age.class);
            C1161304Zk c1161304Zk4 = this.LIZ.b;
            if (c1161304Zk4 == null || !((InterfaceC272730Afk) c1161304Zk4.LIZ(InterfaceC272730Afk.class)).ft() || interfaceC273290Age == null || !interfaceC273290Age.isDialogShowing() || C274560Aih.LIZ.getValue().booleanValue()) {
                return;
            }
            interfaceC273290Age.dismissDialog();
        }
    };

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    static {
        TokenCert.Companion companion = TokenCert.Companion;
        h = companion.with("bpea-live_liveroomfragment_get_network_type");
        i = companion.with("bpea-live_enter_room_mobile_net_type");
    }

    public final void LJIIIZ() {
        C1161304Zk c1161304Zk = this.b;
        if (c1161304Zk != null && !((InterfaceC272730Afk) c1161304Zk.LIZ(InterfaceC272730Afk.class)).ft()) {
            return;
        }
        Context context = null;
        if (((C1486070ofK) TTLiveSDKContext.getHostService()).LIZLLL().LLIIJI().LIZIZ()) {
            if (!g) {
                C1161304Zk c1161304Zk2 = this.b;
                if (c1161304Zk2 != null) {
                    context = c1161304Zk2.LJIILIIL;
                }
                ToastUtil.systemToast(context, R.string.__res_0x7f119793);
                g = true;
                return;
            }
            return;
        }
        InterfaceC273290Age interfaceC273290Age = (InterfaceC273290Age) C1713006gX.LIZLLL().LIZIZ().LIZ(InterfaceC273290Age.class);
        if (interfaceC273290Age != null) {
            if (C274560Aih.LIZ.getValue().booleanValue()) {
                if (e) {
                    C1161304Zk c1161304Zk3 = this.b;
                    if (c1161304Zk3 != null) {
                        context = c1161304Zk3.LJIILIIL;
                    }
                    interfaceC273290Age.LIZIZ(context);
                    e = false;
                    return;
                }
                return;
            }
            if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS137S0000000_46(6))).booleanValue()) {
                if (!f) {
                    return;
                }
                C1161304Zk c1161304Zk4 = this.b;
                if (c1161304Zk4 != null) {
                    context = c1161304Zk4.LJIILIIL;
                }
                interfaceC273290Age.LIZ(context);
                f = false;
                return;
            }
            if (interfaceC273290Age.LIZJ()) {
                C1161304Zk c1161304Zk5 = this.b;
                if (c1161304Zk5 != null) {
                    context = c1161304Zk5.LJIILIIL;
                }
                interfaceC273290Age.LIZ(context);
                return;
            }
            C1161304Zk c1161304Zk6 = this.b;
            if (c1161304Zk6 != null) {
                context = c1161304Zk6.LJIILIIL;
            }
            interfaceC273290Age.LIZIZ(context);
        }
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        Context context2 = context.LJIILIIL;
        if (context2 != null) {
            this.c.bind(context2, h);
            this.c.addChangeListener(this.d, h);
        }
        if (((C1486070ofK) TTLiveSDKContext.getHostService()).LIZLLL() != null && ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZLLL().LLIIJI() != null && ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZLLL().LLIIJI().LIZLLL()) {
            e = true;
            f = true;
            return null;
        }
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (containerLifecycle != null) {
            C04QA.LJII(containerLifecycle, new ALambdaS531S0200000_6(context, this, 45));
            C04QA.LJIIIIZZ(containerLifecycle, AFLambdaS302S0000000_6.get$arr$(227));
            C04QA.LJIIIZ(containerLifecycle, AFLambdaS302S0000000_6.get$arr$(228));
            C04QA.LIZLLL(containerLifecycle, new ALambdaS837S0100000_6(this, 193));
            return null;
        }
        return null;
    }
}
