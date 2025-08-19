package com.bytedance.android.livesdk.chatroom.tabliveguide;

import X.C0B21;
import X.C0B22;
import X.C0BE4;
import X.C1627510sLS;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C183P;
import X.C2359291HGy;
import X.C265040AKd;
import X.C276950AmY;
import X.C945080aal;
import X.InterfaceC1117404In;
import X.InterfaceC281350Ate;
import X.InterfaceC918970Zue;
import Y.AActionS572S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdkapi.depend.message.PaidLiveTypeModifyData;
import com.bytedance.android.livesdkapi.depend.message.PreviewUserBlockMessage;
import com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveTypeModifyMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS229S0300000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LiveInnerTabGuideManager extends C1627510sLS {
    public static final /* synthetic */ int q = 0;
    public InterfaceC1117404In b;
    public Disposable e;
    public boolean f;
    public FeedItem g;
    public boolean j;
    public boolean k;
    public boolean l;
    public IMessageManager n;
    public final CompositeDisposable o;
    public C0B22 p;
    public int c = -1;
    public int d = 6;
    public String h = "";
    public String i = "";

    /* renamed from: m, reason: collision with root package name */
    public final C265040AKd f6329m = new OnMessageListener() { // from class: X.0AKd
        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
        public final void onMessage(IMessage iMessage) {
            Room room;
            PaidLiveTypeModifyData paidLiveTypeModifyData;
            C2556109tE c2556109tE;
            Room room2;
            Long lValueOf = null;
            if (iMessage instanceof WebcastPaidLiveTypeModifyMessage) {
                FeedItem feedItem = this.a.g;
                if (feedItem != null && (room2 = feedItem.getRoom()) != null) {
                    lValueOf = Long.valueOf(room2.getId());
                }
                WebcastPaidLiveTypeModifyMessage webcastPaidLiveTypeModifyMessage = (WebcastPaidLiveTypeModifyMessage) iMessage;
                long roomId = webcastPaidLiveTypeModifyMessage.getRoomId();
                if (lValueOf != null && lValueOf.longValue() == roomId && (paidLiveTypeModifyData = webcastPaidLiveTypeModifyMessage.paidLiveModifyData) != null && (c2556109tE = paidLiveTypeModifyData.b) != null && c2556109tE.c == 101) {
                    this.a.dl1("主播已切换为会员直播，下滑可查看更多");
                    return;
                }
                return;
            }
            if (iMessage instanceof ControlMessage) {
                ControlMessage controlMessage = (ControlMessage) iMessage;
                if (controlMessage.getAction() == 3) {
                    this.a.dl1("当前直播关播，下滑可看更多");
                }
                if (controlMessage.getAction() != 4) {
                    return;
                }
                this.a.dl1("房间被封禁，下滑可查看更多");
                return;
            }
            if (!(iMessage instanceof PreviewUserBlockMessage)) {
                return;
            }
            FeedItem feedItem2 = this.a.g;
            if (feedItem2 != null && (room = feedItem2.getRoom()) != null) {
                lValueOf = Long.valueOf(room.getId());
            }
            long j = ((AbstractC1602990rhu) iMessage).baseMessage.roomId;
            if (lValueOf == null || j != lValueOf.longValue()) {
                return;
            }
            this.a.dl1("直播间异常，下滑可查看更多");
        }
    };

    public static final class Companion {
        public static LiveInnerTabGuideManager LIZ() {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF("LiveInnerTabGuideManager");
            if (!(c1627510sLSLJFF instanceof LiveInnerTabGuideManager)) {
                c1627510sLSLJFF = null;
            }
            return (LiveInnerTabGuideManager) c1627510sLSLJFF;
        }

        public static void LIZIZ(Fragment fragment, InterfaceC1117404In interfaceC1117404In) {
            String string;
            IHostBusiness iHostBusiness;
            InterfaceC281350Ate liveSmartClientManager;
            BehaviorSubject<JSONObject> behaviorSubjectLIZIZ;
            InterfaceC918970Zue interfaceC918970Zue;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Bundle arguments = fragment.getArguments();
            if (arguments == null || (string = arguments.getString("enter_from_merge")) == null) {
                string = "";
            }
            List<? extends String> value = new SSettingKey<List<? extends String>>() { // from class: X.01jT
                {
                    new ArrayList();
                    new ArrayList();
                }
            }.getValue();
            if ((value == null || value.contains(string)) && (iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class)) != null && (liveSmartClientManager = iHostBusiness.getLiveSmartClientManager()) != null && (behaviorSubjectLIZIZ = ((C0BE4) liveSmartClientManager).LIZIZ("live_inner_card_matched")) != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = behaviorSubjectLIZIZ.compose(new C945080aal());
                if (observableCompose != 0 && (interfaceC918970Zue = (InterfaceC918970Zue) observableCompose.as(C1634230sWI.LIZLLL(fragment))) != null) {
                    interfaceC918970Zue.LIZ(new AConsumerS94S0100000_6((Function1) new ALambdaS229S0300000_6(fragment, interfaceC1117404In, arguments, 12), 315));
                }
            }
        }
    }

    public final void el1() {
        InterfaceC1117404In interfaceC1117404In;
        FeedItem feedItem = this.g;
        if (feedItem != null && (interfaceC1117404In = this.b) != null) {
            interfaceC1117404In.Bi(feedItem);
        }
        fl1();
    }

    public static void fl1() {
        InterfaceC281350Ate liveSmartClientManager;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && (liveSmartClientManager = iHostBusiness.getLiveSmartClientManager()) != null) {
            ((C0BE4) liveSmartClientManager).LIZ("live_inner_card_matched");
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0AKd] */
    public LiveInnerTabGuideManager() {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.o = compositeDisposable;
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS572S0100000_6(this, 7)), compositeDisposable);
    }

    public final Map<String, String> Zk1() {
        String str;
        C0B21 c0b21LIZ;
        C276950AmY c276950AmYLIZJ;
        List<FeedItem> listLIZ;
        FeedItem feedItem;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from_merge", this.h);
        linkedHashMap.put("enter_method", this.i);
        linkedHashMap.put("action_type", "draw");
        C0B22 c0b22 = this.p;
        if (c0b22 == null || (c0b21LIZ = c0b22.LIZ()) == null || (c276950AmYLIZJ = c0b21LIZ.LIZJ()) == null || (listLIZ = c276950AmYLIZJ.LIZ()) == null || (feedItem = listLIZ.get(0)) == null || (str = feedItem.resId) == null) {
            str = "";
        }
        linkedHashMap.put("request_id", str);
        return linkedHashMap;
    }

    public final void al1() {
        FeedItem feedItem;
        long id;
        Room room;
        if (!this.j && !this.k && this.c > 0 && (feedItem = this.g) != null) {
            Room room2 = feedItem.getRoom();
            if (room2 != null) {
                id = room2.getId();
            } else {
                id = 0;
            }
            InterfaceC1117404In interfaceC1117404In = this.b;
            if (interfaceC1117404In != null) {
                FeedItem feedItem2 = this.g;
                if (feedItem2 != null) {
                    room = feedItem2.getRoom();
                } else {
                    room = null;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("live.intent.extra.ROOM_ID", id);
                interfaceC1117404In.H5(feedItem2, room, bundle, Long.valueOf(id), this.c, new ALambdaS890S0100000_6(this, 553));
            }
        }
    }

    public final void dl1(String str) {
        this.k = true;
        if (this.l) {
            ToastUtil.centerToast(str);
        }
        el1();
    }

    public final void cl1(LifecycleOwner lifeCycleOwner) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        if (!this.f) {
            this.f = true;
            Observable observableDelay = Observable.just(Boolean.TRUE).delay(this.d, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.e = ((InterfaceC918970Zue) observableDelay.compose(new C945080aal()).as(C1634230sWI.LJFF(lifeCycleOwner))).LIZ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 554), 315));
        }
    }

    public final void bl1(String clickArea, String roomId, String anchorId) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Map<String, String> mapZk1 = Zk1();
        mapZk1.put("room_id", roomId);
        mapZk1.put("anchor_id", anchorId);
        mapZk1.put("click_area", clickArea);
        mapZk1.put("guide_scene", "live_feed");
        mapZk1.put("guide_position", String.valueOf(this.c + 1));
        iLiveLoggerLIZLLL.sendLog("livesdk_tablive_guide_click", mapZk1, new Object[0]);
    }
}
