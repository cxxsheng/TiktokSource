package Y;

import X.C04IU;
import X.C04IW;
import X.C04KI;
import X.C04L9;
import X.C04QX;
import X.C04ZS;
import X.C1114704Hm;
import X.C1114804Hn;
import X.C1115204Hr;
import X.C1115504Hu;
import X.C1115704Hw;
import X.C1116004Hz;
import X.C1116204Ib;
import X.C1120504Js;
import X.C1121804Kf;
import X.C1122304Kk;
import X.C1563305xU;
import X.C907970Zcu;
import X.InterfaceC1116404Id;
import X.InterfaceC1117404In;
import X.InterfaceC1128304Ms;
import X.InterfaceC275220Ajl;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.livepullstream.api.apm.EnterRoomErrorResult;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.feedback.view.model.InsertItemInfo;
import com.bytedance.android.livesdk.feedback.view.model.RemoveItemInfo;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.aggregation.presenter.widget.AggregatedCoverPresenter;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.ml.video.panel.BottomEpisodePanelV2;
import com.ss.android.ugc.aweme.playlet.uimodule.PlayletOutDescCardPresenter;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.ugc.live.sdk.msg.stream.MessageStreamManager;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes23.dex */
public class AObserverS236S0100000_2 implements Observer {
    public final int $t;
    public Object l0;

    public static final void onChanged$10(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$26((InsertItemInfo) obj);
    }

    public static final void onChanged$11(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).onStallEnd((Boolean) obj);
    }

    public static final void onChanged$12(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$27((RemoveItemInfo) obj);
    }

    public static final void onChanged$13(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$28((Boolean) obj);
    }

    public static final void onChanged$17(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observePlayerEventHub$9((Boolean) obj);
    }

    public static final void onChanged$18(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$29((EndReason) obj);
    }

    public static final void onChanged$19(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$30((Integer) obj);
    }

    public static final void onChanged$20(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$31((IRoom) obj);
    }

    public static final void onChanged$21(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observePlayerEventHub$11((Boolean) obj);
    }

    public static final void onChanged$22(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$16((String) obj);
    }

    public static final void onChanged$23(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observePlayerEventHub$12((Boolean) obj);
    }

    public static final void onChanged$24(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$17((Boolean) obj);
    }

    public static final void onChanged$25(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observePlayerEventHub$13((Boolean) obj);
    }

    public static final void onChanged$26(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$18((EnterRoomErrorResult) obj);
    }

    public static final void onChanged$27(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeHideInteractionEventHub$33((Boolean) obj);
    }

    public static final void onChanged$28(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$19((IRoom) obj);
    }

    public static final void onChanged$29(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$20((EnterRoomInfoResult) obj);
    }

    public static final void onChanged$30(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$21((Boolean) obj);
    }

    public static final void onChanged$31(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$22((Boolean) obj);
    }

    public static final void onChanged$32(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).removeEndLive((KVData) obj);
    }

    public static final void onChanged$33(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) throws JSONException {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$23((Boolean) obj);
    }

    public static final void onChanged$4(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) throws JSONException {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$24((Boolean) obj);
    }

    public static final void onChanged$5(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$15((Boolean) obj);
    }

    public static final void onChanged$6(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$configueMuteBtn$95((Boolean) obj);
    }

    public static final void onChanged$7(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).onSeiUpdate((String) obj);
    }

    public static final void onChanged$8(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).lambda$observeZygoteEventHub$25((Boolean) obj);
    }

    public static final void onChanged$9(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((LivePlayFragment) aObserverS236S0100000_2.l0).onStallStart((Boolean) obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onChanged$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onChanged$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onChanged$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onChanged$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onChanged$47(this, obj);
                break;
            case 48:
                onChanged$48(this, obj);
                break;
            case 49:
                onChanged$49(this, obj);
                break;
            case 50:
                onChanged$50(this, obj);
                break;
            case 51:
                onChanged$51(this, obj);
                break;
            case 52:
                onChanged$52(this, obj);
                break;
        }
    }

    public static final void onChanged$41(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((C1114804Hn) aObserverS236S0100000_2.l0).LJIJJ();
    }

    public AObserverS236S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$16(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        C907970Zcu c907970Zcu = ((C1120504Js) ((C1115704Hw) aObserverS236S0100000_2.l0).a).LIZJ;
        if (c907970Zcu != null) {
            c907970Zcu.LJI();
        }
    }

    public static final void onChanged$40(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        InterfaceC1117404In interfaceC1117404In;
        C04IW c04iw = (C04IW) aObserverS236S0100000_2.l0;
        String str = (String) obj;
        if (str != null && (interfaceC1117404In = c04iw.LJII) != null) {
            interfaceC1117404In.Cg(str);
        }
    }

    public static final void onChanged$49(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((C04KI) ((C1116204Ib) aObserverS236S0100000_2.l0).LIZ(C04KI.class)).tryShowLoading();
    }

    public static final void onChanged$50(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        ((C04KI) ((C1116204Ib) aObserverS236S0100000_2.l0).LIZ(C04KI.class)).hideLoading();
    }

    public static final void onChanged$51(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        C1115204Hr c1115204Hr = (C1115204Hr) aObserverS236S0100000_2.l0;
        Disposable disposable = c1115204Hr.i;
        if (disposable != null) {
            disposable.dispose();
            c1115204Hr.i = null;
        }
    }

    public static final void onChanged$0(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        C1116204Ib c1116204Ib = (C1116204Ib) aObserverS236S0100000_2.l0;
        if (((Boolean) obj).booleanValue() && (C04IU.LJII(c1116204Ib) instanceof InterfaceC1128304Ms)) {
            ((InterfaceC1128304Ms) C04IU.LJII(c1116204Ib)).Hc();
        }
    }

    public static final void onChanged$2(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        C1115504Hu c1115504Hu = (C1115504Hu) aObserverS236S0100000_2.l0;
        RemoveItemInfo removeItemInfo = (RemoveItemInfo) obj;
        if (removeItemInfo != null) {
            InterfaceC1117404In interfaceC1117404In = c1115504Hu.f.LJII;
            if (interfaceC1117404In != null) {
                interfaceC1117404In.Bi(removeItemInfo.getFeedItem());
                return;
            }
            return;
        }
        c1115504Hu.getClass();
    }

    public static final void onChanged$34(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        if (((Number) obj).intValue() == 0) {
            StatusBarUtil.LJ((FragmentActivity) aObserverS236S0100000_2.l0, !TiktokSkinHelper.isNightMode());
        }
    }

    public static final void onChanged$35(AObserverS236S0100000_2 aObserverS236S0100000_2, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = (ImageView) ((AggregatedCoverPresenter) aObserverS236S0100000_2.l0).LJIIIZ.getValue();
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public static final void onChanged$36(AObserverS236S0100000_2 aObserverS236S0100000_2, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = (ImageView) ((AggregatedCoverPresenter) aObserverS236S0100000_2.l0).LJIIIZ.getValue();
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public static final void onChanged$37(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BottomEpisodePanelV2 bottomEpisodePanelV2 = (BottomEpisodePanelV2) aObserverS236S0100000_2.l0;
        FragmentManager supportFragmentManager = bottomEpisodePanelV2.requireActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        bottomEpisodePanelV2.xV(supportFragmentManager, it);
    }

    public static final void onChanged$38(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((PlayletOutDescCardPresenter) aObserverS236S0100000_2.l0).V("feed_playlet_card_show");
        }
    }

    public static final void onChanged$42(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        C04ZS c04zs;
        C1114704Hm c1114704Hm = (C1114704Hm) aObserverS236S0100000_2.l0;
        c1114704Hm.getClass();
        if (Boolean.TRUE.equals(obj) && (c04zs = ((C04IW) c1114704Hm.a).LJIILIIL) != null) {
            c04zs.Zk1();
        }
    }

    public static final void onChanged$44(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        EnterRoomInfoResult enterRoomInfoResult = (EnterRoomInfoResult) obj;
        C04QX c04qx = ((C1121804Kf) ((C1114804Hn) aObserverS236S0100000_2.l0).a).LIZJ;
        if (c04qx instanceof C04QX) {
            c04qx.onUpdateEnterRoomInfo(enterRoomInfoResult);
        }
    }

    public static final void onChanged$45(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        C1114804Hn c1114804Hn = (C1114804Hn) aObserverS236S0100000_2.l0;
        IRoom iRoom = (IRoom) obj;
        if (iRoom != null) {
            c1114804Hn.p.LIZ(new C1122304Kk((Room) iRoom));
        } else {
            c1114804Hn.getClass();
        }
    }

    public static final void onChanged$46(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        EnterRoomInfoResult enterRoomInfoResult = (EnterRoomInfoResult) obj;
        C04QX c04qx = ((C1121804Kf) ((C1114804Hn) aObserverS236S0100000_2.l0).a).LIZJ;
        if (c04qx instanceof C04QX) {
            c04qx.onUpdateEnterRoomInfo(enterRoomInfoResult);
        }
    }

    public static final void onChanged$47(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        C1114804Hn c1114804Hn = (C1114804Hn) aObserverS236S0100000_2.l0;
        IRoom iRoom = (IRoom) obj;
        if (iRoom != null) {
            c1114804Hn.p.LIZ(new C1122304Kk((Room) iRoom));
        } else {
            c1114804Hn.getClass();
        }
    }

    public static final void onChanged$48(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        C1114804Hn c1114804Hn = (C1114804Hn) aObserverS236S0100000_2.l0;
        c1114804Hn.getClass();
        if (((Boolean) obj).booleanValue()) {
            c1114804Hn.e.LIZLLL();
        }
    }

    public static final void onChanged$1(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        C1115504Hu c1115504Hu = (C1115504Hu) aObserverS236S0100000_2.l0;
        InsertItemInfo insertItemInfo = (InsertItemInfo) obj;
        if (insertItemInfo != null) {
            InterfaceC1117404In interfaceC1117404In = c1115504Hu.f.LJII;
            if (interfaceC1117404In != null) {
                interfaceC1117404In.JM(insertItemInfo.getFeedItem(), insertItemInfo.getRoom(), insertItemInfo.getRomArgs(), insertItemInfo.getIndexRoomId());
                return;
            }
            return;
        }
        c1115504Hu.getClass();
    }

    public static final void onChanged$14(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        C1115704Hw c1115704Hw = (C1115704Hw) aObserverS236S0100000_2.l0;
        Boolean bool = (Boolean) obj;
        if (((C1120504Js) c1115704Hw.a).LIZJ != null) {
            if (bool.booleanValue()) {
                ((C1120504Js) c1115704Hw.a).LIZJ.LJFF();
            } else {
                ((C1120504Js) c1115704Hw.a).LIZJ.LJ();
            }
        }
    }

    public static final void onChanged$3(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        C1116204Ib c1116204Ib = (C1116204Ib) aObserverS236S0100000_2.l0;
        KVData kVData = (KVData) obj;
        if (((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage().getRealAction().g7() != null) {
            ((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage().getRealAction().g7().LIZLLL(((Boolean) kVData.getData()).booleanValue());
        }
    }

    public static final void onChanged$39(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        String str = (String) obj;
        MessageStreamManager value = C04IU.LIZLLL(((C1116004Hz) aObserverS236S0100000_2.l0).d).Sm1().getValue();
        if (value != null) {
            C1563305xU.LIZ(str, new C04L9(value));
        }
    }

    public static final void onChanged$52(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        C1116204Ib c1116204Ib = (C1116204Ib) aObserverS236S0100000_2.l0;
        if (((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage().getRealAction().f7() != null) {
            ((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage().getRealAction().f7().exitRoom();
        }
    }

    public static final void onChanged$15(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        C907970Zcu c907970Zcu;
        C1115704Hw c1115704Hw = (C1115704Hw) aObserverS236S0100000_2.l0;
        Boolean bool = (Boolean) obj;
        c1115704Hw.getClass();
        if (bool.booleanValue() && (c907970Zcu = ((C1120504Js) c1115704Hw.a).LIZJ) != null && !c907970Zcu.LIZIZ) {
            c907970Zcu.LJ();
        }
        if (((C1120504Js) c1115704Hw.a).LIZLLL != null) {
            if (bool.booleanValue()) {
                ((C1120504Js) c1115704Hw.a).LIZLLL.LJI();
            } else {
                ((C1120504Js) c1115704Hw.a).LIZLLL.LJFF();
            }
        }
        if (((C1120504Js) c1115704Hw.a).LJ != null) {
            if (bool.booleanValue()) {
                ((C1120504Js) c1115704Hw.a).LJ.LIZ();
            } else {
                ((C1120504Js) c1115704Hw.a).LJ.LIZIZ(0L);
            }
        }
    }

    public static final void onChanged$43(AObserverS236S0100000_2 aObserverS236S0100000_2, Object obj) {
        C1116204Ib c1116204Ib = (C1116204Ib) aObserverS236S0100000_2.l0;
        EndReason endReason = (EndReason) obj;
        if (endReason != null) {
            c1116204Ib.LIZ(InterfaceC1116404Id.class);
            if (((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage() != null && ((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage().getRealAction() != null && ((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage().getRealAction().g7() != null) {
                ((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage().getRealAction().g7().LJIILJJIL(c1116204Ib.LIZJ.longValue(), endReason);
            }
        }
    }
}
