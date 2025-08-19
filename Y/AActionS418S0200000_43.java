package Y;

import X.AbstractC1443570nYm;
import X.C1443580nYn;
import X.C1579790r6U;
import X.C1637690sbs;
import X.C17A1;
import X.C17NE;
import X.C17ON;
import X.C17Y1;
import X.C1996007l5;
import X.C20868716eg;
import X.C20878916gK;
import X.C210139175a;
import X.C21114217dB;
import X.C21118917dw;
import X.C21129117fa;
import X.C21158117kG;
import X.C21235617wl;
import X.C21242517xs;
import X.InterfaceC1641950sik;
import X.InterfaceC20896516jA;
import X.InterfaceC20996416zH;
import X.InterfaceC21158017kF;
import X.RunnableC21119017dx;
import Y.AActionS418S0200000_43;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.internal.MVIBindingImpl;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.widget.GameHonorEffectWidget;
import com.bytedance.android.live.core.arch.mvvm.StateBuffer;
import com.bytedance.android.live.profit.format.voicechat.viewmodel.VoiceChatViewModel;
import com.bytedance.android.live.profit.scoreboard.ScoreboardInvitationHandler;
import com.bytedance.android.live.profit.vote.ui.VoteIconModel;
import com.bytedance.android.live.revlink.impl.behavior.IvPkId;
import com.bytedance.android.live.revlink.impl.behavior.PkPanelType;
import com.bytedance.android.live.revlink.impl.behavior.ToolbarPkIdleHolder;
import com.bytedance.android.livesdk.wgamex.gameinvite.AudienceInviteDialogFragment;
import com.bytedance.android.livesdk.wgamex.gameinvite.WGameInviteControlWidget;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.SingleEmitter;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AActionS418S0200000_43 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
        }
    }

    public static final void run$0(AActionS418S0200000_43 aActionS418S0200000_43) {
        ((BaseMVIDataStore) aActionS418S0200000_43.l0).b.remove((Function2) aActionS418S0200000_43.l1);
    }

    public static final void run$1(AActionS418S0200000_43 aActionS418S0200000_43) {
        ((BaseMVIDataStore) aActionS418S0200000_43.l0).c.remove((C21114217dB) aActionS418S0200000_43.l1);
    }

    public static final void run$12(AActionS418S0200000_43 aActionS418S0200000_43) {
        ((IMessageManager) aActionS418S0200000_43.l0).removeMessageListener((WGameInviteControlWidget) aActionS418S0200000_43.l1);
    }

    public static final void run$14(AActionS418S0200000_43 aActionS418S0200000_43) {
        C21158117kG c21158117kG = (C21158117kG) aActionS418S0200000_43.l0;
        c21158117kG.LIZ.remove((InterfaceC21158017kF) aActionS418S0200000_43.l1);
    }

    public static final void run$2(AActionS418S0200000_43 aActionS418S0200000_43) {
        ((ArrayList) ((MVIBindingImpl) aActionS418S0200000_43.l0).LIZJ).remove((Function1) aActionS418S0200000_43.l1);
    }

    public static final void run$3(AActionS418S0200000_43 aActionS418S0200000_43) {
        ((MVIBindingImpl) aActionS418S0200000_43.l0).LJII.j.remove((Function1) aActionS418S0200000_43.l1);
    }

    public static final void run$4(AActionS418S0200000_43 aActionS418S0200000_43) {
        QmiHandler.removeCallbacks2(((C21118917dw) aActionS418S0200000_43.l0).d, (RunnableC21119017dx) aActionS418S0200000_43.l1);
    }

    public static final void run$6(AActionS418S0200000_43 aActionS418S0200000_43) {
        ((IMessageManager) aActionS418S0200000_43.l0).removeMessageListener((GameHonorEffectWidget) aActionS418S0200000_43.l1);
    }

    public static final void run$7(AActionS418S0200000_43 aActionS418S0200000_43) {
        ((VoiceChatViewModel) aActionS418S0200000_43.l0).Zk1().jd((C21242517xs) aActionS418S0200000_43.l1);
    }

    public static final void run$10(AActionS418S0200000_43 aActionS418S0200000_43) {
        ((VoteIconModel) aActionS418S0200000_43.l0).LJII(C17ON.LIZ);
        ((StateBuffer) aActionS418S0200000_43.l1).LIZJ(new C1637690sbs());
    }

    public static final void run$11(AActionS418S0200000_43 aActionS418S0200000_43) {
        ((AudienceInviteDialogFragment) aActionS418S0200000_43.l0).dismissAllowingStateLoss();
        Function0 function0 = (Function0) aActionS418S0200000_43.l1;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void run$13(AActionS418S0200000_43 aActionS418S0200000_43) {
        Ref.IntRef intRef = (Ref.IntRef) aActionS418S0200000_43.l0;
        SingleEmitter singleEmitter = (SingleEmitter) aActionS418S0200000_43.l1;
        if (intRef.element < 3) {
            singleEmitter.onError(C21129117fa.LIZIZ("count < 3 when complete", null));
        }
    }

    public static final void run$5(final AActionS418S0200000_43 aActionS418S0200000_43) {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C1996007l5.LIZ.post(new Runnable() { // from class: X.17wo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AActionS418S0200000_43 aActionS418S0200000_432 = this.a;
                    ((C21235617wl) aActionS418S0200000_432.l0).LIZIZ.remove((Function1) aActionS418S0200000_432.l1);
                }
            });
        } else {
            ((C21235617wl) aActionS418S0200000_43.l0).LIZIZ.remove((Function1) aActionS418S0200000_43.l1);
        }
    }

    public static final void run$8(AActionS418S0200000_43 aActionS418S0200000_43) throws JSONException {
        ((JSONObject) aActionS418S0200000_43.l0).put("count_down", 0);
        C17NE<?> c17neM8 = ((InterfaceC1641950sik) aActionS418S0200000_43.l1).m8();
        if (c17neM8 != null) {
            c17neM8.sendJsEvent("H5_webcastNotification", (JSONObject) aActionS418S0200000_43.l0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anim native is ready, ts: ");
        sb.append(System.currentTimeMillis());
        C20878916gK.LIZ("ttlive_red_packet", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$9(AActionS418S0200000_43 aActionS418S0200000_43) {
        if (C1579790r6U.LIZIZ((AbstractC1443570nYm) ((ScoreboardInvitationHandler) aActionS418S0200000_43.l0).b.LIZLLL().c) == ((C17Y1) aActionS418S0200000_43.l1)) {
            ((ScoreboardInvitationHandler) aActionS418S0200000_43.l0).b.LIZLLL().LIZJ(C1443580nYn.LIZ);
        }
    }

    public static final void run$15(AActionS418S0200000_43 aActionS418S0200000_43) {
        NextLiveData<String> nextLiveDataCt0;
        NextLiveData<Integer> nextLiveDataMV;
        ToolbarPkIdleHolder toolbarPkIdleHolder = (ToolbarPkIdleHolder) aActionS418S0200000_43.l0;
        Function0 function0 = (Function0) aActionS418S0200000_43.l1;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataMV = interfaceC20896516jALIZ.MV()) != null) {
            nextLiveDataMV.setValue(1);
        }
        InterfaceC20996416zH interfaceC20996416zHLIZ = C210139175a.LIZ();
        C17A1 c17a1 = toolbarPkIdleHolder.LIZ;
        PkPanelType pkPanelType = PkPanelType.Anchor;
        c17a1.getClass();
        interfaceC20996416zHLIZ.LJIIIIZZ(C17A1.LJ(pkPanelType));
        InterfaceC20896516jA interfaceC20896516jALIZ2 = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ2 != null && (nextLiveDataCt0 = interfaceC20896516jALIZ2.Ct0()) != null) {
            toolbarPkIdleHolder.LIZ.getClass();
            nextLiveDataCt0.setValue(C17A1.LJFF(pkPanelType));
        }
        toolbarPkIdleHolder.LIZLLL(pkPanelType, IvPkId.MAIN, true);
        function0.invoke();
        toolbarPkIdleHolder.LJ.clear();
    }

    public AActionS418S0200000_43(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
