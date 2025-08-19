package com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter;

import X.AbstractC1614850s12;
import X.AbstractC1614940s1B;
import X.C1614740s0r;
import X.C1684706by;
import X.C1689206ch;
import X.C1922007Xz;
import X.C1GQ6;
import X.C2035107rO;
import X.C267420ATh;
import X.C313670CBe;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC267430ATi;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.browser.jsbridge.event.RoomBannerBarEvent;
import com.bytedance.android.livesdk.chatroom.event.VisibilityChangeEvent;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureLatest;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TopRightBannerPresenter extends AbstractC1614850s12 {
    public C1614740s0r LJ;
    public final String LJFF;
    public IRoom LJI;
    public boolean LJII;
    public final InterfaceC267430ATi LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final AObjectS169S0100000_32 LJIILIIL;

    public final void LJI() {
        this.LIZIZ.clear();
        this.LIZLLL = null;
        this.LIZJ = null;
        AbstractC1614940s1B abstractC1614940s1B = (AbstractC1614940s1B) this.LJIIIZ.getValue();
        abstractC1614940s1B.LIZ = null;
        abstractC1614940s1B.LIZIZ = null;
        abstractC1614940s1B.LIZJ = null;
        AbstractC1614940s1B abstractC1614940s1B2 = (AbstractC1614940s1B) this.LJIIJ.getValue();
        abstractC1614940s1B2.LIZ = null;
        abstractC1614940s1B2.LIZIZ = null;
        abstractC1614940s1B2.LIZJ = null;
        AbstractC1614940s1B abstractC1614940s1B3 = (AbstractC1614940s1B) this.LJIIJJI.getValue();
        abstractC1614940s1B3.LIZ = null;
        abstractC1614940s1B3.LIZIZ = null;
        abstractC1614940s1B3.LIZJ = null;
        this.LJ = null;
    }

    public final boolean LJFF() {
        boolean zBooleanValue;
        DataCenter dataCenter;
        Integer num;
        InterfaceC1591810rPs interfaceC1591810rPsLJFF;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomAuthStatus roomAuthStatus;
        Boolean bool;
        DataCenter dataCenter2 = this.LIZLLL;
        if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_predictor_banner_can_show", (String) Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (zBooleanValue && (dataCenter = this.LIZLLL) != null && (num = (Integer) dataCenter.get("data_activity_banner_number", (String) 0)) != null && num.intValue() > 0 && (interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, null)) != null && (room = interfaceC1591810rPsLJFF.getRoom()) != null && (value = room.getValue()) != null && (roomAuthStatus = value.getRoomAuthStatus()) != null && roomAuthStatus.enableBanner()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0s0r] */
    public final void LJ() {
        boolean zBooleanValue;
        InterfaceC1702406ep<DelegateWidgetLoadTaskScheduler> interfaceC1702406epLb;
        Boolean bool;
        DataCenter dataCenter = this.LIZLLL;
        IRoom iRoom = null;
        if (dataCenter != null) {
            iRoom = (IRoom) dataCenter.get("data_room", (String) null);
        }
        this.LJI = iRoom;
        DataCenter dataCenter2 = this.LIZLLL;
        if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LJII = zBooleanValue;
        new C267420ATh(this.LJI).attachView(this.LJIIIIZZ);
        LIZLLL(RoomBannerBarEvent.class, new ALambdaS916S0100000_32(this, 192));
        LIZLLL(C2035107rO.class, new ALambdaS916S0100000_32(this, 193));
        FlowableOnBackpressureLatest flowableOnBackpressureLatestLJJI = C1684706by.LIZ().currentUserStateChange().LJJI();
        final AFLambdaS388S0000000_30 aFLambdaS388S0000000_30 = AFLambdaS388S0000000_30.get$arr$(282);
        this.LIZIZ.add(flowableOnBackpressureLatestLJJI.LJIILJJIL(new Predicate(aFLambdaS388S0000000_30) { // from class: X.0s11
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS388S0000000_30, "function");
                this.a = aFLambdaS388S0000000_30;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).LJJIJ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 194), 130)));
        DataCenter dataCenter3 = this.LIZLLL;
        if (dataCenter3 != null) {
            dataCenter3.observe("data_pre_show_keyboard", this.LJIILIIL);
            dataCenter3.observe("data_keyboard_status", this.LJIILIIL);
            dataCenter3.observe("cmd_send_H5_roomStatusChange", this.LJIILIIL);
            dataCenter3.observe("data_predictor_banner_can_show", this.LJIILIIL);
        }
        this.LJ = new C1GQ6() { // from class: X.0s0r
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LIZIZ(true);
            }
        };
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null && (interfaceC1702406epLb = interfaceC1591810rPsLJ.Lb()) != null) {
            interfaceC1702406epLb.LIZ(new ALambdaS916S0100000_32(this, 195));
        }
    }

    public final void LJIIIZ(boolean z) {
        DataCenter dataCenter = this.LIZLLL;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_activity_top_right_banner_show", new VisibilityChangeEvent(1, z));
        }
    }

    public final boolean LJII(String str) {
        String queryParameter;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            queryParameter = Uri.parse(str).getQueryParameter(this.LJFF);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.act.ban.pre.top33", "neesrel2", "java/lang/Exception", ProfileManager.VERSION);
            queryParameter = "";
        }
        return TextUtils.equals(queryParameter, ProfileManager.VERSION);
    }

    public final void LJIIIIZZ(BannerInRoomCollection.BannerInfo bannerInfo) {
        int size;
        List<IBannerInRoom> bannerList;
        Integer numValueOf;
        List<IBannerInRoom> bannerList2;
        LJIIIZ(true);
        DataCenter dataCenter = this.LIZLLL;
        if (dataCenter != null) {
            if (bannerInfo != null && (bannerList2 = bannerInfo.getBannerList()) != null) {
                numValueOf = Integer.valueOf(bannerList2.size());
            } else {
                numValueOf = null;
            }
            dataCenter.lambda$put$1("data_activity_banner_number", numValueOf);
        }
        DataCenter dataCenter2 = this.LIZLLL;
        if (bannerInfo != null && (bannerList = bannerInfo.getBannerList()) != null) {
            size = bannerList.size();
        } else {
            size = 0;
        }
        C1922007Xz.LIZ(size, dataCenter2);
    }

    public TopRightBannerPresenter(InterfaceC267430ATi view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJFF = "is_enable_banner_reload";
        this.LJIIIIZZ = view;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(66));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(69));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(67));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(68));
        this.LJIILIIL = new AObjectS169S0100000_32(this, 8);
    }
}
