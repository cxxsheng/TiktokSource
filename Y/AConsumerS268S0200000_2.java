package Y;

import X.AbstractC1612110rwc;
import X.C04I8;
import X.C04IW;
import X.C04O3;
import X.C04OM;
import X.C04S5;
import X.C1114804Hn;
import X.C1115204Hr;
import X.C1115504Hu;
import X.C1115604Hv;
import X.C1115704Hw;
import X.C1116204Ib;
import X.C1116504Ie;
import X.C1120504Js;
import X.C1218310hhS;
import X.C1641006Nx;
import X.C282730Avs;
import X.C941030aUE;
import X.InterfaceC1162304Zu;
import android.app.Activity;
import android.content.DialogInterface;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.broadcast.dialog.PreviewCommonBlockDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.log.ContentDurationLogger;
import com.bytedance.android.livesdk.skin.SkinPreloader;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class AConsumerS268S0200000_2 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void accept$10(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$handleDislikeAweme$86((Room) aConsumerS268S0200000_2.l1, (Throwable) obj);
    }

    public static final void accept$11(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$onStallStart$14((IStrategyService) aConsumerS268S0200000_2.l1, (Long) obj);
    }

    public static final void accept$12(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$handleDislikeAweme$87((Room) aConsumerS268S0200000_2.l1, (C941030aUE) obj);
    }

    public static final void accept$13(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$handleDislikeAweme$88((Room) aConsumerS268S0200000_2.l1, (Throwable) obj);
    }

    public static final void accept$15(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$handleDislikeAweme$79((Room) aConsumerS268S0200000_2.l1, (C941030aUE) obj);
    }

    public static final void accept$16(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$handleDislikeSaaS$77((LiveEvent) aConsumerS268S0200000_2.l1, (C941030aUE) obj);
    }

    public static final void accept$17(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$handleDislikeAweme$91((Room) aConsumerS268S0200000_2.l1, (C941030aUE) obj);
    }

    public static final void accept$18(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$handleDislikeAweme$92((Room) aConsumerS268S0200000_2.l1, (Throwable) obj);
    }

    public static final void accept$19(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$handleDislikeAweme$93((Room) aConsumerS268S0200000_2.l1, (C941030aUE) obj);
    }

    public static final void accept$2(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$handleDislikeAweme$94((Room) aConsumerS268S0200000_2.l1, (Throwable) obj);
    }

    public static final void accept$3(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$compateCastScreenStatusBar$56((C1641006Nx) aConsumerS268S0200000_2.l1, (Boolean) obj);
    }

    public static final void accept$4(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$handleDislikeAweme$80((Room) aConsumerS268S0200000_2.l1, (Throwable) obj);
    }

    public static final void accept$6(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$handleDislikeAweme$83((Room) aConsumerS268S0200000_2.l1, (C941030aUE) obj);
    }

    public static final void accept$7(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$handleDislikeAweme$84((Room) aConsumerS268S0200000_2.l1, (Throwable) obj);
    }

    public static final void accept$8(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$handleDislikeAweme$85((Room) aConsumerS268S0200000_2.l1, (C941030aUE) obj);
    }

    public static final void accept$9(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ((LivePlayFragment) aConsumerS268S0200000_2.l0).lambda$handleSkinInfo$69((Room) aConsumerS268S0200000_2.l1, (String) obj);
    }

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
            case MotionEventCompat.AXIS_GAS /* 22 */:
                accept$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                accept$23(this, obj);
                break;
            case 24:
                accept$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                accept$25(this, obj);
                break;
        }
    }

    public AConsumerS268S0200000_2(AbstractC1612110rwc abstractC1612110rwc, int i) {
        this.$t = i;
        this.l0 = abstractC1612110rwc;
        this.l1 = null;
    }

    public static final void accept$1(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        C1218310hhS.LIZ((TextView) aConsumerS268S0200000_2.l0);
        PreviewCommonBlockDialog previewCommonBlockDialog = (PreviewCommonBlockDialog) aConsumerS268S0200000_2.l1;
        DialogInterface.OnClickListener onClickListener = previewCommonBlockDialog.mParameter.LJIILJJIL;
        if (onClickListener != null) {
            onClickListener.onClick(previewCommonBlockDialog, 2);
        }
    }

    public static final void accept$22(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        C04I8 c04i8 = (C04I8) aConsumerS268S0200000_2.l0;
        C1116204Ib c1116204Ib = (C1116204Ib) aConsumerS268S0200000_2.l1;
        c04i8.getClass();
        C04I8.LJIILL(c1116204Ib, ((C04O3) obj).LIZ);
    }

    public static final void accept$24(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        C1115604Hv c1115604Hv = (C1115604Hv) aConsumerS268S0200000_2.l0;
        C1116204Ib c1116204Ib = (C1116204Ib) aConsumerS268S0200000_2.l1;
        c1115604Hv.getClass();
        C1115604Hv.LJIIZILJ(c1116204Ib, ((C04O3) obj).LIZ);
    }

    public static final void accept$0(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        RoomSession roomSession;
        LiveZygoteEventHub liveZygoteEventHub;
        NextLiveData<Boolean> nextLiveData;
        C1115504Hu c1115504Hu = (C1115504Hu) aConsumerS268S0200000_2.l0;
        C04IW c04iw = (C04IW) aConsumerS268S0200000_2.l1;
        c1115504Hu.getClass();
        if (C04OM.LIZ() && (roomSession = c04iw.LIZLLL) != null && (liveZygoteEventHub = roomSession.LJ) != null && (nextLiveData = liveZygoteEventHub.LJJIJIIJIL) != null) {
            nextLiveData.setValue(Boolean.TRUE);
        }
        c1115504Hu.d = System.currentTimeMillis();
    }

    public static final void accept$20(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        try {
            ((Function1) aConsumerS268S0200000_2.l0).invoke(obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.el.ba.BaseElement$customOnNext$1", "accept", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e(((AbstractC1612110rwc) aConsumerS268S0200000_2.l1).LJFF(), "[" + ((AbstractC1612110rwc) aConsumerS268S0200000_2.l1) + "] element invoke onNext() error", e);
        }
    }

    public static final void accept$21(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        Throwable th = (Throwable) obj;
        String strLJFF = ((AbstractC1612110rwc) aConsumerS268S0200000_2.l0).LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append((AbstractC1612110rwc) aConsumerS268S0200000_2.l0);
        sb.append("] Element事件订阅出错");
        ALogger.e(strLJFF, StringBuilderCache.release(sb), th);
        Function1 function1 = (Function1) aConsumerS268S0200000_2.l1;
        if (function1 != null) {
            Intrinsics.checkNotNull(th);
            function1.invoke(th);
        }
    }

    public static final void accept$23(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        C1114804Hn c1114804Hn = (C1114804Hn) aConsumerS268S0200000_2.l0;
        Room room = (Room) aConsumerS268S0200000_2.l1;
        c1114804Hn.getClass();
        HashMap map = new HashMap();
        map.putAll(room.activityRoomSkinInfo.horizontalImages);
        map.putAll(room.activityRoomSkinInfo.verticalImages);
        if (SkinPreloader.isImgDownload(map.values())) {
            c1114804Hn.b.LJIIZILJ.lambda$put$1("data_activity_skin_is_downloaded", Boolean.TRUE);
        }
    }

    public static final void accept$5(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        Activity activity;
        C04S5 c04s5 = (C04S5) obj;
        WeakReference weakReference = (WeakReference) aConsumerS268S0200000_2.l0;
        WeakReference weakReference2 = (WeakReference) aConsumerS268S0200000_2.l1;
        try {
            C282730Avs.LIZ(weakReference);
            if (Intrinsics.areEqual(c04s5.LIZIZ, Boolean.TRUE)) {
                Object obj2 = weakReference2.get();
                if ((obj2 instanceof Activity) && (activity = (Activity) obj2) != null) {
                    activity.finish();
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.dis10.LiveSingleDistributionController$enterLive$3", "accept", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void accept$14(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        ContentDurationLogger contentDurationLogger;
        boolean z;
        C1115704Hw c1115704Hw = (C1115704Hw) aConsumerS268S0200000_2.l0;
        RoomContext roomContext = (RoomContext) aConsumerS268S0200000_2.l1;
        Long l = (Long) obj;
        c1115704Hw.getClass();
        if (l.longValue() > 0 && (contentDurationLogger = ((C1120504Js) c1115704Hw.a).LJ) != null) {
            if (contentDurationLogger.LIZJ == 0) {
                z = true;
            } else {
                z = false;
            }
            boolean zEquals = l.equals(((InterfaceC1162304Zu) roomContext.f6247J.LIZ(roomContext, MiddlewareRoomContext.z8[27])).getValue());
            if (z && zEquals) {
                ((C1120504Js) c1115704Hw.a).LJ.LIZJ = l.longValue();
            } else {
                ((C1120504Js) c1115704Hw.a).LJ.LIZ();
                ((C1120504Js) c1115704Hw.a).LJ.LIZIZ(l.longValue());
            }
        }
    }

    public static final void accept$25(AConsumerS268S0200000_2 aConsumerS268S0200000_2, Object obj) {
        String string;
        C1115204Hr c1115204Hr = (C1115204Hr) aConsumerS268S0200000_2.l0;
        IStrategyService iStrategyService = (IStrategyService) aConsumerS268S0200000_2.l1;
        c1115204Hr.getClass();
        Map map = new HashMap();
        if (iStrategyService != null) {
            map = (Map) iStrategyService.getFactor("long_loading_info", (String) map, true, false).getValue();
        }
        String string2 = "";
        if (map.get("sdkkey") == null) {
            string = "";
        } else {
            string = map.get("sdkkey").toString();
        }
        if (map.get("mode") != null) {
            string2 = map.get("mode").toString();
        }
        if (ProfileManager.VERSION.equals(string2)) {
            ((C1116504Ie) c1115204Hr.a).LIZLLL.smoothSwitchResolution(string, 2, false);
        } else {
            ((C1116504Ie) c1115204Hr.a).LIZLLL.switchResolution(string);
        }
        c1115204Hr.j++;
        c1115204Hr.i.dispose();
    }

    public AConsumerS268S0200000_2(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
