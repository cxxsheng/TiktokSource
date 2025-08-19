package Y;

import X.AbstractC212611182c;
import X.C0B2H;
import X.C0C5J;
import X.C1161304Zk;
import X.C12M5;
import X.C1472505iq;
import X.C1478810oTc;
import X.C1530205s9;
import X.C2359291HGy;
import X.C271440Adf;
import X.C271670Ae2;
import X.C271800AeF;
import X.C271890AeO;
import X.C273850AhY;
import X.C274450AiW;
import X.C274520Aid;
import X.C274530Aie;
import X.C274780Aj3;
import X.C275330Ajw;
import X.C275900Akr;
import X.C275910Aks;
import X.C275920Akt;
import X.C275940Akv;
import X.C285890B2i;
import X.C286130B3g;
import X.C286220B3p;
import X.C304720BqF;
import X.C304780BqL;
import X.C309570By4;
import X.C310170Bz2;
import android.content.Context;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWindow;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.ForbidScrollEvent;
import com.bytedance.android.livesdk.chatroom.ui.AnchorFastMatchGuideDialog;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.ReportPkParamLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BlockTouchUpdateEvent;
import com.bytedance.android.livesdkapi.eventbus.VSCameraChangeEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes52.dex */
public class AConsumerS272S0200000_6 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                accept$15(this, obj);
                break;
            case 16:
                accept$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                accept$17(this, obj);
                break;
            case 18:
                accept$18(this, obj);
                break;
            case 19:
                accept$19(this, obj);
                break;
            case 20:
                accept$20(this, obj);
                break;
            case 21:
                accept$21(this, obj);
                break;
        }
    }

    public static final void accept$10(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        ((C271800AeF) aConsumerS272S0200000_6.l1).onSaveBackRoomInfoEvent((C1161304Zk) aConsumerS272S0200000_6.l0, (C273850AhY) obj);
    }

    public static final void accept$14(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        ((C274450AiW) aConsumerS272S0200000_6.l1).onVSJumpCameraEvent((C1161304Zk) aConsumerS272S0200000_6.l0, (VSCameraChangeEvent) obj);
    }

    public static final void accept$16(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        ((C274520Aid) aConsumerS272S0200000_6.l1).onFirstLinkUserUpdateEvent((C1161304Zk) aConsumerS272S0200000_6.l0, (C274530Aie) obj);
    }

    public static final void accept$18(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        ((C275900Akr) aConsumerS272S0200000_6.l1).onCallDuringLiveEvent((C1161304Zk) aConsumerS272S0200000_6.l0, (C275940Akv) obj);
    }

    public static final void accept$19(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        ((C275900Akr) aConsumerS272S0200000_6.l1).onCloseLiveRoomEvent((C1161304Zk) aConsumerS272S0200000_6.l0, (C275910Aks) obj);
    }

    public static final void accept$20(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        ((C275900Akr) aConsumerS272S0200000_6.l1).onDisableScrollEvent((C1161304Zk) aConsumerS272S0200000_6.l0, (ForbidScrollEvent) obj);
    }

    public static final void accept$21(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        ((C275900Akr) aConsumerS272S0200000_6.l1).onShowLongPressGuideEvent((C271890AeO) aConsumerS272S0200000_6.l0, (C275920Akt) obj);
    }

    public static final void accept$4(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        C309570By4 c309570By4 = (C309570By4) aConsumerS272S0200000_6.l0;
        c309570By4.LJJI((InteractAudienceGuestWindow) aConsumerS272S0200000_6.l1);
        c309570By4.LIZLLL(true);
    }

    public static final void accept$7(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        ((C271800AeF) aConsumerS272S0200000_6.l1).onBlockTouchUpdateEvent((BlockTouchUpdateEvent) obj, (C1161304Zk) aConsumerS272S0200000_6.l0);
    }

    public static final void accept$8(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        ((C271800AeF) aConsumerS272S0200000_6.l1).onEvent((C271890AeO) aConsumerS272S0200000_6.l0, (ClearScreenEvent) obj);
    }

    public static final void accept$9(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        ((C271800AeF) aConsumerS272S0200000_6.l1).onMediaEvent((C271890AeO) aConsumerS272S0200000_6.l0, (C1530205s9) obj);
    }

    public static final void accept$12(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        C286130B3g c286130B3g = (C286130B3g) aConsumerS272S0200000_6.l0;
        Room room = (Room) aConsumerS272S0200000_6.l1;
        C286220B3p c286220B3p = (C286220B3p) obj;
        if (c286130B3g.S && c286220B3p.LIZ != room.getId()) {
            c286130B3g.w2(false);
        }
    }

    public static final void accept$3(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        C304780BqL c304780BqL = (C304780BqL) aConsumerS272S0200000_6.l0;
        HashMap<String, String> map = (HashMap) aConsumerS272S0200000_6.l1;
        Disposable disposable = c304780BqL.f1423m;
        if (disposable != null) {
            disposable.dispose();
        }
        c304780BqL.wh(map);
    }

    public static final void accept$0(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        C310170Bz2 c310170Bz2 = (C310170Bz2) aConsumerS272S0200000_6.l0;
        List<?> list = (List) aConsumerS272S0200000_6.l1;
        DiffUtil.DiffResult diffResult = (DiffUtil.DiffResult) obj;
        c310170Bz2.a = list;
        try {
            diffResult.dispatchUpdatesTo(c310170Bz2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ada.liv403", "lam25ite1", "java/lang/Exception", ProfileManager.VERSION);
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            StackTraceElement[] stackTrace = e.getStackTrace();
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LJIILJJIL(stackTrace, 6);
        }
        ((ArrayList) c310170Bz2.c).clear();
        ((ArrayList) c310170Bz2.c).addAll(list);
    }

    public static final void accept$1(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        C304780BqL c304780BqL = (C304780BqL) aConsumerS272S0200000_6.l0;
        HashMap<String, String> map = (HashMap) aConsumerS272S0200000_6.l1;
        Disposable disposable = c304780BqL.k;
        if (disposable != null && !disposable.isDisposed()) {
            c304780BqL.k.dispose();
        }
        LiveDialog liveDialog = c304780BqL.i;
        if (liveDialog != null && !liveDialog.isShowing()) {
            c304780BqL.wh(map);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchEndingBlockingStrategyTimeout: ");
        sb.append(C304720BqF.LIZ.getValue());
        ALogger.e("LiveBroadcastFragment", StringBuilderCache.release(sb));
    }

    public static final void accept$15(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        C0B2H c0b2h = (C0B2H) aConsumerS272S0200000_6.l0;
        c0b2h.d.LJI(c0b2h.e, String.valueOf(((Room) aConsumerS272S0200000_6.l1).getId()));
        if (((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).isEnablePersonalRecommend()) {
            C1478810oTc.LIZ(c0b2h.itemView.getContext(), R.string.__res_0x7f1196b0);
        } else {
            C1478810oTc.LIZ(c0b2h.itemView.getContext(), R.string.__res_0x7f1196b1);
        }
    }

    public static final void accept$2(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        C304780BqL c304780BqL = (C304780BqL) aConsumerS272S0200000_6.l0;
        HashMap<String, String> map = (HashMap) aConsumerS272S0200000_6.l1;
        Disposable disposable = c304780BqL.j;
        if (disposable != null && !disposable.isDisposed()) {
            c304780BqL.j.dispose();
        }
        AnchorFastMatchGuideDialog anchorFastMatchGuideDialog = c304780BqL.h;
        if (anchorFastMatchGuideDialog != null && !anchorFastMatchGuideDialog.isShowing()) {
            c304780BqL.wh(map);
        }
    }

    public static final void accept$5(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        String str;
        C0C5J c0c5j = (C0C5J) aConsumerS272S0200000_6.l0;
        WeakReference weakReference = (WeakReference) aConsumerS272S0200000_6.l1;
        C12M5 c12m5 = (C12M5) obj;
        if (c0c5j.j.isLiveTypeAudio()) {
            str = "radio_live_link";
        } else {
            str = "video_live_link";
        }
        SimpleDateFormat simpleDateFormat = C1472505iq.LIZ;
        C1472505iq.LIZIZ((Context) weakReference.get(), c12m5, R.string.__res_0x7f119be0, str);
    }

    public static final void accept$11(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        C271440Adf c271440Adf = (C271440Adf) aConsumerS272S0200000_6.l0;
        List list = (List) aConsumerS272S0200000_6.l1;
        Room room = (Room) obj;
        int nextItem = c271440Adf.v2.getNextItem();
        if (C275330Ajw.LIZ.getValue().LJI()) {
            if (nextItem < list.size()) {
                c271440Adf.P2.LJJIZ(room.getId());
                ((ArrayList) c271440Adf.V3.q).add(Long.valueOf(room.getId()));
                return;
            }
            return;
        }
        if (nextItem >= list.size() || room.getRoomId() == ((Room) list.get(nextItem)).getRoomId()) {
            return;
        }
        c271440Adf.P2.LJJIZ(room.getId());
        ((ArrayList) c271440Adf.V3.q).add(Long.valueOf(room.getId()));
    }

    public static final void accept$17(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        C271670Ae2 c271670Ae2 = (C271670Ae2) aConsumerS272S0200000_6.l0;
        List list = (List) aConsumerS272S0200000_6.l1;
        Room room = (Room) obj;
        int nextItem = c271670Ae2.LJ.getNextItem();
        if (nextItem < list.size() && room.getRoomId() != ((Room) list.get(nextItem)).getRoomId()) {
            c271670Ae2.LIZJ.LJJIZ(room.getId());
            ((ArrayList) c271670Ae2.LIZLLL.q).add(Long.valueOf(room.getId()));
        }
    }

    public static final void accept$6(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        C271440Adf c271440Adf = (C271440Adf) aConsumerS272S0200000_6.l0;
        List list = (List) aConsumerS272S0200000_6.l1;
        Room room = (Room) obj;
        if (c271440Adf.I.longValue() == 0) {
            c271440Adf.I = Long.valueOf(System.currentTimeMillis() - c271440Adf.H.longValue());
        }
        int nextItem = c271440Adf.v2.getNextItem();
        if (C275330Ajw.LIZ.getValue().LJI()) {
            c271440Adf.P2.LJJIZ(room.getId());
            c271440Adf.G++;
            ((ArrayList) c271440Adf.V3.q).add(Long.valueOf(room.getId()));
            return;
        }
        if (room.getId() == ((Room) list.get(nextItem)).getId()) {
            return;
        }
        c271440Adf.P2.LJJIZ(room.getId());
        c271440Adf.G++;
        ((ArrayList) c271440Adf.V3.q).add(Long.valueOf(room.getId()));
    }

    public static final void accept$13(AConsumerS272S0200000_6 aConsumerS272S0200000_6, Object obj) {
        C286130B3g c286130B3g = (C286130B3g) aConsumerS272S0200000_6.l0;
        Room room = (Room) aConsumerS272S0200000_6.l1;
        c286130B3g.getClass();
        RxBus rxBusLIZJ = RxBus.LIZJ();
        room.getRoomId();
        rxBusLIZJ.LIZ(new C285890B2i(c286130B3g.I, c286130B3g.getAdapterPosition()));
        c286130B3g.d.LJI(c286130B3g.e, String.valueOf(room.getId()));
        if (((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).isEnablePersonalRecommend()) {
            C1478810oTc.LIZ(c286130B3g.itemView.getContext(), R.string.__res_0x7f1196ae);
        } else {
            C1478810oTc.LIZ(c286130B3g.itemView.getContext(), R.string.__res_0x7f1196af);
        }
        if (c286130B3g.p != null) {
            C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            String strK2 = c286130B3g.k2();
            String strZ2 = c286130B3g.z2();
            HashMap map = new HashMap();
            map.put("enter_from_merge", strK2);
            map.put("enter_method", strZ2);
            map.put("action_type", "click");
            map.put("request_page", "long_press");
            map.put("event_page", "live_cover");
            map.put("to_user_id", String.valueOf(c286130B3g.p.getOwnerUserIdString()));
            map.putAll(c286130B3g.A2());
            map.put("room_id", String.valueOf(c286130B3g.p.getRoomId()));
            map.put("anchor_id", String.valueOf(c286130B3g.p.getOwnerUserIdString()));
            map.put("request_id", c286130B3g.p.getRequestId());
            C2359291HGy.LIZLLL().sendLog("livesdk_dislike", map, C274780Aj3.class, Room.class, LiveAdLog.inst(), ReportPkParamLog.generateFromCompat(((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiDataHolderExternal().d0()));
        }
    }

    public AConsumerS272S0200000_6(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
