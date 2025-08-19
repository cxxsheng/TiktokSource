package X;

import Y.AObjectS145S0100000_5;
import Y.ATListenerS616S0100000_6;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.PaidLiveTypeModifyData;
import com.bytedance.android.livesdkapi.depend.message.PreviewUserBlockMessage;
import com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveTypeModifyMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B26, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B26 extends C285800B1z {
    public final C0B27 n;
    public final long o;
    public final C1295504vO p;
    public final GestureDetector q;
    public final C265030AKc r;
    public IMessageManager s;

    /* renamed from: t, reason: collision with root package name */
    public DataCenter f1371t;
    public boolean u;
    public Function0<Unit> v;

    public final long getCurrentRoomId() {
        return this.o;
    }

    public final C0B27 getResponse() {
        return this.n;
    }

    public final void LJIIL() {
        ILivePlayerClient iLivePlayerClient = this.c;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.release();
        }
        LJIILIIL();
        this.f1371t = null;
        this.v = null;
        this.u = false;
    }

    public final void LJIILIIL() {
        IMessageManager iMessageManager = this.s;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this.r);
        }
        IMessageManager iMessageManager2 = this.s;
        if (iMessageManager2 != null) {
            iMessageManager2.stopMessage(false);
        }
        IMessageManager iMessageManager3 = this.s;
        if (iMessageManager3 != null) {
            iMessageManager3.release();
        }
        this.s = null;
    }

    public final void LJIIJJI() {
        ILivePlayerClient iLivePlayerClient = this.c;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.release();
        }
        LJIILIIL();
        DataCenter dataCenter = this.f1371t;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_live_end_page_refresh", Boolean.TRUE);
        }
        this.f1371t = null;
        Function0<Unit> function0 = this.v;
        if (function0 != null) {
            function0.invoke();
        }
        this.v = null;
        this.u = false;
    }

    public final void LJIIIZ(String str) {
        if (this.u) {
            ToastUtil.centerToast(str);
        }
        this.u = false;
        DataCenter dataCenter = this.f1371t;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_live_end_page_refresh", Boolean.TRUE);
        }
        Function0<Unit> function0 = this.v;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.C285800B1z, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.tabliveguide.v.EndPageTabliveGuideView", "com_bytedance_android_livesdk_chatroom_end_tabliveguide_view_EndPageTabliveGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJ(DataCenter dataCenter, Function0<Unit> function0) {
        LifecycleOwner lifecycleOwner;
        IRoomEventHub eventHub;
        MutableLiveData<String> playerMediaError;
        this.f1371t = dataCenter;
        this.v = function0;
        ILivePlayerClient mPlayerClient = getMPlayerClient();
        if (mPlayerClient != null && (lifecycleOwner = mPlayerClient.getLifecycleOwner()) != null) {
            ILivePlayerClient mPlayerClient2 = getMPlayerClient();
            if (mPlayerClient2 != null && (eventHub = mPlayerClient2.getEventHub()) != null && (playerMediaError = eventHub.getPlayerMediaError()) != null) {
                playerMediaError.observe(lifecycleOwner, new AObjectS145S0100000_5(this, 30));
            }
            LJIILIIL();
            IMessageManager iMessageManagerLIZIZ = C1407680mct.LIZIZ("inner_card", getFirstRoom().getId(), getContext(), new LinkedHashMap());
            this.s = iMessageManagerLIZIZ;
            iMessageManagerLIZIZ.addMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getWsMethod(), this.r);
            IMessageManager iMessageManager = this.s;
            if (iMessageManager != null) {
                iMessageManager.addMessageListener(MessageType.CONTROL.getWsMethod(), this.r);
            }
            IMessageManager iMessageManager2 = this.s;
            if (iMessageManager2 != null) {
                iMessageManager2.addMessageListener(MessageType.PREVIEW_USER_BLOCK_MESSAGE.getWsMethod(), this.r);
            }
            IMessageManager iMessageManager3 = this.s;
            if (iMessageManager3 != null) {
                iMessageManager3.startMessage();
            }
            LJIIIIZZ();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        boolean zDrawChild = super.drawChild(canvas, view, j);
        C947000adr c947000adr = (C947000adr) ((LinkedHashMap) C0B29.LIZ).get(Long.valueOf(this.o));
        if (c947000adr != null && !c947000adr.LIZLLL) {
            c947000adr.LIZLLL = true;
            MiddlewareLiveLogger.inst().sendLog("livesdk_endlive_audience_relax_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "radical_card_draw_child"), TuplesKt.to("costtime", c947000adr.LIZ())), new Object[0]);
        }
        return zDrawChild;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.04vO] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0AKc] */
    public C0B26(Context context, final C0B20 viewParams, final Room firstRoom, C0B27 response, long j) {
        super(context, viewParams, firstRoom);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewParams, "viewParams");
        Intrinsics.checkNotNullParameter(firstRoom, "firstRoom");
        Intrinsics.checkNotNullParameter(response, "response");
        this.n = response;
        this.o = j;
        this.q = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0B25
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C0B26 c0b26 = this.a;
                String idStr = firstRoom.getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
                String ownerUserIdString = firstRoom.getOwnerUserIdString();
                Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                c0b26.LJ("live_cover", idStr, ownerUserIdString);
                this.a.LIZJ(viewParams.LJIIIZ);
                return true;
            }
        });
        this.r = new OnMessageListener() { // from class: X.0AKc
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                PaidLiveTypeModifyData paidLiveTypeModifyData;
                C2556109tE c2556109tE;
                if (iMessage instanceof WebcastPaidLiveTypeModifyMessage) {
                    WebcastPaidLiveTypeModifyMessage webcastPaidLiveTypeModifyMessage = (WebcastPaidLiveTypeModifyMessage) iMessage;
                    if (firstRoom.getId() == webcastPaidLiveTypeModifyMessage.getRoomId() && (paidLiveTypeModifyData = webcastPaidLiveTypeModifyMessage.paidLiveModifyData) != null && (c2556109tE = paidLiveTypeModifyData.b) != null && c2556109tE.c == 101) {
                        this.LJIIIZ("主播已切换为会员直播，去直播广场可看更多");
                        return;
                    }
                    return;
                }
                if (iMessage instanceof ControlMessage) {
                    ControlMessage controlMessage = (ControlMessage) iMessage;
                    if (controlMessage.getAction() == 3) {
                        this.LJIIIZ("当前直播关播，去直播广场可看更多");
                    }
                    if (controlMessage.getAction() != 4) {
                        return;
                    }
                    this.LJIIIZ("当前房间被封禁，去直播广场可看更多");
                    return;
                }
                if (!(iMessage instanceof PreviewUserBlockMessage)) {
                    return;
                }
                if (((AbstractC1602990rhu) iMessage).baseMessage.roomId != firstRoom.getId()) {
                    return;
                }
                this.LJIIIZ("当前直播异常，去直播广场可看更多");
            }
        };
        LIZLLL();
        final List<Room> listLIZJ = response.LIZJ();
        if (listLIZJ != null) {
            this.p = new RecyclerView.Adapter<C1295604vP>(listLIZJ) { // from class: X.04vO
                public final List<Room> a;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size();
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(listLIZJ, "dataList");
                    this.a = listLIZJ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3b40, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1295604vP(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    User owner;
                    ImageModel avatarThumb;
                    C1295604vP holder = (C1295604vP) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Room room = this.a.get(i);
                    holder.getClass();
                    Intrinsics.checkNotNullParameter(room, "room");
                    if (holder.a != null && (owner = room.getOwner()) != null && (avatarThumb = owner.getAvatarThumb()) != null) {
                        ImageUtil.LJIIL(holder.a, avatarThumb);
                    }
                }
            };
        }
        RecyclerView skylightRecyclerView = getSkylightRecyclerView();
        if (skylightRecyclerView != null) {
            skylightRecyclerView.setAdapter(this.p);
        }
        RecyclerView skylightRecyclerView2 = getSkylightRecyclerView();
        if (skylightRecyclerView2 != null) {
            skylightRecyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.07Fy
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildAdapterPosition(view) != 0) {
                        outRect.left = (int) C1752906my.LIZ(view.getContext(), -10.0f);
                    }
                }
            });
        }
        RecyclerView skylightRecyclerView3 = getSkylightRecyclerView();
        if (skylightRecyclerView3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(skylightRecyclerView3, new ATListenerS616S0100000_6(this, 17));
        }
        String strLIZIZ = response.LIZIZ();
        LIZ(strLIZIZ == null ? "" : strLIZIZ, "");
        this.u = true;
    }
}
