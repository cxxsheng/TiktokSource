package X;

import Y.AObjectS323S0100000_32;
import Y.AObjectS39S0000000_32;
import Y.AObjectS511S0100000_32;
import Y.AObjectS87S0101000_32;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IControlMessage;
import com.bytedance.android.live.base.model.message.IControlMessageBridge;
import com.bytedance.android.live.base.model.message.IDoodleGiftMessage;
import com.bytedance.android.live.base.model.message.IPinMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.message.IRoomIntroMessage;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.base.model.message.IRoomNoticeMessage;
import com.bytedance.android.live.base.model.message.ISocialMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.PublicAreaBadgeInfo;
import com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeIndicatorNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatDescNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatValueNode;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.listener.ShowArea;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.PublicScreenHeatState;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.pin.PublicScreenPinType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PsMsgAggregateABUtils;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.batch.PsFirstFetchMsgBatchHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.updater.DynamicSpeedMessageUpdaterV2;
import com.bytedance.android.livesdk.interactivity.publicscreen.utils.PSFirstMessageType;
import com.bytedance.android.livesdk.interactivity.publicscreen.utils.PublicScreenStateHelper;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityUser;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.IFansclubMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.widget.LiveEnhanceAlertDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0rMH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1589580rMH extends WidgetPresenter<InterfaceC1589810rMe> implements InterfaceC1590720rO7, OnInterceptListener, InterfaceC1589460rM5, Observer<KVData>, InterfaceC1588610rKi {
    public static final int T = C04VT.LIZ.getValue().intValue();
    public final IPSMessageRepoManager A;
    public final C1589590rMI B;
    public final PublicScreenStateHelper C;
    public final boolean D;
    public final Set<String> E;
    public final C1589780rMb F;
    public C1589650rMO G;
    public final C1589860rMj H;
    public InterfaceC1589870rMk I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f3469J;
    public long K;
    public long L;
    public boolean M;
    public PsFirstFetchMsgBatchHelper N;

    /* renamed from: O, reason: collision with root package name */
    public final boolean f3470O;
    public final C1589950rMs P;
    public C1589800rMd Q;
    public C1589670rMQ R;
    public boolean S;
    public IRoom c;
    public C1589790rMc k;
    public PublishSubject o;
    public final TransmitHandler r;
    public final C1591960rQ7 s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1589470rM6 f3472t;
    public C1589660rMP u;
    public boolean v;
    public final C1589640rMN w;
    public final InterfaceC1591810rPs x;
    public final AbstractC1589960rMt y;
    public final InterfaceC1589700rMT z;
    public final List<AbstractC1587520rIx<?>> d = new ArrayList(CameraPositionSearchWaitTime.DEFAULT);
    public final C1589680rMR e = new C1589680rMR();
    public PublicAreaBadgeInfo f = null;
    public final boolean g = C1414620mo5.LIZ.getValue().booleanValue();
    public boolean h = false;
    public boolean i = false;
    public final List<InterfaceC1577290r2S> j = new ArrayList();
    public int l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f3471m = 0;
    public boolean n = false;
    public boolean p = true;
    public boolean q = false;

    public void LJJJJLL(IBaseLiveMessage iBaseLiveMessage) {
    }

    public void LJJLI(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    public void LJJLIIIIJ(AbstractC1587520rIx<?> abstractC1587520rIx, ShowArea showArea) {
    }

    public void LJJLIIIJJI() {
    }

    public boolean LJJLIIIJJIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        return false;
    }

    public void LJJLIIIJL(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    public void LJJLIIIJLJLI(int i, long j) {
    }

    public boolean LJJLIIJ(IBaseLiveMessage iBaseLiveMessage, long j) {
        return false;
    }

    public void LJJLIL() {
    }

    public void LJJLJ(int i) {
    }

    public void LJJLJLI(Boolean bool, PublicScreenHeatState publicScreenHeatState, C1594360rTz c1594360rTz, PSMessageHeatState pSMessageHeatState) {
    }

    public boolean LJJZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        return false;
    }

    public boolean LJJZZI(AbstractC1587520rIx<?> abstractC1587520rIx) {
        return false;
    }

    public boolean LJJZZIII(AbstractC1587520rIx<?> abstractC1587520rIx) {
        return false;
    }

    @Override // X.InterfaceC1588610rKi
    public final boolean LJJ() {
        return this.p;
    }

    @Override // X.InterfaceC1590720rO7
    public final int LJJI() {
        return this.f3471m;
    }

    @Override // X.InterfaceC1456300ntJ
    public final List<AbstractC1587520rIx<?>> getMessageList() {
        return this.d;
    }

    @Override // X.InterfaceC1590720rO7
    public final C1589830rMg LJJIJL() {
        return new C1589830rMg(this);
    }

    @Override // X.C06GX
    /* renamed from: LJJJLIIL, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1589810rMe getViewInterface() {
        return (InterfaceC1589810rMe) super.getViewInterface();
    }

    public void LJJLIIIJILLIZJL() {
        this.F.LIZIZ(PSFirstMessageType.REALTIME);
    }

    @Override // X.InterfaceC1588610rKi
    public final boolean LJJIJIIJIL() {
        return this.F.LIZ(PSFirstMessageType.REALTIME);
    }

    @Override // X.InterfaceC1590720rO7
    public final boolean LIZIZ() {
        if ((!this.F.LIZ(PSFirstMessageType.HISTORY) && !this.F.LIZ(PSFirstMessageType.REALTIME)) || !C1591610rPY.LIZIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1456300ntJ
    public final PublishSubject LJFF() {
        if (!this.w.LJIIIIZZ && !this.i) {
            return null;
        }
        PublishSubject publishSubject = this.o;
        if (publishSubject != null) {
            publishSubject.onComplete();
        }
        PublishSubject publishSubjectCreate = PublishSubject.create();
        this.o = publishSubjectCreate;
        return publishSubjectCreate;
    }

    @Override // X.InterfaceC1590720rO7
    public final void LJIILJJIL() {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) it.next();
            if (abstractC1587520rIx != null) {
                abstractC1587520rIx.LJJIIZI = null;
            }
        }
    }

    public final boolean LJJJLL() {
        InterfaceC1591810rPs interfaceC1591810rPs = this.x;
        if (interfaceC1591810rPs != null && Boolean.TRUE.equals(interfaceC1591810rPs.isAnchor())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1590720rO7
    public final int LIZLLL() {
        for (int i = 0; i < ((ArrayList) this.d).size(); i++) {
            if (8 == ((AbstractC1587520rIx) ((ArrayList) this.d).get(i)).LIZJ) {
                return i;
            }
        }
        return -1;
    }

    @Override // X.InterfaceC1588610rKi
    public final void LJJIIZ() {
        ((ArrayList) this.d).clear();
        this.p = true;
        this.h = false;
        if (getViewInterface() != null && getViewInterface().isShow()) {
            getViewInterface().RF0();
        }
    }

    public final C1588480rKV LJJJJZI() {
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null && !((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
            C1589640rMN c1589640rMN = this.w;
            if (c1589640rMN.LJIIIZ) {
                return c1589640rMN.LJIIJJI;
            }
        }
        return this.w.LJIIJ;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        super.detachView();
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransTextMessagePresenter detach, this is ");
        sb.append(hashCode());
        sb.append(')');
        TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
        unloadModel();
    }

    @Override // X.InterfaceC1590720rO7
    public final boolean loadMore() {
        C1589660rMP c1589660rMP = this.u;
        if (c1589660rMP == null || !c1589660rMP.LIZ.LIZ() || this.v) {
            return false;
        }
        if (this.S) {
            return true;
        }
        this.S = true;
        C1589660rMP c1589660rMP2 = this.u;
        IMessageManager messageManager = this.mMessageManager;
        C1589620rML c1589620rML = new C1589620rML(this);
        c1589660rMP2.getClass();
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        if (C1591610rPY.LIZIZ()) {
            c1589660rMP2.LIZ.LIZIZ(messageManager, c1589620rML);
        }
        return true;
    }

    @Override // X.InterfaceC1590720rO7
    public final AbstractC1587520rIx LJJJJJL() {
        for (int i = 0; i < ((ArrayList) this.d).size(); i++) {
            if (8 == ((AbstractC1587520rIx) ((ArrayList) this.d).get(i)).LIZJ) {
                AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) ((ArrayList) this.d).remove(i);
                if (getViewInterface() != null && getViewInterface().isShow()) {
                    getViewInterface().th1(i, true);
                }
                return abstractC1587520rIx;
            }
        }
        return null;
    }

    public void unloadModel() {
        C1589800rMd c1589800rMd;
        Intrinsics.checkNotNullParameter(this, "presenter");
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransTextMessagePresenter unload model, this is ");
        sb.append(hashCode());
        sb.append(')');
        TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.removeOnInterceptListener(this);
        }
        PublishSubject publishSubject = this.o;
        if (publishSubject != null) {
            publishSubject.onComplete();
        }
        this.A.xh0(this.B);
        ((ArrayList) this.j).clear();
        InterfaceC1589700rMT interfaceC1589700rMT = this.z;
        if (interfaceC1589700rMT != null && (c1589800rMd = this.Q) != null) {
            ((ArrayList) ((AbstractC1590110rN8) interfaceC1589700rMT).LIZ).remove(c1589800rMd);
            this.Q = null;
        }
        AbstractC1589960rMt abstractC1589960rMt = this.y;
        if (abstractC1589960rMt != null) {
            C1589670rMQ c1589670rMQ = this.R;
            if (c1589670rMQ != null) {
                ((ArrayList) abstractC1589960rMt.LIZ).remove(c1589670rMQ);
            }
            AbstractC1589960rMt abstractC1589960rMt2 = this.y;
            if (abstractC1589960rMt2 instanceof DynamicSpeedMessageUpdaterV2) {
                ((DynamicSpeedMessageUpdaterV2) abstractC1589960rMt2).LJFF = null;
            }
            this.R = null;
        }
        this.y.LJ();
        this.z.onUnload();
        QmiHandler.removeCallbacksAndMessages2(this.C.g, null);
        this.i = false;
        PsFirstFetchMsgBatchHelper psFirstFetchMsgBatchHelper = this.N;
        if (psFirstFetchMsgBatchHelper != null) {
            psFirstFetchMsgBatchHelper.LIZ.clear();
            psFirstFetchMsgBatchHelper.LIZIZ = null;
            psFirstFetchMsgBatchHelper.LIZJ = -1;
        }
    }

    @Override // X.InterfaceC1590850rOK
    public final void LJIIIZ(InterfaceC1589870rMk interfaceC1589870rMk) {
        this.I = interfaceC1589870rMk;
    }

    @Override // X.InterfaceC1590720rO7
    public final void LJIIZILJ(C1590640rNz c1590640rNz) {
        this.f3472t = c1590640rNz;
    }

    @Override // X.InterfaceC1590720rO7, X.C0ATP
    public final void LIZ(IBaseLiveMessage iBaseLiveMessage) {
        this.A.yn0(iBaseLiveMessage);
    }

    @Override // X.InterfaceC1588610rKi
    public final AbstractC1587520rIx<?> LJIIIIZZ(Function1<? super AbstractC1587520rIx<?>, Boolean> function1) {
        return this.z.LIZ(function1);
    }

    @Override // X.InterfaceC1588610rKi
    public final void LJIJ(C1588640rKl c1588640rKl) {
        ((ArrayList) this.j).add(c1588640rKl);
    }

    @Override // X.InterfaceC1588610rKi
    public final void LJJIIJ(C1588640rKl c1588640rKl) {
        ((ArrayList) this.j).remove(c1588640rKl);
    }

    @Override // X.InterfaceC1588610rKi
    public final void LJJJJIZL(Function1<? super AbstractC1587520rIx<?>, Boolean> function1) {
        this.z.LJII(function1);
    }

    @Override // X.InterfaceC1590850rOK
    public final AbstractC1587520rIx<?> LJ(IBaseLiveMessage iBaseLiveMessage) {
        return C1587660rJB.LJI(iBaseLiveMessage, LJJJJZI().LJIIL, this.c);
    }

    public final void LJJLIIIJ(int i) {
        InterfaceC1589810rMe viewInterface = getViewInterface();
        if (viewInterface == null) {
            return;
        }
        viewInterface.mP0(i, 0L);
    }

    @Override // X.InterfaceC1590720rO7
    public final void LJIILL(IBaseLiveMessage iBaseLiveMessage) {
        for (int i = 0; i < ((ArrayList) this.d).size(); i++) {
            if (iBaseLiveMessage == ((AbstractC1587520rIx) ((ArrayList) this.d).get(i)).LIZIZ) {
                ((ArrayList) this.d).remove(i);
                if (getViewInterface() != null && getViewInterface().isShow()) {
                    getViewInterface().th1(i, true);
                    return;
                }
                return;
            }
        }
    }

    @Override // X.InterfaceC1590720rO7
    public final void LJJIIJZLJL(C1578320r47 c1578320r47) {
        for (int i = 0; i < ((ArrayList) this.d).size(); i++) {
            if (c1578320r47.LIZ((AbstractC1587520rIx) ((ArrayList) this.d).get(i))) {
                ((ArrayList) this.d).remove(i);
                if (getViewInterface() != null && getViewInterface().isShow()) {
                    getViewInterface().th1(i, true);
                    return;
                }
                return;
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJIZ, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1589810rMe interfaceC1589810rMe) {
        super.attachView((C1589580rMH) interfaceC1589810rMe);
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransTextMessagePresenter attach, this is ");
        sb.append(hashCode());
        sb.append(')');
        TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            LJJJJJ(dataCenter);
        }
    }

    public boolean LJJJZ(AbstractC1587520rIx abstractC1587520rIx) {
        boolean z;
        T t2;
        if (TextUtils.equals(abstractC1587520rIx.LJJII(), ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr()) || ((t2 = abstractC1587520rIx.LIZIZ) != 0 && (t2 instanceof ICommonChatMessage) && ((ICommonChatMessage) t2).getPriorityLevel() == 2)) {
            z = true;
        } else {
            z = false;
        }
        abstractC1587520rIx.LJJI = z;
        return z;
    }

    public final void LJJL(boolean z) {
        long roomId;
        boolean zBooleanValue;
        IRoom iRoom = this.c;
        if (iRoom != null) {
            roomId = iRoom.getRoomId();
        } else {
            roomId = 0;
        }
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            zBooleanValue = ((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
        } else {
            zBooleanValue = false;
        }
        IRoomMessage iRoomMessageLIZ = C1576400r11.LIZ(roomId, false, zBooleanValue, this.c);
        C1588460rKT.LIZLLL(iRoomMessageLIZ, PSMessageAction.SYSTEM);
        this.A.yn0(iRoomMessageLIZ);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (kVData != null) {
            String key = kVData.getKey();
            key.getClass();
            switch (key.hashCode()) {
                case -1274518299:
                    if (!key.equals("data_push_to_public_screen_open_platfrom_message")) {
                        return;
                    }
                    break;
                case 630915744:
                    if (!key.equals("data_is_in_float_mode") || !(kVData.getData() instanceof Boolean)) {
                        return;
                    }
                    this.i = ((Boolean) kVData.getData()).booleanValue();
                    return;
                case 1114022349:
                    if (!key.equals("data_push_2_public_screen_message")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            if (!(kVData.getData() instanceof IBaseLiveMessage)) {
                return;
            }
            LJJJJL((IBaseLiveMessage) kVData.getData(), jCurrentTimeMillis);
        }
    }

    public static void LJJLL(C2047107tK c2047107tK) throws JSONException {
        Iterator<Map.Entry<String, Integer>> it = c2047107tK.LIZ.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().getValue().intValue();
        }
        if (iIntValue > 0) {
            HashMap map = new HashMap();
            map.put("comment_send_num", String.valueOf(iIntValue));
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, Integer> entry : c2047107tK.LIZ.entrySet()) {
                jSONObject.put(entry.getKey(), String.valueOf(entry.getValue().intValue()));
            }
            map.put("history_comment_type", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            MiddlewareLiveLogger.inst().sendLog("livesdk_history_comment_auto_show", map, new C274780Aj3(), IRoom.class);
        }
    }

    public final void LJLI(AbstractC1587520rIx<?> abstractC1587520rIx) {
        IBaseUser iBaseUserLJJIFFI;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        if (!TextUtils.isEmpty(currentUserIdStr) && !"0".equals(currentUserIdStr) && TextUtils.equals(currentUserIdStr, abstractC1587520rIx.LJJII())) {
            T t2 = abstractC1587520rIx.LIZIZ;
            if ((!(t2 instanceof IBaseLiveMessage) || TextUtils.equals(t2.getMessageMethod(), "WebcastChatMessage") || TextUtils.equals(t2.getMessageMethod(), "WebcastGiftMessage") || TextUtils.equals(t2.getMessageMethod(), "WebcastDoodleGiftMessage") || TextUtils.equals(t2.getMessageMethod(), "GiftGroupMessage") || TextUtils.equals(t2.getMessageMethod(), "WebcastDiggMessage") || TextUtils.equals(t2.getMessageMethod(), "WebcastMemberMessage") || TextUtils.equals(t2.getMessageMethod(), "WebcastScreenChatMessage")) && (iBaseUserLJJIFFI = abstractC1587520rIx.LJJIFFI()) != null && iBaseUserLJJIFFI.castToOrNull(ICommunityUser.class) != null) {
                this.f = ((ICommunityUser) iBaseUserLJJIFFI.castToOrNull(ICommunityUser.class)).getPublicAreaBadgeInfo();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00aa  */
    @Override // X.InterfaceC1590720rO7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateRoom(com.bytedance.android.livesdkapi.depend.model.live.IRoom r7) {
        /*
            r6 = this;
            r6.c = r7
            boolean r0 = r6.f3469J
            r3 = 1
            r2 = 0
            if (r0 != 0) goto L33
            kotlin.Lazy r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper.LIZ
            if (r7 == 0) goto Laa
            com.bytedance.android.livesdkapi.depend.model.live.RoomPublicScreenInfo r0 = X.C0AGY.LIZIZ(r7)
            if (r0 == 0) goto La7
            com.bytedance.android.livesdkapi.depend.model.live.RoomPublicScreenAttachments r0 = r0.attachments
            if (r0 == 0) goto La7
            int r0 = r0.anchorColdMsgShowOpt
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L1c:
            kotlin.Lazy r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper.LJJIJIIJI
            java.lang.Object r0 = r0.getValue()
            X.0APa r0 = (X.C266310APa) r0
            boolean r0 = r0.LJIIIZ
            if (r0 == 0) goto L9a
            if (r1 == 0) goto L9a
            int r0 = r1.intValue()
            if (r0 != r3) goto Laa
        L30:
            r0 = 1
        L31:
            r6.f3469J = r0
        L33:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r6.c
            if (r0 == 0) goto L8d
            X.0rMO r4 = r6.G
            if (r4 == 0) goto L8d
            int r5 = r0.getUserCount()
            java.util.Queue<java.lang.Integer> r0 = r4.LJII
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0
            int r1 = r0.size()
            int r0 = r4.LJI
            if (r1 < r0) goto L98
            r0 = 1
        L4c:
            java.lang.String r3 = "PS_MESSAGE_HEAT"
            if (r0 != 0) goto Lac
            X.0rMj r1 = r4.LIZ
            int r0 = r1.LIZIZ
            if (r5 < r0) goto L8e
            com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState r1 = com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState.HOT
        L58:
            com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState r0 = r4.LIZIZ
            if (r1 == r0) goto L8d
            r4.LIZIZ = r1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "real acu is "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", related heat state is "
            r1.append(r0)
            com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState r0 = r4.LIZIZ
            java.lang.String r0 = r0.name()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState r1 = r4.LIZIZ
            java.lang.String r0 = "heatState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.0rMO r0 = r6.G
            com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState r0 = r0.LIZIZ
            r6.LJJLJLI(r2, r2, r2, r0)
        L8d:
            return
        L8e:
            int r0 = r1.LIZJ
            if (r5 >= r0) goto L95
            com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState r1 = com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState.COLD
            goto L58
        L95:
            com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState r1 = com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState.NORMAL
            goto L58
        L98:
            r0 = 0
            goto L4c
        L9a:
            boolean r0 = r7.isMergeVSRoom()
            if (r0 != 0) goto Laa
            boolean r0 = r7.isMediaRoom()
            if (r0 != 0) goto Laa
            goto L30
        La7:
            r1 = r2
            goto L1c
        Laa:
            r0 = 0
            goto L31
        Lac:
            java.lang.String r0 = "slide window has full, no need to use acu"
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1589580rMH.updateRoom(com.bytedance.android.livesdkapi.depend.model.live.IRoom):void");
    }

    /* JADX WARN: Type inference failed for: r1v17, types: [X.0rMd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18, types: [X.0rMQ, java.lang.Object] */
    public void LJJJJJ(DataCenter dataCenter) {
        boolean zBooleanValue;
        int userCount;
        final boolean z;
        final boolean z2;
        final boolean z3;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ;
        Intrinsics.checkNotNullParameter(this, "presenter");
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransTextMessagePresenter load model, this is ");
        sb.append(hashCode());
        sb.append(')');
        TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
        this.mDataCenter = dataCenter;
        this.c = (IRoom) dataCenter.get("data_room", (String) null);
        if (PsMsgAggregateABUtils.LIZ(this.mDataCenter)) {
            this.N = new PsFirstFetchMsgBatchHelper();
        }
        IRoom iRoom = this.c;
        C1589830rMg c1589830rMg = new C1589830rMg(this);
        C1589640rMN c1589640rMN = this.w;
        this.k = new C1589790rMc(iRoom, c1589830rMg, c1589640rMN.LJI, c1589640rMN.LJII);
        this.A.fk(this.B);
        final boolean z4 = true;
        if (this.F.LIZ <= 0 && (interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.mDataCenter, null)) != null) {
            interfaceC1583400rCJLIZ.XC().LIZ(new AObjectS323S0100000_32(this, 48));
        }
        LJJLIL();
        List<InterfaceC1577290r2S> list = this.j;
        final IRoom iRoom2 = this.c;
        ((ArrayList) list).add(new InterfaceC1577290r2S(iRoom2) { // from class: X.0rMM
            public final IRoom LIZ;
            public final int LIZIZ;
            public final Boolean LIZJ;

            {
                Intrinsics.checkNotNullParameter(iRoom2, "currRoom");
                this.LIZ = iRoom2;
                this.LIZIZ = 1;
                this.LIZJ = new SettingKey<Boolean>() { // from class: X.081m
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue();
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
            @Override // X.InterfaceC1577290r2S
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(X.AbstractC1587520rIx<?> r8) {
                /*
                    Method dump skipped, instructions count: 338
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1589630rMM.LIZ(X.0rIx):boolean");
            }
        });
        ((ArrayList) this.j).add(new InterfaceC1577290r2S() { // from class: X.0r2y
            @Override // X.InterfaceC1577290r2S
            public final boolean LIZ(AbstractC1587520rIx<?> textMessage) {
                String msgProcessFilterK;
                String msgProcessFilterV;
                Long lValueOf;
                String string;
                ICommonMessageData baseMessage;
                ICommonMessageData baseMessage2;
                Intrinsics.checkNotNullParameter(textMessage, "textMessage");
                if (!(textMessage instanceof C1587420rIn)) {
                    return false;
                }
                IRoomMessage iRoomMessage = (IRoomMessage) textMessage.LIZIZ;
                String str = "";
                if (iRoomMessage == null || (baseMessage2 = iRoomMessage.getBaseMessage()) == null || (msgProcessFilterK = baseMessage2.getMsgProcessFilterK()) == null) {
                    msgProcessFilterK = "";
                }
                IRoomMessage iRoomMessage2 = (IRoomMessage) textMessage.LIZIZ;
                if (iRoomMessage2 == null || (baseMessage = iRoomMessage2.getBaseMessage()) == null || (msgProcessFilterV = baseMessage.getMsgProcessFilterV()) == null) {
                    msgProcessFilterV = "";
                }
                if (!TextUtils.isEmpty(msgProcessFilterK) && !TextUtils.isEmpty(msgProcessFilterV)) {
                    Gson gson = C937190aO2.LIZ;
                    String str2 = (String) C937180aO1.LJ(msgProcessFilterK, String.class, "", false);
                    if (TextUtils.isEmpty(str2) || !TextUtils.equals(str2, msgProcessFilterV)) {
                        HashMap map = new HashMap();
                        map.put("msg_filter_key", msgProcessFilterK);
                        map.put("msg_filter_value", msgProcessFilterV);
                        T t2 = textMessage.LIZIZ;
                        Long lValueOf2 = null;
                        if (t2 != 0) {
                            lValueOf = Long.valueOf(t2.getMessageId());
                        } else {
                            lValueOf = null;
                        }
                        map.put("message_id", String.valueOf(lValueOf));
                        T t3 = textMessage.LIZIZ;
                        if (t3 != 0 && (string = t3.toString()) != null) {
                            str = string;
                        }
                        map.put("message", str);
                        map.put("event", "intercept message due to ab setting.");
                        LiveTraceLogger.inst().LIZIZ("ttlive_msg", map);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("intercept message due to ab setting, message_id=");
                        T t4 = textMessage.LIZIZ;
                        if (t4 != 0) {
                            lValueOf2 = Long.valueOf(t4.getMessageId());
                        }
                        sb2.append(lValueOf2);
                        sb2.append(", key=");
                        sb2.append(msgProcessFilterK);
                        sb2.append(", value=");
                        sb2.append(msgProcessFilterV);
                        Logger.d("MessageShowSettingInterceptor", StringBuilderCache.release(sb2));
                        return true;
                    }
                }
                return false;
            }
        });
        List<InterfaceC1577290r2S> list2 = this.j;
        final DataCenter dataCenter2 = this.mDataCenter;
        ((ArrayList) list2).add(new InterfaceC1577290r2S(dataCenter2) { // from class: X.0r2T
            public final DataCenter LIZ;

            {
                this.LIZ = dataCenter2;
            }

            @Override // X.InterfaceC1577290r2S
            public final boolean LIZ(AbstractC1587520rIx<?> textMessage) {
                IMemberMessage iMemberMessage;
                DataCenter dataCenter3;
                Boolean bool;
                Intrinsics.checkNotNullParameter(textMessage, "textMessage");
                T t2 = textMessage.LIZIZ;
                String idString = null;
                if (t2 instanceof IMemberMessage) {
                    iMemberMessage = (IMemberMessage) t2;
                } else {
                    iMemberMessage = null;
                }
                if (iMemberMessage == null) {
                    return false;
                }
                if (iMemberMessage.getAction() != 1) {
                    return true;
                }
                IBaseUser user = iMemberMessage.getUser();
                if (user != null) {
                    idString = user.getIdString();
                }
                if (!Intrinsics.areEqual(idString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr()) || (dataCenter3 = this.LIZ) == null || (bool = (Boolean) dataCenter3.get("data_is_need_to_filter_self_enter_msg", (String) Boolean.FALSE)) == null) {
                    return false;
                }
                return bool.booleanValue();
            }
        });
        ((ArrayList) this.j).add(new InterfaceC1577290r2S() { // from class: X.0rMi
            @Override // X.InterfaceC1577290r2S
            public final boolean LIZ(AbstractC1587520rIx<?> textMessage) {
                IControlMessage iControlMessage;
                IControlMessageBridge.IExtra extraInfo;
                String source;
                Intrinsics.checkNotNullParameter(textMessage, "textMessage");
                T t2 = textMessage.LIZIZ;
                if ((t2 instanceof IControlMessage) && (extraInfo = (iControlMessage = (IControlMessage) t2).getExtraInfo()) != null && (source = extraInfo.getSource()) != null && iControlMessage.getAction() == 1 && Intrinsics.areEqual("anchor_pause", source)) {
                    return true;
                }
                return false;
            }
        });
        ((ArrayList) this.j).add(new InterfaceC1577290r2S() { // from class: X.0r2l
            @Override // X.InterfaceC1577290r2S
            public final boolean LIZ(AbstractC1587520rIx<?> textMessage) {
                Map<String, String> buriedPoint;
                String str;
                InterfaceC1591810rPs roomDataContext;
                Intrinsics.checkNotNullParameter(textMessage, "textMessage");
                IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if ((iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && Intrinsics.areEqual(roomDataContext.isAnchor(), Boolean.TRUE)) || !(textMessage instanceof C1587420rIn)) {
                    return false;
                }
                IRoomMessage iRoomMessage = (IRoomMessage) textMessage.LIZIZ;
                if (Intrinsics.areEqual(iRoomMessage.getBizScene(), "InteractAppStart") && (buriedPoint = iRoomMessage.getBuriedPoint()) != null && (str = buriedPoint.get(Constants.APP_ID)) != null) {
                    IService iServiceLJIIJ = ServiceManager.LJIIJ(IMiddlewareInteractGameService.class);
                    Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
                    IMiddlewareInteractGameService iMiddlewareInteractGameService = (IMiddlewareInteractGameService) iServiceLJIIJ;
                    int entranceVisibility = iMiddlewareInteractGameService.getEntranceVisibility(str);
                    if (entranceVisibility != -1) {
                        if (entranceVisibility == 0) {
                            return true;
                        }
                    } else {
                        iRoomMessage.setBizScene("");
                        IBaseLiveMessage iBaseLiveMessage = textMessage.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(iBaseLiveMessage, "getMessage(...)");
                        iMiddlewareInteractGameService.cacheOpenPlatformMessage(str, iBaseLiveMessage);
                        return true;
                    }
                }
                return false;
            }
        });
        ((ArrayList) this.j).add(new InterfaceC1577290r2S() { // from class: X.0r2u
            @Override // X.InterfaceC1577290r2S
            public final boolean LIZ(AbstractC1587520rIx<?> textMessage) {
                IMiddlewareUserService iMiddlewareUserService;
                IMiddlewareUserCenter iMiddlewareUserCenterUser;
                String currentUserIdStr;
                IMiddlewareUserCenter iMiddlewareUserCenterUser2;
                String currentUserIdStr2;
                IPublicScreenMessage iPublicScreenMessage;
                IBaseUser userInMessage;
                String idString;
                Intrinsics.checkNotNullParameter(textMessage, "textMessage");
                T message = textMessage.LIZIZ;
                if (PublicScreenABHelper.LJ()) {
                    Intrinsics.checkNotNull(message);
                    Intrinsics.checkNotNullParameter(message, "message");
                    IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                    String idString2 = null;
                    if (iMiddlewareUserService2 == null || (iMiddlewareUserCenterUser2 = iMiddlewareUserService2.user()) == null || (currentUserIdStr2 = iMiddlewareUserCenterUser2.getCurrentUserIdStr()) == null || !C1577560r2t.LIZ(message) || !(message instanceof IPublicScreenMessage) || (iPublicScreenMessage = (IPublicScreenMessage) message) == null || (userInMessage = iPublicScreenMessage.getUserInMessage()) == null || (idString = userInMessage.getIdString()) == null || !idString.equals(currentUserIdStr2)) {
                        if (!Intrinsics.areEqual(message.getMessageMethod(), "WebcastGiftMessage") && !Intrinsics.areEqual(message.getMessageMethod(), "GiftGroupMessage")) {
                            return false;
                        }
                        if (message instanceof IGiftMessage) {
                            if (C1577560r2t.LIZIZ(message)) {
                                IGiftMessage iGiftMessage = (IGiftMessage) message;
                                if (iGiftMessage.isLocal() || iGiftMessage.getDisplayForSelf()) {
                                    return false;
                                }
                            }
                            IGiftMessage iGiftMessage2 = (IGiftMessage) message;
                            if (!iGiftMessage2.getUseRoomMessage()) {
                                if (new SSettingKey<Boolean>() { // from class: X.0OrK
                                    {
                                        Boolean bool = Boolean.TRUE;
                                    }
                                }.getValue().booleanValue() && C1577560r2t.LIZIZ(message) && !iGiftMessage2.isLocal()) {
                                    return true;
                                }
                                return false;
                            }
                        } else {
                            if (!(message instanceof C1577600r2x)) {
                                return false;
                            }
                            if (new SettingKey<Boolean>() { // from class: X.082I
                                {
                                    Boolean bool = Boolean.TRUE;
                                }
                            }.getValue().booleanValue() && (iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null) {
                                IBaseUser iBaseUser = ((C1577600r2x) message).a;
                                if (iBaseUser != null) {
                                    idString2 = iBaseUser.getIdString();
                                }
                                if (Intrinsics.areEqual(currentUserIdStr, idString2)) {
                                    return false;
                                }
                            }
                            return ((C1577600r2x) message).i;
                        }
                    }
                    return true;
                }
                Intrinsics.checkNotNull(message);
                return C1577560r2t.LIZ(message);
            }
        });
        if (this.w.LJ) {
            List<InterfaceC1577290r2S> list3 = this.j;
            if (this.c.getGiftMessageStyle() == 3) {
                z = true;
            } else {
                z = false;
            }
            if (this.c.getFansMessageStyle() == 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.c.getShareMessageStyle() == 3) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (this.c.getFollowMessageStyle() != 3) {
                z4 = false;
            }
            ((ArrayList) list3).add(new InterfaceC1577290r2S(z, z2, z3, z4) { // from class: X.0rJO
                public final boolean LIZ;
                public final boolean LIZIZ;
                public final boolean LIZJ;
                public final boolean LIZLLL;

                @Override // X.InterfaceC1577290r2S
                public final boolean LIZ(AbstractC1587520rIx<?> textMessage) {
                    Intrinsics.checkNotNullParameter(textMessage, "textMessage");
                    String strLJJII = textMessage.LJJII();
                    Intrinsics.checkNotNullExpressionValue(strLJJII, "getUserId(...)");
                    if (Intrinsics.areEqual(strLJJII, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                        return false;
                    }
                    T t2 = textMessage.LIZIZ;
                    if (((t2 instanceof IGiftMessage) || (t2 instanceof C1577600r2x) || (t2 instanceof IDoodleGiftMessage)) && this.LIZ) {
                        return true;
                    }
                    if ((t2 instanceof IFansclubMessage) && this.LIZIZ) {
                        IFansclubMessage iFansclubMessage = (IFansclubMessage) t2;
                        if (iFansclubMessage.getAction() == 1 || iFansclubMessage.getAction() == 2) {
                            return true;
                        }
                    }
                    if (t2 instanceof ISocialMessage) {
                        if (this.LIZJ && ((ISocialMessage) t2).getAction() == 3) {
                            return true;
                        }
                        if (this.LIZLLL) {
                            ISocialMessage iSocialMessage = (ISocialMessage) t2;
                            if (iSocialMessage.getAction() == 1 || iSocialMessage.getAction() == 2) {
                                return true;
                            }
                        }
                    }
                    return false;
                }

                {
                    this.LIZ = z;
                    this.LIZIZ = z2;
                    this.LIZJ = z3;
                    this.LIZLLL = z4;
                }
            });
        }
        List<InterfaceC1577290r2S> list4 = this.j;
        final IRoom iRoom3 = this.c;
        ((ArrayList) list4).add(new InterfaceC1577290r2S(iRoom3) { // from class: X.0odW
            public final IRoom LIZ;

            {
                this.LIZ = iRoom3;
            }

            @Override // X.InterfaceC1577290r2S
            public final boolean LIZ(AbstractC1587520rIx<?> textMessage) {
                IBaseUser user;
                IBaseUser owner;
                String idString;
                IRoomIntroMessage iRoomIntroMessage;
                Intrinsics.checkNotNullParameter(textMessage, "textMessage");
                if (textMessage instanceof C1587710rJG) {
                    IRoomIntroMessage iRoomIntroMessage2 = (IRoomIntroMessage) textMessage.LIZIZ;
                    String idString2 = null;
                    if (iRoomIntroMessage2 != null) {
                        user = iRoomIntroMessage2.getUser();
                    } else {
                        user = null;
                    }
                    IRoom iRoom4 = this.LIZ;
                    if (iRoom4 != null) {
                        owner = iRoom4.getOwner();
                    } else {
                        owner = null;
                    }
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (owner != null) {
                        idString2 = owner.getIdString();
                    }
                    if (Intrinsics.areEqual(idString, idString2) && (iRoomIntroMessage = (IRoomIntroMessage) textMessage.LIZIZ) != null) {
                        iRoomIntroMessage.setCurrentUser(owner);
                        return false;
                    }
                    return false;
                }
                return false;
            }
        });
        if (this.w.LJFF) {
            ((ArrayList) this.j).add(new InterfaceC1577290r2S() { // from class: X.0rLl
                @Override // X.InterfaceC1577290r2S
                public final boolean LIZ(AbstractC1587520rIx<?> textMessage) {
                    Intrinsics.checkNotNullParameter(textMessage, "textMessage");
                    if (7 == textMessage.LIZJ && !C1589270rLm.LIZ.getValue().LIZLLL()) {
                        return true;
                    }
                    return false;
                }
            });
        }
        ((ArrayList) this.j).add(new InterfaceC1577290r2S(this) { // from class: X.0rM1
            public final InterfaceC1589460rM5 LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "textMessageGetter");
                this.LIZ = this;
            }

            @Override // X.InterfaceC1577290r2S
            public final boolean LIZ(AbstractC1587520rIx<?> textMessage) {
                T t2;
                Intrinsics.checkNotNullParameter(textMessage, "textMessage");
                if (8 != textMessage.LIZJ || !(textMessage instanceof C1587740rJJ)) {
                    return false;
                }
                if (!C2498109js.LIZ().LJI && ((IInteractivityInjectService) ServiceManager.LJIIJ(IInteractivityInjectService.class)).currentInSubMatchCamera()) {
                    return true;
                }
                C1587740rJJ c1587740rJJ = (C1587740rJJ) textMessage;
                IRoomNoticeMessage iRoomNoticeMessage = (IRoomNoticeMessage) c1587740rJJ.LIZIZ;
                if (!iRoomNoticeMessage.isPassed()) {
                    InterfaceC1589470rM6 interfaceC1589470rM6 = ((C1589580rMH) this.LIZ).f3472t;
                    if (interfaceC1589470rM6 != null) {
                        String reviewFailText = iRoomNoticeMessage.getReviewFailText();
                        C1590640rNz c1590640rNz = (C1590640rNz) interfaceC1589470rM6;
                        DataCenter dataCenter3 = c1590640rNz.LIZ.dataCenter;
                        if (dataCenter3 != null && ((Boolean) dataCenter3.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
                            LiveEnhanceAlertDialog.Builder builder = new LiveEnhanceAlertDialog.Builder(c1590640rNz.LIZ.context);
                            builder.title("审核不通过");
                            builder.content(reviewFailText);
                            builder.rightText("确定");
                            builder.show();
                        }
                    }
                    return true;
                }
                C1589580rMH c1589580rMH = (C1589580rMH) this.LIZ;
                int i = 0;
                while (true) {
                    if (i >= ((ArrayList) c1589580rMH.d).size()) {
                        break;
                    }
                    if (8 == ((AbstractC1587520rIx) ((ArrayList) c1589580rMH.d).get(i)).LIZJ) {
                        AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) ((ArrayList) c1589580rMH.d).get(i);
                        if (abstractC1587520rIx != null && (t2 = abstractC1587520rIx.LIZIZ) != 0 && (t2 instanceof IRoomNoticeMessage)) {
                            IRoomNoticeMessage iRoomNoticeMessage2 = (IRoomNoticeMessage) t2;
                            iRoomNoticeMessage2.setIntro(iRoomNoticeMessage.getIntro());
                            iRoomNoticeMessage2.setUpdate(true);
                            InterfaceC1589470rM6 interfaceC1589470rM62 = ((C1589580rMH) this.LIZ).f3472t;
                            if (interfaceC1589470rM62 != null) {
                                ((C1590640rNz) interfaceC1589470rM62).LIZ(c1587740rJJ);
                            }
                            return true;
                        }
                    } else {
                        i++;
                    }
                }
                InterfaceC1589470rM6 interfaceC1589470rM63 = ((C1589580rMH) this.LIZ).f3472t;
                if (interfaceC1589470rM63 != null) {
                    C1590640rNz c1590640rNz2 = (C1590640rNz) interfaceC1589470rM63;
                    C1590660rO1 c1590660rO1 = c1590640rNz2.LIZ.l;
                    if (c1590660rO1 != null) {
                        PublicScreenPinType type = PublicScreenPinType.ROOM_NOTICE;
                        Intrinsics.checkNotNullParameter(type, "type");
                        InterfaceC1590650rO0 interfaceC1590650rO0 = c1590660rO1.f;
                        if (interfaceC1590650rO0 != null && interfaceC1590650rO0.getType() == type) {
                            c1590640rNz2.LIZ(c1587740rJJ);
                            return true;
                        }
                    }
                }
                return false;
            }
        });
        if (this.w.LIZJ) {
            ((ArrayList) this.j).add(new InterfaceC1577290r2S() { // from class: X.0r2R
                @Override // X.InterfaceC1577290r2S
                public final boolean LIZ(AbstractC1587520rIx<?> textMessage) {
                    T t2;
                    ICommonMessageData baseMessage;
                    InterfaceC1591810rPs roomDataContext;
                    InterfaceC1162204Zt<IRoom> room;
                    IRoom value;
                    IBaseUser owner;
                    Intrinsics.checkNotNullParameter(textMessage, "textMessage");
                    if (!(textMessage instanceof C1587470rIs)) {
                        textMessage = null;
                    }
                    if (textMessage != null && (t2 = textMessage.LIZIZ) != 0 && (baseMessage = t2.getBaseMessage()) != null) {
                        long jLongValue = Long.valueOf(baseMessage.getRoomId()).longValue();
                        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, jLongValue)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null && (owner = value.getOwner()) != null && owner.getSecret() == 1) {
                            return true;
                        }
                    }
                    return false;
                }
            });
        }
        if (LJJJLL()) {
            Object value = PublicScreenABHelper.LJJIFFI.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            zBooleanValue = ((Boolean) value).booleanValue();
        } else {
            Object value2 = PublicScreenABHelper.LJJII.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            zBooleanValue = ((Boolean) value2).booleanValue();
        }
        if (!zBooleanValue) {
            ((ArrayList) this.j).add(new InterfaceC1577290r2S() { // from class: X.0r2m
                @Override // X.InterfaceC1577290r2S
                public final boolean LIZ(AbstractC1587520rIx<?> textMessage) {
                    Intrinsics.checkNotNullParameter(textMessage, "textMessage");
                    T t2 = textMessage.LIZIZ;
                    if ((t2 instanceof IRoomMessage) && Intrinsics.areEqual(((IRoomMessage) t2).getBizScene(), "ecom_order_msg")) {
                        return true;
                    }
                    return false;
                }
            });
        }
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addOnInterceptListener(this);
        }
        if (this.H.LIZ) {
            IRoom iRoom4 = this.c;
            if (iRoom4 == null) {
                userCount = 0;
            } else {
                userCount = iRoom4.getUserCount();
            }
            C1589650rMO c1589650rMO = new C1589650rMO(userCount, this.H);
            this.G = c1589650rMO;
            LJJLJLI(null, null, null, c1589650rMO.LIZIZ);
        }
        ?? r1 = new InterfaceC1590150rNC() { // from class: X.0rMd
            @Override // X.InterfaceC1590150rNC
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1590150rNC
            public final void LIZJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
                C1589610rMK.LIZ.LJIIJ(abstractC1587520rIx);
            }

            @Override // X.InterfaceC1590150rNC
            public final void LIZ(AbstractC1587520rIx<?> abstractC1587520rIx, int i) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            C1589610rMK.LIZ.LJ(abstractC1587520rIx);
                            return;
                        }
                        return;
                    }
                    C1589610rMK.LIZ.LJIJ(abstractC1587520rIx);
                    return;
                }
                C1589610rMK.LIZ.LIZJ(abstractC1587520rIx);
            }
        };
        this.Q = r1;
        AbstractC1590110rN8 abstractC1590110rN8 = (AbstractC1590110rN8) this.z;
        abstractC1590110rN8.getClass();
        ((ArrayList) abstractC1590110rN8.LIZ).add(r1);
        ?? r12 = new InterfaceC1591580rPV() { // from class: X.0rMQ
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:123:0x020d  */
            /* JADX WARN: Removed duplicated region for block: B:147:0x00ee A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:64:0x012e  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0142  */
            /* JADX WARN: Removed duplicated region for block: B:99:0x0198  */
            /* JADX WARN: Type inference failed for: r0v18, types: [T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage, com.ss.ugc.live.sdk.message.data.IMessage] */
            /* JADX WARN: Type inference failed for: r0v28, types: [T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage, com.ss.ugc.live.sdk.message.data.IMessage] */
            /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.util.List] */
            /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
            @Override // X.InterfaceC1591580rPV
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.Object r20) {
                /*
                    Method dump skipped, instructions count: 616
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1589670rMQ.LIZ(java.lang.Object):void");
            }
        };
        this.R = r12;
        AbstractC1589960rMt abstractC1589960rMt = this.y;
        abstractC1589960rMt.getClass();
        ((ArrayList) abstractC1589960rMt.LIZ).add(r12);
        AbstractC1589960rMt abstractC1589960rMt2 = this.y;
        if (abstractC1589960rMt2 instanceof DynamicSpeedMessageUpdaterV2) {
            C1589820rMf c1589820rMf = new C1589820rMf(this);
            DynamicSpeedMessageUpdaterV2 dynamicSpeedMessageUpdaterV2 = (DynamicSpeedMessageUpdaterV2) abstractC1589960rMt2;
            dynamicSpeedMessageUpdaterV2.getClass();
            dynamicSpeedMessageUpdaterV2.LJFF = c1589820rMf;
        }
        this.y.LIZLLL();
        this.z.onLoad();
        PublicScreenStateHelper publicScreenStateHelper = this.C;
        publicScreenStateHelper.g.sendEmptyMessageDelayed(PublicScreenStateHelper.Companion.HandlerMessage.UPDATE_MESSAGE_HEAT_STATE.ordinal(), publicScreenStateHelper.d.LIZ);
        publicScreenStateHelper.g.sendEmptyMessageDelayed(PublicScreenStateHelper.Companion.HandlerMessage.UPDATE_COMMENT_MESSAGE_STATE.ordinal(), publicScreenStateHelper.e.LIZ);
        publicScreenStateHelper.g.sendEmptyMessageDelayed(PublicScreenStateHelper.Companion.HandlerMessage.UPDATE_INDIVIDUAL_PRIORITY_STATE.ordinal(), publicScreenStateHelper.f.LIZ);
        if (publicScreenStateHelper.c.LIZ) {
            TransmitHandler transmitHandler = publicScreenStateHelper.g;
            int iOrdinal = PublicScreenStateHelper.Companion.HandlerMessage.UPDATE_CHAT_MESSAGE_COUNT.ordinal();
            int i = publicScreenStateHelper.c.LJ;
            if (i <= 0) {
                i = 5;
            }
            transmitHandler.sendEmptyMessageDelayed(iOrdinal, i * 1000);
        }
        this.h = false;
        this.mDataCenter.observe("data_room_comment_status", this);
        this.mDataCenter.observe("data_push_to_public_screen_open_platfrom_message", this);
        this.mDataCenter.observe("data_is_in_float_mode", this);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI(X.AbstractC1587520rIx r9) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1589580rMH.LJJJJLI(X.0rIx):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LJJJLZIJ(X.AbstractC1587520rIx r22) {
        /*
            Method dump skipped, instructions count: 1001
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1589580rMH.LJJJLZIJ(X.0rIx):boolean");
    }

    public final void LJL(List<? extends AbstractC1587520rIx<? extends IBaseLiveMessage>> list) {
        long j;
        int i;
        int size;
        InterfaceC1579380r5p interfaceC1579380r5pFK;
        T t2;
        long userEnterTipType;
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<? extends AbstractC1587520rIx<? extends IBaseLiveMessage>> it = list.iterator();
        while (true) {
            j = 0;
            if (!it.hasNext()) {
                break;
            }
            AbstractC1587520rIx<? extends IBaseLiveMessage> next = it.next();
            if (next.LJIILLIIL.longValue() > 0) {
                C1591380rPB.LIZ(PSRealtimeIndicatorNode.AsyncRendConsume, System.currentTimeMillis() - next.LJIILLIIL.longValue());
            }
        }
        Iterator<? extends AbstractC1587520rIx<? extends IBaseLiveMessage>> it2 = list.iterator();
        while (true) {
            i = 0;
            if (!it2.hasNext()) {
                break;
            }
            AbstractC1587520rIx<? extends IBaseLiveMessage> next2 = it2.next();
            if (next2 != null) {
                TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
                new AObjectS511S0100000_32(next2, 10);
                DataCenter dataCenter = this.mDataCenter;
                if (dataCenter != null) {
                    boolean zBooleanValue = ((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
                    List<String> list2 = C0ACD.LIZ;
                    if ((next2 instanceof C1587630rJ8) && (t2 = next2.LIZIZ) != 0) {
                        if (zBooleanValue) {
                            userEnterTipType = ((IMemberMessage) t2).getAnchorEnterTipType();
                        } else {
                            userEnterTipType = ((IMemberMessage) t2).getUserEnterTipType();
                        }
                        String str = ProfileManager.VERSION;
                        if (userEnterTipType == 6) {
                            HashMap map = new HashMap();
                            map.put(PushMessageHelper.MESSAGE_TYPE, "share");
                            if (!zBooleanValue) {
                                str = "0";
                            }
                            map.put("is_anchor", str);
                            MiddlewareLiveLogger.inst().sendLog("livesdk_special_enter_room_message_show", map, IRoom.class, C274780Aj3.class);
                        } else {
                            Long lValueOf = Long.valueOf(userEnterTipType);
                            long jLongValue = lValueOf.longValue();
                            if (jLongValue > j && jLongValue < C0ACD.LIZ.size()) {
                                long jLongValue2 = lValueOf.longValue();
                                HashMap map2 = new HashMap();
                                map2.put("info_type", C0ACD.LIZ.get((int) jLongValue2));
                                if (!zBooleanValue) {
                                    str = "0";
                                }
                                map2.put("is_anchor", str);
                                MiddlewareLiveLogger.inst().sendLog("livesdk_enter_room_relation_show", map2, IRoom.class, C274780Aj3.class);
                            }
                        }
                    }
                }
                if (LJJJLZIJ(next2)) {
                    if (!LJJZZI(next2)) {
                        i = 2;
                        arrayList2.add(next2);
                    }
                } else if (!LJJZZIII(next2)) {
                    i = 1;
                    arrayList.add(next2);
                }
            }
            TextMessageTracer textMessageTracer2 = TextMessageTracer.LIZ;
            new AObjectS87S0101000_32(next2, i, 1);
            j = 0;
        }
        C1589950rMs c1589950rMs = this.P;
        if (c1589950rMs != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (arrayList2.size() > 0) {
                C1589790rMc c1589790rMc = c1589950rMs.LIZ.k;
                if (c1589790rMc.LJI.LIZ() && (c1589790rMc.LJIIIIZZ == -1 || System.currentTimeMillis() - c1589790rMc.LJIIIIZZ >= c1589790rMc.LJII.intValue())) {
                    c1589790rMc.LJIIIIZZ = System.currentTimeMillis();
                    AbstractC1587520rIx<?> abstractC1587520rIx = (AbstractC1587520rIx) arrayList2.get(0);
                    C1589790rMc c1589790rMc2 = c1589950rMs.LIZ.k;
                    T t3 = abstractC1587520rIx.LIZIZ;
                    C1577870r3O c1577870r3O = c1589790rMc2.LJI;
                    if (t3 == 0) {
                        c1577870r3O.getClass();
                    } else {
                        c1577870r3O.LIZIZ = t3;
                        c1577870r3O.LIZJ = System.currentTimeMillis();
                    }
                    new AObjectS511S0100000_32(abstractC1587520rIx, 12);
                    C1589580rMH c1589580rMH = c1589950rMs.LIZ;
                    if (c1589580rMH.h && ((ArrayList) c1589580rMH.d).size() > 0) {
                        int size2 = ((ArrayList) c1589950rMs.LIZ.d).size() - 1;
                        ((ArrayList) c1589950rMs.LIZ.d).remove(size2);
                        ((ArrayList) c1589950rMs.LIZ.d).add(size2, abstractC1587520rIx);
                        if (c1589950rMs.LIZ.getViewInterface() != null && c1589950rMs.LIZ.getViewInterface().isShow()) {
                            c1589950rMs.LIZ.getViewInterface().mP0(size2, jCurrentTimeMillis);
                        }
                        c1589950rMs.LIZ.k.getClass();
                    } else {
                        int size3 = ((ArrayList) c1589950rMs.LIZ.d).size();
                        ((ArrayList) c1589950rMs.LIZ.d).add(size3, abstractC1587520rIx);
                        if (c1589950rMs.LIZ.getViewInterface() != null && c1589950rMs.LIZ.getViewInterface().isShow()) {
                            c1589950rMs.LIZ.getViewInterface().dP(size3, 1, jCurrentTimeMillis);
                        }
                        c1589950rMs.LIZ.k.getClass();
                        c1589950rMs.LIZ.h = true;
                    }
                    c1589950rMs.LIZ.getClass();
                    C1589610rMK.LIZ.LJIIZILJ(abstractC1587520rIx);
                    InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(c1589950rMs.LIZ.mDataCenter, null);
                    if (interfaceC1583400rCJLIZ != null && (interfaceC1579380r5pFK = interfaceC1583400rCJLIZ.FK()) != null) {
                        interfaceC1579380r5pFK.LIZIZ(abstractC1587520rIx);
                    }
                    c1589950rMs.LIZ.LJJLIIIIJ(abstractC1587520rIx, ShowArea.Fold);
                } else {
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        C1589580rMH c1589580rMH2 = c1589950rMs.LIZ;
                        AbstractC1587520rIx<?> abstractC1587520rIx2 = (AbstractC1587520rIx) arrayList2.get(i2);
                        c1589580rMH2.getClass();
                        C1589610rMK.LIZ.LJIILIIL(abstractC1587520rIx2);
                        TextMessageTracer textMessageTracer3 = TextMessageTracer.LIZ;
                        new AObjectS511S0100000_32(abstractC1587520rIx2, 11);
                    }
                }
            }
            if (arrayList.size() > 0) {
                C1589580rMH c1589580rMH3 = c1589950rMs.LIZ;
                if (c1589580rMH3.h) {
                    C1589790rMc c1589790rMc3 = c1589580rMH3.k;
                    c1589790rMc3.getClass();
                    if (System.currentTimeMillis() - c1589790rMc3.LJIIIIZZ >= c1589790rMc3.LJII.intValue() && c1589790rMc3.LJI.LIZ() && ((ArrayList) c1589950rMs.LIZ.d).size() > 0) {
                        int size4 = ((ArrayList) c1589950rMs.LIZ.d).size() - 1;
                        ((ArrayList) c1589950rMs.LIZ.d).remove(size4);
                        if (c1589950rMs.LIZ.getViewInterface() != null) {
                            c1589950rMs.LIZ.getViewInterface().th1(size4, false);
                        }
                        C1589580rMH c1589580rMH4 = c1589950rMs.LIZ;
                        c1589580rMH4.k.LJIIIIZZ = -1L;
                        c1589580rMH4.h = false;
                    }
                }
                InterfaceC1579380r5p interfaceC1579380r5pFK2 = null;
                InterfaceC1583400rCJ interfaceC1583400rCJLIZ2 = C1674706aM.LIZ(c1589950rMs.LIZ.mDataCenter, null);
                if (interfaceC1583400rCJLIZ2 != null) {
                    interfaceC1579380r5pFK2 = interfaceC1583400rCJLIZ2.FK();
                }
                C1589580rMH c1589580rMH5 = c1589950rMs.LIZ;
                if (c1589580rMH5.h && ((ArrayList) c1589580rMH5.d).size() > 0) {
                    size = ((ArrayList) c1589950rMs.LIZ.d).size() - 1;
                } else {
                    size = ((ArrayList) c1589950rMs.LIZ.d).size();
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((ArrayList) c1589950rMs.LIZ.d).add(size + i3, arrayList.get(i3));
                    if (interfaceC1579380r5pFK2 != null) {
                        interfaceC1579380r5pFK2.LIZIZ((AbstractC1587520rIx) arrayList.get(i3));
                    }
                    c1589950rMs.LIZ.LJJLIIIIJ((AbstractC1587520rIx) arrayList.get(i3), ShowArea.Scroll);
                }
                if (c1589950rMs.LIZ.getViewInterface() != null && c1589950rMs.LIZ.getViewInterface().isShow()) {
                    c1589950rMs.LIZ.getViewInterface().dP(size, arrayList.size(), jCurrentTimeMillis);
                    c1589950rMs.LIZ.getViewInterface().E61(arrayList.size());
                }
                while (i < arrayList.size()) {
                    C1589580rMH c1589580rMH6 = c1589950rMs.LIZ;
                    AbstractC1587520rIx<?> abstractC1587520rIx3 = (AbstractC1587520rIx) arrayList.get(i);
                    c1589580rMH6.getClass();
                    C1589610rMK.LIZ.LJIILLIIL(abstractC1587520rIx3);
                    i++;
                }
            }
            LJJLJ(((ArrayList) this.d).size());
        }
    }

    @Override // X.InterfaceC1588610rKi
    public final AbstractC1587520rIx<?> LJIIL(Function1<? super AbstractC1587520rIx<?>, Boolean> function1, IntRange intRange) {
        int iLJJIJ = LJJIJ(function1, intRange);
        if (iLJJIJ < 0) {
            return null;
        }
        return (AbstractC1587520rIx) ((ArrayList) this.d).get(iLJJIJ);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener
    public final void onIntercept(IMessage iMessage, String str) {
        AbstractC1587520rIx<?> abstractC1587520rIxLJI;
        if ((iMessage instanceof IBaseLiveMessage) && (abstractC1587520rIxLJI = C1587660rJB.LJI((IBaseLiveMessage) iMessage, LJJJJZI().LJIIL, this.c)) != null) {
            LJLI(abstractC1587520rIxLJI);
        }
    }

    @Override // X.InterfaceC1588610rKi
    public final void LIZJ(Function1<? super AbstractC1587520rIx<?>, Boolean> function1, Function2<? super AbstractC1587520rIx<?>, ? super Integer, Unit> function2) {
        for (int i = 0; i < ((ArrayList) this.d).size(); i++) {
            if (function1.invoke(((ArrayList) this.d).get(i)).booleanValue()) {
                function2.invoke(((ArrayList) this.d).get(i), Integer.valueOf(i));
                LJJLIIIJ(i);
            }
        }
    }

    @Override // X.InterfaceC1588610rKi
    public final void LJII(Function1<? super AbstractC1587520rIx<?>, Boolean> function1, Function1<? super AbstractC1587520rIx<?>, Unit> function12) {
        int size = ((ArrayList) this.d).size();
        do {
            size--;
            if (size < 0) {
                return;
            }
        } while (!function1.invoke(((ArrayList) this.d).get(size)).booleanValue());
        function12.invoke(((ArrayList) this.d).get(size));
        LJJLIIIJ(size);
    }

    @Override // X.InterfaceC1590720rO7
    public final void LJJII(AbstractC1587520rIx abstractC1587520rIx, int i) {
        if (abstractC1587520rIx == null) {
            return;
        }
        if (i <= ((ArrayList) this.d).size() && i >= 0) {
            ((ArrayList) this.d).add(i, abstractC1587520rIx);
            InterfaceC1589810rMe viewInterface = getViewInterface();
            if (viewInterface != null) {
                viewInterface.dP(i, 1, 0L);
                return;
            }
            return;
        }
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insert message to show list error, index is ");
        sb.append(i);
        sb.append(", size is ");
        sb.append(((ArrayList) this.d).size());
        TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1588610rKi
    public final int LJJIJ(Function1<? super AbstractC1587520rIx<?>, Boolean> function1, IntRange intRange) {
        int iMax;
        int iMax2;
        if (intRange.getFirst() == -1) {
            iMax = 0;
        } else {
            iMax = Math.max(Math.min(intRange.getFirst(), ((ArrayList) this.d).size()), 0);
        }
        if (intRange.getLast() == -1) {
            iMax2 = ((ArrayList) this.d).size();
        } else {
            iMax2 = Math.max(Math.min(intRange.getLast(), ((ArrayList) this.d).size()), 0);
        }
        while (iMax < iMax2) {
            if (function1.invoke(((ArrayList) this.d).get(iMax)).booleanValue()) {
                return iMax;
            }
            iMax++;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJL(com.bytedance.android.live.base.model.message.IBaseLiveMessage r9, long r10) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1589580rMH.LJJJJL(com.bytedance.android.live.base.model.message.IBaseLiveMessage, long):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x01b3, code lost:
    
        if (com.bytedance.android.livesdk.config.PerformanceTestSettings.TEST_DISABLE_COMMENT_AREA.getValue().booleanValue() != false) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJLLLLLLLZ(com.ss.ugc.live.sdk.message.data.IMessage r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1589580rMH.LJJLIIIJLLLLLLLZ(com.ss.ugc.live.sdk.message.data.IMessage, boolean):void");
    }

    public final void LJJJJZ(AbstractC1587520rIx absTextMessage, boolean z, boolean z2) {
        InterfaceC1702406ep<InterfaceC1587000rI7> interfaceC1702406epC61;
        InterfaceC1587000rI7 value;
        if (((ArrayList) this.d).size() >= 200) {
            ((ArrayList) this.d).subList(0, 70).clear();
            if (getViewInterface() != null && getViewInterface().isShow()) {
                getViewInterface().va(70);
            }
            boolean z3 = C1587820rJR.LIZ;
            InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
            if (interfaceC1583400rCJLJ != null && (interfaceC1702406epC61 = interfaceC1583400rCJLJ.c61()) != null && (value = interfaceC1702406epC61.getValue()) != null) {
                value.hidePanel();
            }
            this.v = true;
        }
        if (!LJJJLZIJ(absTextMessage)) {
            this.K = System.currentTimeMillis();
        }
        LJJLIIIJL(absTextMessage);
        if (!z) {
            C1591960rQ7 c1591960rQ7 = this.s;
            c1591960rQ7.getClass();
            Intrinsics.checkNotNullParameter(absTextMessage, "absTextMessage");
            ((LinkedList) c1591960rQ7.LJ).add(absTextMessage);
            if (z2) {
                this.s.LIZ();
            }
            TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
            new AObjectS511S0100000_32(absTextMessage, 9);
            return;
        }
        if (absTextMessage != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(absTextMessage);
            LJL(arrayList);
        }
        TextMessageTracer textMessageTracer2 = TextMessageTracer.LIZ;
        new AObjectS39S0000000_32(67);
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [X.0rMI] */
    public C1589580rMH(IPSMessageRepoManager iPSMessageRepoManager, DynamicSpeedMessageUpdaterV2 dynamicSpeedMessageUpdaterV2, AbstractC1590110rN8 abstractC1590110rN8, C1589640rMN c1589640rMN) {
        C1589860rMj c1589860rMj;
        int iHashCode;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TransTextMessagePresenter_<init>_mMainHandler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.r = transmitHandler2;
        this.v = false;
        this.x = ((IRoomContextService) ServiceManager.getService(IRoomContextService.class)).getRoomDataContext(null, 0L);
        this.D = true;
        this.E = new HashSet();
        this.F = new C1589780rMb();
        C1590390rNa c1590390rNaLJIIIIZZ = PublicScreenABHelper.LJIIIIZZ(LJJJLL());
        if (LJJJLL()) {
            Object value = PublicScreenABHelper.LJIJI.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            c1589860rMj = (C1589860rMj) value;
        } else {
            Object value2 = PublicScreenABHelper.LJIJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            c1589860rMj = (C1589860rMj) value2;
        }
        this.H = c1589860rMj;
        this.f3469J = false;
        this.K = 0L;
        this.L = 0L;
        this.M = false;
        this.N = null;
        this.f3470O = PublicScreenABHelper.LJIIIIZZ(LJJJLL()).LJFF;
        this.P = new C1589950rMs(this);
        this.S = false;
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransTextMessagePresenter create, this is ");
        sb.append(hashCode());
        sb.append(", repo is ");
        sb.append(iPSMessageRepoManager.hashCode());
        sb.append(", updater is ");
        if (dynamicSpeedMessageUpdaterV2 != null) {
            iHashCode = dynamicSpeedMessageUpdaterV2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(", buffer is ");
        sb.append(abstractC1590110rN8 != null ? abstractC1590110rN8.hashCode() : 0);
        sb.append(", config is ");
        sb.append(c1589640rMN.hashCode());
        TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
        this.w = c1589640rMN;
        C1588840rL5 c1588840rL5 = C1588840rL5.LIZ;
        C1591960rQ7 c1591960rQ7 = new C1591960rQ7(c1589640rMN, transmitHandler2, new AObjectS323S0100000_32(this, 45));
        this.s = c1591960rQ7;
        c1591960rQ7.LJFF = true;
        this.y = dynamicSpeedMessageUpdaterV2;
        this.z = abstractC1590110rN8;
        this.A = iPSMessageRepoManager;
        this.B = new IPSMessageRepoManager.Listener() { // from class: X.0rMI
            @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager.Listener
            public final void onMessage(IMessage iMessage) {
                this.LIZ.LJJLIIIJLLLLLLLZ(iMessage, false);
            }

            @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager.Listener
            public void onRepoEvent(IPSMessageRepoManager.Listener.Event event) {
                if (event == IPSMessageRepoManager.Listener.Event.PAUSE || event == IPSMessageRepoManager.Listener.Event.UPDATE) {
                    this.LIZ.z.clearAll();
                }
            }

            @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager.Listener
            public final void LIZ(List<? extends IMessage> list) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("use backend top message, num：");
                ArrayList arrayList = (ArrayList) list;
                sb2.append(arrayList.size());
                ALogger.i("PS_BACKEND_TOP_MESSAGE", StringBuilderCache.release(sb2));
                C1591350rP8.LIZ.getClass();
                C1591360rP9 c1591360rP9 = C1591350rP8.LIZIZ;
                if (c1591360rP9 != null) {
                    C1591370rPA.LIZLLL(PSRoomStatValueNode.ReceiveBackendTopMsgCostTime, System.currentTimeMillis() - c1591360rP9.LIZJ);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    IMessage iMessage = (IMessage) it.next();
                    if (!C1588460rKT.LIZJ(iMessage)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("top msg not mark. msg id ：");
                        sb3.append(iMessage.getMessageId());
                        sb3.append("msg method: ");
                        sb3.append(iMessage.getMessageMethod());
                        ALogger.e("PS_BACKEND_TOP_MESSAGE", StringBuilderCache.release(sb3));
                    }
                    this.LIZ.LJJLIIIJLLLLLLLZ(iMessage, true);
                }
                C1591370rPA.LIZ(PSRoomStatDescNode.PublicScreenReceiveFirstMessageType, "backend_top");
                this.LIZ.F.LIZIZ(PSFirstMessageType.BACKEND_TOP);
            }

            @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager.Listener
            public final void onFirstMessage(List<? extends IMessage> list, boolean z) throws JSONException {
                String str;
                IBaseLiveMessage iBaseLiveMessage;
                Map<String, String> messageExtra;
                C1589580rMH c1589580rMH = this.LIZ;
                c1589580rMH.getClass();
                if (list != null && !list.isEmpty()) {
                    if (C1674706aM.LIZ(c1589580rMH.mDataCenter, null) != null) {
                        if (c1589580rMH.F.LIZ(PSFirstMessageType.BACKEND_TOP)) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                IMessage iMessage = (IMessage) obj;
                                if ((iMessage instanceof IBaseLiveMessage) && (iBaseLiveMessage = (IBaseLiveMessage) iMessage) != null && (messageExtra = iBaseLiveMessage.getMessageExtra()) != null) {
                                    str = messageExtra.get("top_message");
                                } else {
                                    str = null;
                                }
                                if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                                    arrayList.add(obj);
                                }
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("realtime filter top message num：");
                            sb2.append(list.size() - arrayList.size());
                            ALogger.i("PS_BACKEND_TOP_MESSAGE", StringBuilderCache.release(sb2));
                            list = arrayList;
                        }
                        C1589660rMP value3 = C1674706aM.LIZ(c1589580rMH.mDataCenter, null).vO().getValue();
                        c1589580rMH.u = value3;
                        if (value3 != null) {
                            value3.LIZ.LIZIZ = z;
                            PsFirstFetchMsgBatchHelper psFirstFetchMsgBatchHelper = c1589580rMH.N;
                            if (psFirstFetchMsgBatchHelper != null) {
                                psFirstFetchMsgBatchHelper.LIZLLL(c1589580rMH.mDataCenter, list);
                            }
                            if (!C1591610rPY.LIZ()) {
                                Iterator<? extends IMessage> it = list.iterator();
                                while (it.hasNext()) {
                                    c1589580rMH.LJJLIIIJLLLLLLLZ(it.next(), true);
                                }
                                if (!c1589580rMH.D) {
                                    c1589580rMH.LJJL(false);
                                }
                                c1589580rMH.LJJLIIIJILLIZJL();
                                PsFirstFetchMsgBatchHelper psFirstFetchMsgBatchHelper2 = c1589580rMH.N;
                                if (psFirstFetchMsgBatchHelper2 != null) {
                                    psFirstFetchMsgBatchHelper2.LIZ(c1589580rMH.y, c1589580rMH.z.LIZIZ());
                                    return;
                                }
                                return;
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onReceiveFirstMessage message count: ");
                            sb3.append(list.size());
                            ALogger.i("HISTORY_COMMENT_TAG", StringBuilderCache.release(sb3));
                            if (!PsMsgAggregateABUtils.LIZ(c1589580rMH.mDataCenter)) {
                                c1589580rMH.u.LIZJ(list);
                            }
                            C2047107tK c2047107tK = new C2047107tK();
                            for (IMessage iMessage2 : list) {
                                if (iMessage2 instanceof ICommonChatMessage) {
                                    ICommonChatMessage iCommonChatMessage = (ICommonChatMessage) iMessage2;
                                    if (iCommonChatMessage.isFirstFetchShowMessage() || (iCommonChatMessage.getOrInitPublicAreaCommon().isFirstAggregateHistoryMessage() && C1591610rPY.LIZ())) {
                                        c1589580rMH.LJJLIIIJLLLLLLLZ(iMessage2, true);
                                        Map<String, String> messageExtra2 = iCommonChatMessage.getMessageExtra();
                                        if (messageExtra2 != null && messageExtra2.get("history_comment_type") != null) {
                                            String str2 = messageExtra2.get("history_comment_type");
                                            if (LiveAudienceAvatarConfig.DEFAULT.equals(str2)) {
                                                c2047107tK.LIZ(LiveAudienceAvatarConfig.DEFAULT);
                                            } else if ("personal".equals(str2)) {
                                                c2047107tK.LIZ("personal");
                                            } else if (!TextUtils.isEmpty(str2)) {
                                                c2047107tK.LIZ(str2);
                                            }
                                        }
                                    } else {
                                        c1589580rMH.u.LIZ(iCommonChatMessage);
                                    }
                                } else {
                                    if (iMessage2 instanceof IRoomMessage) {
                                        IPinMessage iPinMessage = (IPinMessage) iMessage2;
                                        if (iPinMessage.getBuriedPoint() != null) {
                                            String str3 = iPinMessage.getBuriedPoint().get("history_chat_aggre_pattern");
                                            if ("general_similar".equals(str3)) {
                                                c2047107tK.LIZ("low_quality_group");
                                            } else if ("interested_ecom_goods".equals(str3)) {
                                                c2047107tK.LIZ("ecom_group");
                                            } else {
                                                String str4 = iPinMessage.getBuriedPoint().get("hist_msg_scene");
                                                if (str4 != null && !TextUtils.isEmpty(str4)) {
                                                    c2047107tK.LIZ(str4);
                                                }
                                            }
                                        }
                                    }
                                    c1589580rMH.LJJLIIIJLLLLLLLZ(iMessage2, true);
                                }
                            }
                            C1589580rMH.LJJLL(c2047107tK);
                            c1589580rMH.F.LIZIZ(PSFirstMessageType.HISTORY);
                            c1589580rMH.LJJLIIIJILLIZJL();
                            if (!c1589580rMH.D) {
                                c1589580rMH.LJJL(false);
                            }
                            c1589580rMH.u.LIZIZ();
                            PsFirstFetchMsgBatchHelper psFirstFetchMsgBatchHelper3 = c1589580rMH.N;
                            if (psFirstFetchMsgBatchHelper3 != null) {
                                psFirstFetchMsgBatchHelper3.LIZ(c1589580rMH.y, c1589580rMH.z.LIZIZ());
                            }
                            if (!PsMsgAggregateABUtils.LIZJ(c1589580rMH.mDataCenter)) {
                                C1590810rOG.LIZ(c1589580rMH.y, c1589580rMH.z.LJIIJ());
                            }
                            if (c1589580rMH.getViewInterface() != null && c1589580rMH.getViewInterface().isShow()) {
                                c1589580rMH.getViewInterface().uf1();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                InteractivityMonitor.Event event = InteractivityMonitor.Event.IMFirstMessageEmpty;
                IRoom iRoom = c1589580rMH.c;
                Intrinsics.checkNotNullParameter(event, "event");
                InteractivityMonitor.LIZIZ(event, iRoom, 1, null, 24);
            }
        };
        this.C = new PublicScreenStateHelper(abstractC1590110rN8, new C1589930rMq(this), new SettingKey<C1589940rMr>() { // from class: X.0rMp
            {
                new C1589940rMr();
                new C1589940rMr();
            }
        }.getValue(), C04VT.LIZ.getValue().intValue(), c1590390rNaLJIIIIZZ, c1589860rMj);
    }
}
