package Y;

import X.C0QEL;
import X.C1442730nXQ;
import X.C1580540r7h;
import X.C1621630sBy;
import X.C1635610sYW;
import X.C1637570sbg;
import X.C1639270seQ;
import X.C173C;
import X.C20867316eS;
import X.C20881316gi;
import X.C20893516ig;
import X.C20899416jd;
import X.C20900316jm;
import X.C20901916k2;
import X.C20910316lO;
import X.C20912616ll;
import X.C20914216m1;
import X.C20924616nh;
import X.C20927016o5;
import X.C20928616oL;
import X.C20934516pI;
import X.C20943016qf;
import X.C20950916rw;
import X.C20952616sD;
import X.C20961716tg;
import X.C20961916ti;
import X.C20962016tj;
import X.C20982716x4;
import X.C20982816x5;
import X.C20982916x6;
import X.C20987116xm;
import X.C20987616xr;
import X.C20987816xt;
import X.C21065917Pa;
import X.C21146617iP;
import X.C21155217jn;
import X.C21155417jp;
import X.C21156417jz;
import X.C21166617ld;
import X.C21174817mx;
import X.C21177617nP;
import X.C21236917wy;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC20893416if;
import X.InterfaceC20961616tf;
import X.InterfaceC21148917im;
import X.InterfaceC21156717k2;
import X.InterfaceC21185817oj;
import X.InterfaceC21188417p9;
import android.content.Context;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.incentive.balance.gemstone.DiamondExchangeResponse;
import com.bytedance.android.live.incentive.exchange.ui.IncomeExchangePopupDialog;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.model.diamond.IDiamondExtra;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.live.recharge.trace.ExchangeTraceEvent;
import com.bytedance.android.live.recharge.utils.ApiResult;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.impl.multianchor.connect.RelinkBackendService;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.link.biz.component.MultiSwitchToPkImpl;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.IAnchorApplyData;
import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage;
import com.bytedance.android.livesdk.link.model.ISwitchChannelInviteData;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS2S0200100_43 implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    public static final Object invoke$17(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        return IncomeExchangePopupDialog.doExchange$lambda$6((IncomeExchangePopupDialog) aObjectS2S0200100_43.l0, (C21177617nP) aObjectS2S0200100_43.l1, aObjectS2S0200100_43.j2, (DiamondExchangeResponse) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        C20961716tg c20961716tg = (C20961716tg) aObjectS2S0200100_43.l0;
        C20987116xm params = (C20987116xm) aObjectS2S0200100_43.l1;
        long j = aObjectS2S0200100_43.j2;
        Throwable th = (Throwable) obj;
        C20943016qf c20943016qf = c20961716tg.LJII;
        c20943016qf.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        c20943016qf.LJIJI(C20952616sD.LIZ(params.LIZ, params.LIZIZ), "linkmic/reply/", th, System.currentTimeMillis() - j, new AObjectS332S0100000_43(params, 0));
        InterfaceC20961616tf interfaceC20961616tf = c20961716tg.LIZIZ;
        if (interfaceC20961616tf != null) {
            interfaceC20961616tf.X(params, th, j);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) throws JSONException {
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS2S0200100_43.l0;
        C20928616oL bizStartParams = (C20928616oL) aObjectS2S0200100_43.l1;
        long j = aObjectS2S0200100_43.j2;
        C20927016o5 c20927016o5LJIILLIIL = pkAnchorLauncher.LJIILLIIL();
        if (c20927016o5LJIILLIIL != null) {
            long jLIZ = C20867316eS.LIZ(j);
            int iIntValue = pkAnchorLauncher.LIZ.invoke().intValue();
            Intrinsics.checkNotNullParameter(bizStartParams, "bizStartParams");
            HashMap map = new HashMap();
            C20927016o5.LIZJ(map, bizStartParams);
            C20924616nh c20924616nhLIZLLL = c20927016o5LJIILLIIL.LIZLLL();
            if (c20924616nhLIZLLL != null) {
                C20924616nh.LJIJ(c20924616nhLIZLLL, "linkmic/biz/start", jLIZ, 0, iIntValue, map, 4);
            }
        }
        pkAnchorLauncher.LJIIJJI = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$15(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        InterfaceC21188417p9 interfaceC21188417p9 = (InterfaceC21188417p9) aObjectS2S0200100_43.l0;
        long j = aObjectS2S0200100_43.j2;
        InterfaceC21185817oj interfaceC21185817oj = (InterfaceC21185817oj) aObjectS2S0200100_43.l1;
        C1580540r7h c1580540r7h = (C1580540r7h) ((ExtraResponse) obj).LIZJ;
        int i = c1580540r7h.a;
        int i2 = c1580540r7h.b;
        C21065917Pa.LIZ(ExchangeTraceEvent.DIAMOND_AUTO_EXCHANGE.getEventType(), "auto_exchange", new AObjectS1S0002000_43(i, i2, 1));
        if (interfaceC21188417p9 != null) {
            interfaceC21188417p9.gW0(j, interfaceC21185817oj, true, i, i2);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        C20961716tg c20961716tg = (C20961716tg) aObjectS2S0200100_43.l0;
        C20987616xr c20987616xr = (C20987616xr) aObjectS2S0200100_43.l1;
        long j = aObjectS2S0200100_43.j2;
        Throwable th = (Throwable) obj;
        c20961716tg.LJII.LJIJI(c20987616xr.LIZ, "linkmic/apply/", th, System.currentTimeMillis() - j, new AObjectS134S0000000_43(5));
        InterfaceC20961616tf interfaceC20961616tf = c20961716tg.LIZIZ;
        if (interfaceC20961616tf != null) {
            interfaceC20961616tf.Y(c20987616xr, th, j);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$20(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        C20982816x5 c20982816x5 = (C20982816x5) aObjectS2S0200100_43.l0;
        long j = aObjectS2S0200100_43.j2;
        RelinkBackendService relinkBackendService = (RelinkBackendService) aObjectS2S0200100_43.l1;
        Throwable th = (Throwable) obj;
        C20934516pI c20934516pILJJJJZ = C20901916k2.LJJJJZ();
        if (c20934516pILJJJJZ != null) {
            c20934516pILJJJJZ.LJIILIIL(c20982816x5, null, th, C20867316eS.LIZ(j));
        }
        relinkBackendService.b.LIZIZ(c20982816x5, th);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        C20961716tg c20961716tg = (C20961716tg) aObjectS2S0200100_43.l0;
        C20987816xt c20987816xt = (C20987816xt) aObjectS2S0200100_43.l1;
        long j = aObjectS2S0200100_43.j2;
        Throwable th = (Throwable) obj;
        c20961716tg.LJII.LJIJI(c20987816xt.LIZ, "linkmic/permit/", th, System.currentTimeMillis() - j, new AObjectS332S0100000_43(c20987816xt, 4));
        InterfaceC20961616tf interfaceC20961616tf = c20961716tg.LIZIZ;
        if (interfaceC20961616tf != null) {
            interfaceC20961616tf.T(c20987816xt, th, j);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        C20961716tg c20961716tg = (C20961716tg) aObjectS2S0200100_43.l0;
        C20961916ti c20961916ti = (C20961916ti) aObjectS2S0200100_43.l1;
        long j = aObjectS2S0200100_43.j2;
        c20961716tg.LJII.LJIL(c20961916ti.LIZ, "linkmic/kickout/", System.currentTimeMillis() - j, ((ExtraResponse) obj).LIZ, new AObjectS134S0000000_43(6));
        InterfaceC20961616tf interfaceC20961616tf = c20961716tg.LIZIZ;
        if (interfaceC20961616tf != null) {
            interfaceC20961616tf.LLJZ(c20961916ti, j);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        C20961716tg c20961716tg = (C20961716tg) aObjectS2S0200100_43.l0;
        C20961916ti c20961916ti = (C20961916ti) aObjectS2S0200100_43.l1;
        long j = aObjectS2S0200100_43.j2;
        Throwable th = (Throwable) obj;
        c20961716tg.LJII.LJIJI(c20961916ti.LIZ, "linkmic/kickout/", th, System.currentTimeMillis() - j, new AObjectS134S0000000_43(5));
        InterfaceC20961616tf interfaceC20961616tf = c20961716tg.LIZIZ;
        if (interfaceC20961616tf != null) {
            interfaceC20961616tf.LLLLLLLLLL(c20961916ti, th, j);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        C20961716tg c20961716tg = (C20961716tg) aObjectS2S0200100_43.l0;
        C20962016tj c20962016tj = (C20962016tj) aObjectS2S0200100_43.l1;
        long j = aObjectS2S0200100_43.j2;
        Disposable disposable = c20961716tg.LJFF.get(c20962016tj.LIZLLL);
        if (disposable != null) {
            disposable.dispose();
        }
        HashMap<String, Disposable> map = c20961716tg.LJFF;
        TypeIntrinsics.asMutableMap(map).remove(c20962016tj.LIZLLL);
        c20961716tg.LJII.LJIJJLI(c20962016tj.LIZ, System.currentTimeMillis() - j, "linkmic/cancel/", "");
        InterfaceC20961616tf interfaceC20961616tf = c20961716tg.LIZIZ;
        if (interfaceC20961616tf != null) {
            interfaceC20961616tf.Z(c20962016tj, j);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) throws JSONException {
        ISwitchSceneData iSwitchSceneData;
        String str;
        InterfaceC1162704Zy<IBattleAttachedInfo> interfaceC1162704ZyGn;
        MultiSwitchToPkImpl multiSwitchToPkImpl = (MultiSwitchToPkImpl) aObjectS2S0200100_43.l0;
        long j = aObjectS2S0200100_43.j2;
        C20914216m1 c20914216m1 = (C20914216m1) aObjectS2S0200100_43.l1;
        ISwitchSceneDataBridge iSwitchSceneDataBridge = (ISwitchSceneDataBridge) obj;
        C20914216m1 c20914216m12 = null;
        value = null;
        IBattleAttachedInfo value = null;
        if (iSwitchSceneDataBridge != null) {
            iSwitchSceneData = (ISwitchSceneData) iSwitchSceneDataBridge;
        } else {
            iSwitchSceneData = null;
        }
        C20912616ll.LJJIFFI(C20900316jm.LJJJJLI(multiSwitchToPkImpl), C20867316eS.LIZ(j), iSwitchSceneData, null, 8);
        if (iSwitchSceneData != null) {
            iSwitchSceneData.getRtcExtInfo();
            iSwitchSceneData.getLiveCoreExtInfo();
        }
        if (c20914216m1 != null) {
            c20914216m1.LIZ = iSwitchSceneData;
            c20914216m1.LIZJ = false;
            InterfaceC20893416if interfaceC20893416ifLJJIJL = C20900316jm.LJJIJL(multiSwitchToPkImpl);
            if (interfaceC20893416ifLJJIJL != null && (interfaceC1162704ZyGn = interfaceC20893416ifLJJIJL.Gn()) != null) {
                value = interfaceC1162704ZyGn.getValue();
            }
            c20914216m1.LJIILL = value;
            c20914216m12 = c20914216m1;
        }
        multiSwitchToPkImpl.LIZJ(c20914216m12);
        if (c20914216m1 != null && c20914216m1.LIZLLL != null) {
            C20910316lO c20910316lOLJJII = C20900316jm.LJJII(multiSwitchToPkImpl);
            IRoom iRoomLIZ = multiSwitchToPkImpl.LIZ();
            if (c20914216m1.LJ == ILinkMicBattleInviteMessage.BattleInviteType.BattleInviteType_MultipleMatches3.ordinal()) {
                str = "2in3pk";
            } else {
                str = "routine_pk";
            }
            C20910316lO.LIZ(c20910316lOLJJII, iRoomLIZ, true, str, false, false, 56);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$11(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) throws JSONException {
        String str;
        C20914216m1 c20914216m1 = (C20914216m1) aObjectS2S0200100_43.l0;
        MultiSwitchToPkImpl multiSwitchToPkImpl = (MultiSwitchToPkImpl) aObjectS2S0200100_43.l1;
        long j = aObjectS2S0200100_43.j2;
        Throwable th = (Throwable) obj;
        C1635610sYW.LIZ(th);
        if (c20914216m1 != null && c20914216m1.LIZLLL != null) {
            C20910316lO c20910316lOLJJII = C20900316jm.LJJII(multiSwitchToPkImpl);
            IRoom iRoomLIZ = multiSwitchToPkImpl.LIZ();
            if (c20914216m1.LJ == ILinkMicBattleInviteMessage.BattleInviteType.BattleInviteType_MultipleMatches3.ordinal()) {
                str = "2in3pk";
            } else {
                str = "routine_pk";
            }
            C20910316lO.LIZ(c20910316lOLJJII, iRoomLIZ, false, str, false, false, 56);
        }
        C20912616ll.LJJIFFI(C20900316jm.LJJJJLI(multiSwitchToPkImpl), C20867316eS.LIZ(j), null, th, 4);
        C1442730nXQ.LIZLLL(th);
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) throws JSONException {
        ApiServerException apiServerException;
        String errorMsg;
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS2S0200100_43.l0;
        C20928616oL bizStartParams = (C20928616oL) aObjectS2S0200100_43.l1;
        long j = aObjectS2S0200100_43.j2;
        Throwable throwable = (Throwable) obj;
        if ((throwable instanceof ApiServerException) && (errorMsg = (apiServerException = (ApiServerException) throwable).getErrorMsg()) != null && errorMsg.length() != 0) {
            String errorMsg2 = apiServerException.getErrorMsg();
            if (errorMsg2 == null) {
                errorMsg2 = "";
            }
            C1442730nXQ.LIZJ(errorMsg2, throwable);
        } else {
            C1442730nXQ.LIZLLL(throwable);
        }
        pkAnchorLauncher.LJIIJJI = false;
        C20927016o5 c20927016o5LJIILLIIL = pkAnchorLauncher.LJIILLIIL();
        if (c20927016o5LJIILLIIL != null) {
            long jLIZ = C20867316eS.LIZ(j);
            int iIntValue = pkAnchorLauncher.LIZ.invoke().intValue();
            Intrinsics.checkNotNull(throwable);
            Intrinsics.checkNotNullParameter(bizStartParams, "bizStartParams");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            HashMap map = new HashMap();
            C20927016o5.LIZJ(map, bizStartParams);
            C20924616nh c20924616nhLIZLLL = c20927016o5LJIILLIIL.LIZLLL();
            if (c20924616nhLIZLLL != null) {
                C20924616nh.LJIIZILJ(c20924616nhLIZLLL, "linkmic/biz/start", throwable, jLIZ, 0, iIntValue, map, 8);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$16(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) throws JSONException {
        long jLIZ;
        PlayMode playMode = (PlayMode) aObjectS2S0200100_43.l0;
        long j = aObjectS2S0200100_43.j2;
        C173C c173c = (C173C) aObjectS2S0200100_43.l1;
        Throwable th = (Throwable) obj;
        C20912616ll c20912616llLJJIJL = C20901916k2.LJJIJL();
        if (c20912616llLJJIJL != null) {
            C20893516ig c20893516igLJIJJLI = C20901916k2.LJIJJLI();
            if (c20893516igLJIJJLI != null) {
                jLIZ = c20893516igLJIJJLI.LIZ();
            } else {
                jLIZ = 0;
            }
            c20912616llLJJIJL.LJIIL(jLIZ, playMode.toString(), th);
        }
        C20924616nh c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL();
        if (c20924616nhLJIILLIIL != null) {
            C20924616nh.LJIIZILJ(c20924616nhLJIILLIIL, "linkmic/change_multi_pk_mode_tab", th, System.currentTimeMillis() - j, 0, 0, null, 56);
        }
        Context contextLJI = C1621630sBy.LJI();
        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
        C1442730nXQ.LIZ(contextLJI, th);
        if (c173c != null) {
            Intrinsics.checkNotNull(th);
            c173c.onFailed(C21236917wy.LIZ(th));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$19(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        C20982916x6 params = (C20982916x6) aObjectS2S0200100_43.l0;
        long j = aObjectS2S0200100_43.j2;
        RelinkBackendService relinkBackendService = (RelinkBackendService) aObjectS2S0200100_43.l1;
        Throwable th = (Throwable) obj;
        C20934516pI c20934516pILJJJJZ = C20901916k2.LJJJJZ();
        if (c20934516pILJJJJZ != null) {
            long jLIZ = C20867316eS.LIZ(j);
            Intrinsics.checkNotNullParameter(params, "params");
            JSONObject jSONObject = new JSONObject();
            C20881316gi.LIZLLL(jSONObject, "reply_params", params.toString());
            c20934516pILJJJJZ.LIZJ(jSONObject);
            C20900316jm.LJJJJI(c20934516pILJJJJZ).LJJJJI("switch_channel_reply_failed", th, jSONObject, Long.valueOf(jLIZ));
            C20900316jm.LJJLIL(c20934516pILJJJJZ).LIZJ("/webcast/linkmic/switch_channel_reply/", new C20899416jd(params.LJI, 0, 0, 0, null, params.LIZ, 0, null, null, null, null, 4062), th, jLIZ);
        }
        relinkBackendService.b.LJII(params, th);
        return Unit.INSTANCE;
    }

    public static final Object invoke$21(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) throws JSONException {
        C20982716x4 params = (C20982716x4) aObjectS2S0200100_43.l0;
        long j = aObjectS2S0200100_43.j2;
        RelinkBackendService relinkBackendService = (RelinkBackendService) aObjectS2S0200100_43.l1;
        C20934516pI c20934516pILJJJJZ = C20901916k2.LJJJJZ();
        if (c20934516pILJJJJZ != null) {
            long jLIZ = C20867316eS.LIZ(j);
            Intrinsics.checkNotNullParameter(params, "params");
            JSONObject jSONObject = new JSONObject();
            C20881316gi.LIZLLL(jSONObject, "params", params.toString());
            c20934516pILJJJJZ.LIZJ(jSONObject);
            C20900316jm.LJJJJI(c20934516pILJJJJZ).LJJJIL(jLIZ, "switch_channel_cancel_success", jSONObject);
            C20900316jm.LJJLIL(c20934516pILJJJJZ).LJ("/webcast/linkmic/switch_channel_cancel/", new C20899416jd(0, 0, 0, 0, params.LJFF, 0, 0, null, null, null, null, 4079), jLIZ);
        }
        relinkBackendService.b.LIZLLL(params);
        return Unit.INSTANCE;
    }

    public static final Object invoke$22(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        C20982716x4 params = (C20982716x4) aObjectS2S0200100_43.l0;
        long j = aObjectS2S0200100_43.j2;
        RelinkBackendService relinkBackendService = (RelinkBackendService) aObjectS2S0200100_43.l1;
        Throwable th = (Throwable) obj;
        C20934516pI c20934516pILJJJJZ = C20901916k2.LJJJJZ();
        if (c20934516pILJJJJZ != null) {
            long jLIZ = C20867316eS.LIZ(j);
            Intrinsics.checkNotNullParameter(params, "params");
            JSONObject jSONObject = new JSONObject();
            C20881316gi.LIZLLL(jSONObject, "params", params.toString());
            c20934516pILJJJJZ.LIZJ(jSONObject);
            C20900316jm.LJJJJI(c20934516pILJJJJZ).LJJJJI("switch_channel_cancel_failed", th, jSONObject, Long.valueOf(jLIZ));
            C20900316jm.LJJLIL(c20934516pILJJJJZ).LIZJ("/webcast/linkmic/switch_channel_cancel/", new C20899416jd(0, 0, 0, 0, params.LJFF, 0, 0, null, null, null, null, 4079), th, jLIZ);
        }
        relinkBackendService.b.LIZ(params, th);
        return Unit.INSTANCE;
    }

    public static final Object invoke$23(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) throws JSONException {
        C20982916x6 params = (C20982916x6) aObjectS2S0200100_43.l0;
        long j = aObjectS2S0200100_43.j2;
        RelinkBackendService relinkBackendService = (RelinkBackendService) aObjectS2S0200100_43.l1;
        C20934516pI c20934516pILJJJJZ = C20901916k2.LJJJJZ();
        if (c20934516pILJJJJZ != null) {
            long jLIZ = C20867316eS.LIZ(j);
            Intrinsics.checkNotNullParameter(params, "params");
            JSONObject jSONObject = new JSONObject();
            C20881316gi.LIZLLL(jSONObject, "reply_params", params.toString());
            c20934516pILJJJJZ.LIZJ(jSONObject);
            C20900316jm.LJJJJI(c20934516pILJJJJZ).LJJJIL(jLIZ, "switch_channel_reply_success", jSONObject);
            C20900316jm.LJJLIL(c20934516pILJJJJZ).LJ("/webcast/linkmic/switch_channel_reply/", new C20899416jd(params.LJI, 0, 0, 0, null, params.LIZ, 0, null, null, null, null, 4062), jLIZ);
        }
        relinkBackendService.b.LJFF(params);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        IAnchorPermitData iAnchorPermitData;
        C20961716tg c20961716tg = (C20961716tg) aObjectS2S0200100_43.l0;
        C20987816xt params = (C20987816xt) aObjectS2S0200100_43.l1;
        long j = aObjectS2S0200100_43.j2;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        if (extraResponse != null && (iAnchorPermitData = (IAnchorPermitData) extraResponse.LIZJ) != null) {
            InterfaceC20961616tf interfaceC20961616tf = c20961716tg.LIZIZ;
            if (interfaceC20961616tf != null) {
                interfaceC20961616tf.a0(params, iAnchorPermitData, j);
            }
            C20943016qf c20943016qf = c20961716tg.LJII;
            IAnchorPermitData permitData = (IAnchorPermitData) extraResponse.LIZJ;
            int i = extraResponse.LIZ;
            c20943016qf.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(permitData, "permitData");
            c20943016qf.LJIL(params.LIZ, "linkmic/permit/", System.currentTimeMillis() - j, i, new AObjectS1S0300100_43(j, params, c20943016qf, permitData, 0));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        C20961716tg c20961716tg = (C20961716tg) aObjectS2S0200100_43.l0;
        C20962016tj c20962016tj = (C20962016tj) aObjectS2S0200100_43.l1;
        long j = aObjectS2S0200100_43.j2;
        Throwable th = (Throwable) obj;
        Disposable disposable = c20961716tg.LJFF.get(c20962016tj.LIZLLL);
        if (disposable != null) {
            disposable.dispose();
        }
        HashMap<String, Disposable> map = c20961716tg.LJFF;
        TypeIntrinsics.asMutableMap(map).remove(c20962016tj.LIZLLL);
        c20961716tg.LJII.LJIJI(c20962016tj.LIZ, "linkmic/cancel/", th, System.currentTimeMillis() - j, new AObjectS134S0000000_43(5));
        InterfaceC20961616tf interfaceC20961616tf = c20961716tg.LIZIZ;
        if (interfaceC20961616tf != null) {
            interfaceC20961616tf.e0(c20962016tj, th, j);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        IAnchorApplyData iAnchorApplyData;
        long jLIZ;
        String strLIZ;
        C20961716tg c20961716tg = (C20961716tg) aObjectS2S0200100_43.l0;
        C20987616xr c20987616xr = (C20987616xr) aObjectS2S0200100_43.l1;
        long j = aObjectS2S0200100_43.j2;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        if (extraResponse != null && (iAnchorApplyData = (IAnchorApplyData) extraResponse.LIZJ) != null) {
            InterfaceC20961616tf interfaceC20961616tf = c20961716tg.LIZIZ;
            if (interfaceC20961616tf != null) {
                interfaceC20961616tf.d0(c20987616xr, iAnchorApplyData, j);
            }
            c20961716tg.LJII.LJIL(c20987616xr.LIZ, "linkmic/apply/", System.currentTimeMillis() - j, extraResponse.LIZ, new AObjectS134S0000000_43(6));
            if (iAnchorApplyData.getWaitSec() > 0) {
                jLIZ = iAnchorApplyData.getWaitSec() + C0QEL.LIZ.LIZ().LIZLLL();
            } else {
                jLIZ = C0QEL.LIZ.LIZ().LIZ();
            }
            Observable<Long> observableTimer = Observable.timer(jLIZ, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(c20961716tg, c20987616xr, 3), 11));
            c20961716tg.LJ.add(disposableSubscribe);
            IBaseUser owner = c20987616xr.LJII.getOwner();
            if (owner != null && (strLIZ = C1639270seQ.LIZ(owner)) != null) {
                c20961716tg.LJFF.put(strLIZ, disposableSubscribe);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$14(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        C21156417jz c21156417jz = (C21156417jz) aObjectS2S0200100_43.l0;
        long j = aObjectS2S0200100_43.j2;
        C21155217jn c21155217jn = (C21155217jn) aObjectS2S0200100_43.l1;
        InterfaceC21156717k2 interfaceC21156717k2 = (InterfaceC21156717k2) obj;
        if (interfaceC21156717k2 != null) {
            C21155417jp.LIZJ(j, ApiResult.RESPONSE_SUCCESS.getValue());
            c21156417jz.LJJJJ.onNext(2);
            if (!c21156417jz.LJJJJIZL) {
                c21156417jz.LIZLLL(interfaceC21156717k2, false);
                PropertyOwner<Map<Long, IDiamondExtra>> propertyOwner = c21156417jz.LJJIL;
                Map<Long, IDiamondExtra> mapLJFF = interfaceC21156717k2.LJFF();
                if (mapLJFF == null) {
                    mapLJFF = MapsKt__MapsKt.emptyMap();
                }
                propertyOwner.LIZJ(mapLJFF);
                PropertyOwner<Map<Long, IPanelExtraInfo>> propertyOwner2 = c21156417jz.LJJIZ;
                Map<Long, IPanelExtraInfo> panelExtraInfo = interfaceC21156717k2.getPanelExtraInfo();
                if (panelExtraInfo == null) {
                    panelExtraInfo = MapsKt__MapsKt.emptyMap();
                }
                propertyOwner2.LIZJ(panelExtraInfo);
                c21156417jz.LJJJ.LIZJ(new LinkedHashMap());
                for (Map.Entry<Long, IDiamondExtra> entry : c21156417jz.LJJIL.c.entrySet()) {
                    Map<Long, String> map = c21156417jz.LJJJ.c;
                    Long key = entry.getKey();
                    String couponInfo = entry.getValue().getCouponInfo();
                    if (couponInfo == null) {
                        couponInfo = "";
                    }
                    map.put(key, couponInfo);
                }
                c21156417jz.LJJIIZ.onNext(interfaceC21156717k2);
                c21156417jz.LJJJJ.onNext(8);
                long jLongValue = ((Number) C21146617iP.LJJIII.getValue(null, C21146617iP.LIZ[25])).longValue();
                if (jLongValue >= 0 && c21156417jz.LJIJI.c.booleanValue()) {
                    Observable<Long> observableTimer = Observable.timer(jLongValue, TimeUnit.MILLISECONDS);
                    Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                    RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(c21156417jz, c21155217jn, 65), 711)), c21156417jz.LIZ);
                }
            }
        } else {
            c21156417jz.LJJJJ.onNext(3);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$18(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) throws JSONException {
        ISwitchChannelInviteData iSwitchChannelInviteData;
        Long lValueOf;
        C20982816x5 params = (C20982816x5) aObjectS2S0200100_43.l0;
        long j = aObjectS2S0200100_43.j2;
        RelinkBackendService relinkBackendService = (RelinkBackendService) aObjectS2S0200100_43.l1;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        if (extraResponse != null && (iSwitchChannelInviteData = (ISwitchChannelInviteData) extraResponse.LIZJ) != null && !iSwitchChannelInviteData.isFailure()) {
            C20934516pI c20934516pILJJJJZ = C20901916k2.LJJJJZ();
            if (c20934516pILJJJJZ != null) {
                ISwitchChannelInviteData iSwitchChannelInviteData2 = (ISwitchChannelInviteData) extraResponse.LIZJ;
                long jLIZ = C20867316eS.LIZ(j);
                Intrinsics.checkNotNullParameter(params, "params");
                JSONObject jSONObject = new JSONObject();
                C20881316gi.LIZLLL(jSONObject, "invite_params", params.toString());
                if (iSwitchChannelInviteData2 != null) {
                    lValueOf = Long.valueOf(iSwitchChannelInviteData2.getWaitSec());
                } else {
                    lValueOf = null;
                }
                C20881316gi.LIZLLL(jSONObject, "wait_sec", String.valueOf(lValueOf));
                c20934516pILJJJJZ.LIZJ(jSONObject);
                C20900316jm.LJJJJI(c20934516pILJJJJZ).LJJJIL(jLIZ, "switch_channel_invite_success", jSONObject);
                C20900316jm.LJJLIL(c20934516pILJJJJZ).LJ("/webcast/linkmic/switch_channel_invite/", new C20899416jd(params.LIZIZ, 0, 0, 0, null, 0, 0, null, null, null, null, 4094), jLIZ);
            }
        } else {
            C20934516pI c20934516pILJJJJZ2 = C20901916k2.LJJJJZ();
            if (c20934516pILJJJJZ2 != null) {
                c20934516pILJJJJZ2.LJIILIIL(params, (ISwitchChannelInviteData) extraResponse.LIZJ, new Exception("inviter not support"), C20867316eS.LIZ(j));
            }
        }
        C20950916rw c20950916rw = relinkBackendService.c;
        ((InterfaceC1616790s4A) c20950916rw.h.LIZ(c20950916rw, C20950916rw.f4329m[5])).LIZ(extraResponse.LIZJ);
        relinkBackendService.b.LIZJ(params, (ISwitchChannelInviteData) extraResponse.LIZJ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$9(AObjectS2S0200100_43 aObjectS2S0200100_43, Object obj) {
        long availableDiamonds;
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        InterfaceC21148917im interfaceC21148917imRechargeCenter2;
        InterfaceC21148917im interfaceC21148917imRechargeCenter3;
        InterfaceC21148917im interfaceC21148917imRechargeCenter4;
        InterfaceC21148917im interfaceC21148917imRechargeCenter5;
        InterfaceC21148917im interfaceC21148917imRechargeCenter6;
        int i = C21174817mx.LIZIZ[((Order.State) ((Order) aObjectS2S0200100_43.l0).getState().LIZIZ).ordinal()];
        if (i != 1) {
            if (i == 2) {
                Throwable th = new Throwable("下单失败");
                IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
                if (iRechargeService != null && (interfaceC21148917imRechargeCenter6 = iRechargeService.rechargeCenter()) != null) {
                    interfaceC21148917imRechargeCenter6.sync("exchange");
                }
                IRechargeService iRechargeService2 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
                if (iRechargeService2 != null && (interfaceC21148917imRechargeCenter5 = iRechargeService2.rechargeCenter()) != null) {
                    interfaceC21148917imRechargeCenter5.syncExchangeInfo();
                }
                InterfaceC21185817oj interfaceC21185817oj = (InterfaceC21185817oj) aObjectS2S0200100_43.l1;
                if (interfaceC21185817oj != null) {
                    interfaceC21185817oj.LIZ(th);
                }
                C21166617ld.LIZ(th);
            }
        } else {
            IRechargeService iRechargeService3 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
            if (iRechargeService3 != null && (interfaceC21148917imRechargeCenter4 = iRechargeService3.rechargeCenter()) != null) {
                availableDiamonds = interfaceC21148917imRechargeCenter4.getAvailableDiamonds();
            } else {
                availableDiamonds = 0;
            }
            long j = availableDiamonds + aObjectS2S0200100_43.j2;
            IRechargeService iRechargeService4 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
            if (iRechargeService4 != null && (interfaceC21148917imRechargeCenter3 = iRechargeService4.rechargeCenter()) != null) {
                interfaceC21148917imRechargeCenter3.setAvailableDiamonds(j);
            }
            IRechargeService iRechargeService5 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
            if (iRechargeService5 != null && (interfaceC21148917imRechargeCenter2 = iRechargeService5.rechargeCenter()) != null) {
                interfaceC21148917imRechargeCenter2.sync("exchange");
            }
            IRechargeService iRechargeService6 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
            if (iRechargeService6 != null && (interfaceC21148917imRechargeCenter = iRechargeService6.rechargeCenter()) != null) {
                interfaceC21148917imRechargeCenter.syncExchangeInfo();
            }
            C21166617ld.LJI(Long.valueOf(aObjectS2S0200100_43.j2), "live_detail");
            InterfaceC21185817oj interfaceC21185817oj2 = (InterfaceC21185817oj) aObjectS2S0200100_43.l1;
            if (interfaceC21185817oj2 != null) {
                interfaceC21185817oj2.LIZLLL(null);
            }
        }
        return Unit.INSTANCE;
    }

    public AObjectS2S0200100_43(Object obj, Object obj2, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.j2 = j;
    }

    public AObjectS2S0200100_43(long j, C20914216m1 c20914216m1, MultiSwitchToPkImpl multiSwitchToPkImpl, int i) {
        this.$t = i;
        if (10 - i != 0) {
            this.l0 = c20914216m1;
            this.l1 = multiSwitchToPkImpl;
            this.j2 = j;
        } else {
            this.l0 = multiSwitchToPkImpl;
            this.j2 = j;
            this.l1 = c20914216m1;
        }
    }
}
