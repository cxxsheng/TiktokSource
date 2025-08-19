package X;

import Y.AConsumerS272S0200000_6;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.recharge.IRechargeServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.ForbidScrollEvent;
import com.bytedance.android.livesdk.dislike.LongPressGuideHelper;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Akr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275900Akr extends C04Q7<C271670Ae2> {
    @Override // X.C04Q5
    public final /* bridge */ /* synthetic */ LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk c1161304Zk) {
        c1161304Zk.LIZ(InterfaceC272730Afk.class);
        C271890AeO c271890AeO = (C271890AeO) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_container_data");
        ((C04JT) c1161304Zk.LIZ(C04JT.class)).registerRxBus(C275940Akv.class, new AConsumerS272S0200000_6(c1161304Zk, this, 18));
        ((C04JT) c1161304Zk.LIZ(C04JT.class)).registerRxBus(C275910Aks.class, new AConsumerS272S0200000_6(c1161304Zk, this, 19));
        ((C04JT) c1161304Zk.LIZ(C04JT.class)).registerRxBus(ForbidScrollEvent.class, new AConsumerS272S0200000_6(c1161304Zk, this, 20));
        ((C04JT) c1161304Zk.LIZ(C04JT.class)).registerRxBus(C275920Akt.class, new AConsumerS272S0200000_6(c271890AeO, this, 21));
        return null;
    }

    public void onDisableScrollEvent(C1161304Zk c1161304Zk, ForbidScrollEvent forbidScrollEvent) {
        LiveVerticalViewPager liveVerticalViewPager = ((C271670Ae2) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data")).LJ;
        if (liveVerticalViewPager != null) {
            liveVerticalViewPager.requestDisallowInterceptTouchEvent(true);
        }
    }

    public void onCallDuringLiveEvent(C1161304Zk c1161304Zk, C275940Akv c275940Akv) {
        Activity activity = c1161304Zk.LJIIJJI;
        if (activity != null && c275940Akv != null && c275940Akv.LIZ != null) {
            activity.finish();
            if (ServiceManager.getService(IRechargeServiceExternal.class) != null) {
                ((C1407960mdL) ((IRechargeServiceExternal) ServiceManager.getService(IRechargeServiceExternal.class)).getCJExternalService()).LIZ();
            }
            c275940Akv.LIZ.invoke();
        }
    }

    public void onShowLongPressGuideEvent(C271890AeO c271890AeO, C275920Akt c275920Akt) {
        if (!C275930Aku.LIZ.getValue().booleanValue()) {
            return;
        }
        boolean zLIZJ = LongPressGuideHelper.LIZJ(c275920Akt.LIZ, c271890AeO.LJIIIZ, c275920Akt.LIZIZ, null, c275920Akt.LIZJ);
        Function1<? super Boolean, Unit> function1 = c275920Akt.LIZLLL;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zLIZJ));
        }
    }

    public void onCloseLiveRoomEvent(C1161304Zk c1161304Zk, C275910Aks c275910Aks) {
        if (c1161304Zk.LJIIJJI != null && c275910Aks != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCloseLiveRoomEvent. source=");
            sb.append(c275910Aks.LIZ);
            ALogger.i("RxbusRegisterBusiness", StringBuilderCache.release(sb));
            Function1<Context, Unit> function1 = c275910Aks.LIZIZ;
            if (function1 != null) {
                function1.invoke(c1161304Zk.LJIIJJI);
            }
            c1161304Zk.LJIIJJI.finish();
            Function1<Context, Unit> function12 = c275910Aks.LIZJ;
            if (function12 != null) {
                function12.invoke(c1161304Zk.LJIIJJI);
            }
            if (ServiceManager.getService(IRechargeServiceExternal.class) != null) {
                ((C1407960mdL) ((IRechargeServiceExternal) ServiceManager.getService(IRechargeServiceExternal.class)).getCJExternalService()).LIZ();
            }
            C187O.LIZJ().LIZIZ();
        }
    }
}
