package X;

import Y.AConsumerS119S0100000_32;
import Y.AConsumerS189S0000000_32;
import Y.AConsumerS1S0200200_32;
import Y.AConsumerS283S0200000_32;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IRoomVerifyMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.profit.privilege.model.danmu.SendPrivilegeBarrageArgs;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.model.IChatResult;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.event.ISendCommentEvent;
import com.bytedance.android.livesdk.event.ImageRelatedInfo;
import com.bytedance.android.livesdk.event.ImageSendInfo;
import com.bytedance.android.livesdk.event.MentionInfo;
import com.bytedance.android.livesdk.event.MentionSendInfo;
import com.bytedance.android.livesdk.event.SendAudioEvent;
import com.bytedance.android.livesdk.event.SendBarrageEvent;
import com.bytedance.android.livesdk.event.SendCommentResult;
import com.bytedance.android.livesdk.event.SendInfoToJsonList;
import com.bytedance.android.livesdk.event.SendOGCFixedEmojiEvent;
import com.bytedance.android.livesdk.event.SendSubscribeEmojiEvent;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.comment.CommentApi;
import com.bytedance.android.livesdk.interactivity.api.comment.data.AudioChatResult;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.InputValueNode;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityRoom;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityRoomAuthStatus;
import com.bytedance.android.livesdk.interactivity.textmessage.message.AudioChatUpdateMessage;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle;
import com.bytedance.android.livesdkapi.depend.model.live.LowPcuGuideData;
import com.bytedance.android.livesdkapi.message.MessageIdentity;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0r14, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576430r14 extends WidgetPresenter<InterfaceC1576300r0r> implements OnMessageListener {
    public int e;
    public IRoom f;
    public CompositeDisposable j;
    public boolean c = true;
    public boolean d = true;
    public boolean g = true;
    public final C1576500r1B h = new SettingKey<C1576500r1B>() { // from class: X.0r1A
        {
            new C1576500r1B();
            new C1576500r1B();
        }
    }.getValue();
    public long i = 0;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        super.detachView();
        CompositeDisposable compositeDisposable = this.j;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.f = null;
        this.j = null;
    }

    public static void LJJJLL(int i) {
        if (i == 0) {
            C1673506aA.LJFF().LIZ(ToolbarButton.DIVIDER.extended());
        } else {
            C1673506aA.LJFF().LJ(ToolbarButton.DIVIDER.extended());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1576300r0r interfaceC1576300r0r) {
        boolean zBooleanValue;
        Boolean boolIsAnchor;
        super.attachView((C1576430r14) interfaceC1576300r0r);
        this.f = (IRoom) this.mDataCenter.get("data_room");
        this.c = true;
        this.d = true;
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener("WebcastRoomVerifyMessage", this);
            if (C1414470mnq.LIZ.getValue().booleanValue()) {
                this.mMessageManager.addMessageListener(MessageType.LOW_PCU_GUIDE.getWsMethod(), this);
            }
        }
        CompositeDisposable compositeDisposable = this.j;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        CompositeDisposable compositeDisposable2 = new CompositeDisposable();
        this.j = compositeDisposable2;
        compositeDisposable2.add(RxBus.LIZJ().LIZIZ(ISendCommentEvent.class).subscribe(new AConsumerS119S0100000_32(this, 303)));
        C1580630r7q c1580630r7qLJFF = C1578090r3k.LJFF();
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (boolIsAnchor = iRoomContextService.getRoomDataContext(this.mDataCenter, 0L).isAnchor()) != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (c1580630r7qLJFF != null && !zBooleanValue) {
            this.j.add(c1580630r7qLJFF.al1().LJ.subscribe(new AConsumerS189S0000000_32(3)));
        }
    }

    public final void LJJJLZIJ(int i) {
        boolean z;
        boolean z2;
        if (((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).enableToolbarFastGiftOptimize()) {
            return;
        }
        DataCenter dataCenter = this.mDataCenter;
        boolean z3 = true;
        if (dataCenter != null) {
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            dataCenter.lambda$put$1("data_room_gift_status", Boolean.valueOf(z2));
        }
        IRoom iRoom = this.f;
        if (iRoom != null && iRoom.getRoomAuthStatus() != null && !this.f.getRoomAuthStatus().isEnableGift() && this.f.getAnchorAbValue("gift_hide_tip") != null && this.f.getAnchorAbValue("gift_hide_tip").equals("2")) {
            final String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1193b2);
            if (this.f.getRoomImInfo() != null && !TextUtils.isEmpty(this.f.getRoomImInfo().hideGiftMessage)) {
                strLJJIII = this.f.getRoomImInfo().hideGiftMessage;
            }
            if (C1578100r3l.LIZ(this.mDataCenter) != null) {
                C1578100r3l.LIZ(this.mDataCenter).LIZ(new Function1() { // from class: X.0o0G
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String str = strLJJIII;
                        ((InterfaceC1585630rFu) obj).Y8(C1578450r4K.LIZ(null, PSMessageAction.SYSTEM, PublicScreenConfig$MessageModelType.DISABLE_GIFT_NOTICE, null, null, str, false, false, false));
                        return null;
                    }
                });
            }
        }
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        C1933207ax c1933207ax = new C1933207ax(z);
        C1673506aA.LIZ().LIZLLL(ToolbarButton.GIFT, c1933207ax);
        if (!this.f.isMediaRoom()) {
            C1673506aA.LIZ().LIZLLL(ToolbarButton.FAST_GIFT, c1933207ax);
            return;
        }
        if (i != 0) {
            z3 = false;
        }
        if (Boolean.valueOf(z3).booleanValue()) {
            C1673506aA.LJFF().LIZ(ToolbarButton.FAST_GIFT.extended());
        } else {
            C1673506aA.LIZ().LJ(ToolbarButton.FAST_GIFT.extended());
        }
    }

    public final void LJJL(SendSubscribeEmojiEvent sendSubscribeEmojiEvent) {
        InterfaceC1575530qzc value;
        CommentFlowContext commentFlowContext;
        C1578240r3z.LIZJ("subscribe");
        Object commentFlowContext2 = null;
        if (C1674706aM.LIZ(this.mDataCenter, null) != null && C1674706aM.LIZ(this.mDataCenter, null).Dr().getValue() != null && (value = C1674706aM.LIZ(this.mDataCenter, null).Dr().getValue()) != null && value.mW0()) {
            if (sendSubscribeEmojiEvent != null) {
                commentFlowContext2 = sendSubscribeEmojiEvent.getCommentFlowContext();
            }
            if (!(commentFlowContext2 instanceof CommentFlowContext) || (commentFlowContext = (CommentFlowContext) commentFlowContext2) == null || !C1576120r0Z.LIZ(commentFlowContext)) {
                C1478810oTc.LIZIZ(((IWidget) getViewInterface()).getContext(), value.ry());
                return;
            }
        }
        if (this.j != null && this.d && C1635900sYz.LJIIJJI() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.j.add(C1635900sYz.LJIIJJI().WQ0(sendSubscribeEmojiEvent.getType(), sendSubscribeEmojiEvent.getEmojiId(), sendSubscribeEmojiEvent.getArgs()).subscribe(new AConsumerS1S0200200_32(this, SystemClock.uptimeMillis(), jCurrentTimeMillis, sendSubscribeEmojiEvent, 1), new AConsumerS283S0200000_32(this, sendSubscribeEmojiEvent, 4)));
            return;
        }
        RxBus.LIZJ().LIZ(new SendCommentResult(sendSubscribeEmojiEvent, false));
    }

    public final void LJJJZ(SendOGCFixedEmojiEvent sendOGCFixedEmojiEvent) {
        Long lValueOf;
        C04W4 c04w4;
        Long value;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        C1578240r3z.LIZJ("ogc_fixed");
        if (this.j != null && this.d) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jUptimeMillis = SystemClock.uptimeMillis();
            CompositeDisposable compositeDisposable = this.j;
            DataCenter dataCenter = this.mDataCenter;
            long emojiId = sendOGCFixedEmojiEvent.getEmojiId();
            CommentApi commentApi = (CommentApi) LiveClient.get().getService(CommentApi.class);
            Pair[] pairArr = new Pair[4];
            int i = 2;
            InterfaceC1591810rPs roomDataContext = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(dataCenter, 0L);
            IRoom value3 = null;
            if (roomDataContext != null && (room = roomDataContext.getRoom()) != null && (value2 = room.getValue()) != null) {
                lValueOf = Long.valueOf(value2.getRoomId());
            } else {
                lValueOf = null;
            }
            pairArr[0] = TuplesKt.to("room_id", String.valueOf(lValueOf));
            pairArr[1] = TuplesKt.to("emoji_id", String.valueOf(emojiId));
            pairArr[2] = TuplesKt.to("type", "3");
            pairArr[3] = TuplesKt.to(Scene.SCENE_SERVICE, ProfileManager.VERSION);
            HashMap map = new HashMap(MapsKt__MapsKt.mapOf(pairArr));
            InterfaceC1591810rPs roomDataContext2 = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(dataCenter, 0L);
            if (roomDataContext2 != null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                InterfaceC1162204Zt<C04W4> interfaceC1162204ZtQ9 = roomDataContext2.q9();
                if (interfaceC1162204ZtQ9 == null || (c04w4 = interfaceC1162204ZtQ9.getValue()) == null) {
                    c04w4 = new C04W4(0L, 0L);
                }
                long j = c04w4.LIZ + (jCurrentTimeMillis2 - c04w4.LIZIZ);
                InterfaceC1162204Zt<Long> cameraId = roomDataContext2.getCameraId();
                if (cameraId != null) {
                    value = cameraId.getValue();
                } else {
                    value = null;
                }
                InterfaceC1162204Zt<IRoom> room2 = roomDataContext2.getRoom();
                if (room2 != null) {
                    value3 = room2.getValue();
                }
                long jLIZ = C1576750r1a.LIZ(value3);
                if (!roomDataContext2.x0()) {
                    i = 1;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("episode_id", jLIZ);
                jSONObject.put("stage", i);
                map.put("flow_time", String.valueOf(j));
                map.put("camera_id", String.valueOf(value));
                map.put("episode_info_str", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    Object value4 = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value4, "<get-value>(...)");
                    if (((CharSequence) value4).length() > 0) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            Observable<C941030aUE<IChatResult>> observableSendTextMessage = commentApi.sendTextMessage(linkedHashMap);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            compositeDisposable.add(observableSendTextMessage.compose(new C945080aal()).subscribe(new AConsumerS1S0200200_32(this, jUptimeMillis, jCurrentTimeMillis, sendOGCFixedEmojiEvent, 0), new AConsumerS283S0200000_32(this, sendOGCFixedEmojiEvent, 3)));
            return;
        }
        RxBus.LIZJ().LIZ(new SendCommentResult(sendOGCFixedEmojiEvent, false));
    }

    public final void LJJJJZI(final SendBarrageEvent sendBarrageEvent) {
        Object obj;
        List<ImageSendInfo> infoList;
        List<MentionSendInfo> infoList2;
        long jLongValue;
        C0B36 liveOntologyRecord;
        List<ImageSendInfo> infoList3;
        List<MentionSendInfo> infoList4;
        String jsonArray;
        if (sendBarrageEvent.getStyle() > 0) {
            C1578240r3z.LIZJ("privilege");
        } else {
            C1578240r3z.LIZJ("admin");
        }
        if (this.j != null && !TextUtils.isEmpty(sendBarrageEvent.getContent()) && this.c) {
            if (sendBarrageEvent.getArgs().get("live.intent.extra.ENTER_LIVE_SOURCE") instanceof String) {
                obj = sendBarrageEvent.getArgs().get("live.intent.extra.ENTER_LIVE_SOURCE");
            } else {
                obj = null;
            }
            if (((Boolean) sendBarrageEvent.getNonNullArg("is_from_click_event", Boolean.FALSE)).booleanValue()) {
                if (sendBarrageEvent.getStyle() > 0) {
                    C1591070rOg.LIZIZ(InputValueNode.SendPrivilegeDanmaku);
                } else {
                    C1591070rOg.LIZIZ(InputValueNode.SendAdminDanmaku);
                }
            }
            this.c = false;
            final long jCurrentTimeMillis = System.currentTimeMillis();
            String commonLabels = "";
            if (sendBarrageEvent.getStyle() > 0) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (C1635900sYz.LJIIIIZZ() == null) {
                    return;
                }
                ImageRelatedInfo imageRelatedInfo = sendBarrageEvent.getImageRelatedInfo();
                MentionInfo mentionInfo = sendBarrageEvent.getMentionInfo();
                Object obj2 = sendBarrageEvent.getArgs().get("money");
                if (obj2 instanceof Long) {
                    jLongValue = ((Long) obj2).longValue();
                } else {
                    jLongValue = 0;
                }
                DataCenter dataCenter = this.mDataCenter;
                JSONObject jSONObject = new JSONObject();
                if (dataCenter != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject((String) dataCenter.get("log_enter_params", ""));
                        String strOptString = jSONObject2.optString("enter_from_merge", "");
                        Intrinsics.checkNotNull(strOptString);
                        if (strOptString.length() > 0) {
                            jSONObject.put("enter_from_merge", strOptString);
                        }
                        String strOptString2 = jSONObject2.optString("enter_method", "");
                        Intrinsics.checkNotNull(strOptString2);
                        if (strOptString2.length() > 0) {
                            jSONObject.put("enter_method", strOptString2);
                        }
                        String strOptString3 = jSONObject2.optString("action_type", "");
                        Intrinsics.checkNotNull(strOptString3);
                        if (strOptString3.length() > 0) {
                            jSONObject.put("action_type", strOptString3);
                        }
                        ILiveService liveService = TTLiveService.getLiveService();
                        if (liveService != null && (liveOntologyRecord = liveService.getLiveOntologyRecord()) != null) {
                            jSONObject.put("drawer_page", liveOntologyRecord.getEnterFromMerge());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.CommentLogUtlsKt", "gecomexso", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                String content = sendBarrageEvent.getContent();
                int style = sendBarrageEvent.getStyle();
                if (imageRelatedInfo != null) {
                    infoList3 = imageRelatedInfo.getInfoList();
                } else {
                    infoList3 = null;
                }
                if (mentionInfo != null) {
                    infoList4 = mentionInfo.getInfoList();
                } else {
                    infoList4 = null;
                }
                if (infoList3 == null && infoList4 == null) {
                    jsonArray = null;
                } else {
                    jsonArray = new SendInfoToJsonList(infoList3, infoList4).toJsonArray();
                }
                this.j.add(C1635900sYz.LJIIIIZZ().rs(new SendPrivilegeBarrageArgs(content, style, jsonArray, jLongValue, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)).subscribe(new AConsumerS1S0200200_32(this, jUptimeMillis, jCurrentTimeMillis, sendBarrageEvent, 4), new AConsumerS283S0200000_32(this, sendBarrageEvent, 6)));
                return;
            }
            if (this.f == null) {
                return;
            }
            String content2 = sendBarrageEvent.getContent();
            if (this.f.castToOrNull(ICommunityRoom.class) != null) {
                commonLabels = ((ICommunityRoom) this.f.castToOrNull(ICommunityRoom.class)).getCommonLabels();
            }
            CompositeDisposable compositeDisposable = this.j;
            long id = this.f.getId();
            String requestId = this.f.getRequestId();
            ImageRelatedInfo imageRelatedInfo2 = sendBarrageEvent.getImageRelatedInfo();
            MentionInfo mentionInfo2 = sendBarrageEvent.getMentionInfo();
            Intrinsics.checkNotNullParameter(content2, "content");
            CommentApi commentApi = (CommentApi) LiveClient.get().getService(CommentApi.class);
            Pair[] pairArr = new Pair[6];
            pairArr[0] = TuplesKt.to(MiPushMessage.KEY_CONTENT, content2);
            pairArr[1] = TuplesKt.to("room_id", String.valueOf(id));
            pairArr[2] = TuplesKt.to("request_id", requestId);
            pairArr[3] = TuplesKt.to("common_label_list", commonLabels);
            pairArr[4] = TuplesKt.to("enter_source", obj);
            if (imageRelatedInfo2 != null) {
                infoList = imageRelatedInfo2.getInfoList();
            } else {
                infoList = null;
            }
            if (mentionInfo2 != null) {
                infoList2 = mentionInfo2.getInfoList();
            } else {
                infoList2 = null;
            }
            pairArr[5] = TuplesKt.to("rtf_content", new SendInfoToJsonList(infoList, infoList2).toJsonArray());
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapMapOf.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Observable<C941030aUE<C1575700qzt>> observableSendBarrage = commentApi.sendBarrage(new HashMap<>(linkedHashMap));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableSendBarrage.compose(new C945080aal());
            Intrinsics.checkNotNullExpressionValue(observableCompose, "compose(...)");
            compositeDisposable.add(observableCompose.subscribe(new Consumer() { // from class: X.0r0q
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj3) throws JSONException {
                    InterfaceC1702406ep<C1576350r0w> interfaceC1702406epG11;
                    C1576350r0w value;
                    C1576430r14 c1576430r14 = this.a;
                    SendBarrageEvent sendBarrageEvent2 = sendBarrageEvent;
                    long j = jCurrentTimeMillis;
                    C1430760nE7 c1430760nE7 = (C1430760nE7) obj3;
                    c1576430r14.getClass();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    RxBus.LIZJ().LIZ(new SendCommentResult(sendBarrageEvent2, true));
                    c1576430r14.c = true;
                    sendBarrageEvent2.getArgs().put("api_success_time", Long.valueOf(jCurrentTimeMillis2));
                    if (c1576430r14.getViewInterface() == 0) {
                        C1578240r3z.LIZLLL("admin", "request success but view interface is null");
                        C1578250r40.LJ("admin", "view interface is null", null);
                        return;
                    }
                    ((InterfaceC1576300r0r) c1576430r14.getViewInterface()).Vk0(j, sendBarrageEvent2, (C1575700qzt) c1430760nE7.data);
                    Intrinsics.checkNotNullParameter(C1578090r3k.LIZ, "<this>");
                    InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(null, null);
                    if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epG11 = interfaceC1583400rCJLIZ.G11()) != null && (value = interfaceC1702406epG11.getValue()) != null) {
                        value.LIZJ++;
                    }
                    C1578240r3z.LJFF("admin");
                }
            }, new AConsumerS283S0200000_32(this, sendBarrageEvent, 2)));
            return;
        }
        RxBus.LIZJ().LIZ(new SendCommentResult(sendBarrageEvent, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLIIL(final com.bytedance.android.livesdk.event.SendTextEvent r27) {
        /*
            Method dump skipped, instructions count: 743
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1576430r14.LJJJLIIL(com.bytedance.android.livesdk.event.SendTextEvent):void");
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        LowPcuGuideData lowPcuGuideData;
        IRoom value;
        IRoom value2;
        IRoomAuthStatus roomAuthStatus;
        ICommunityRoomAuthStatus iCommunityRoomAuthStatus;
        IRoomAuthStatus roomAuthStatus2;
        ICommunityRoomAuthStatus iCommunityRoomAuthStatus2;
        if (getViewInterface() != 0 && iMessage != null) {
            if ((iMessage instanceof IBaseLiveMessage) && "WebcastRoomVerifyMessage".equals(iMessage.getMessageMethod()) && (iMessage instanceof IRoomVerifyMessage)) {
                IRoomVerifyMessage iRoomVerifyMessage = (IRoomVerifyMessage) iMessage;
                int iLJI = iRoomVerifyMessage.LJI();
                if (iLJI != 12) {
                    if (iLJI != 13) {
                        if (iLJI != 43) {
                            if (iLJI != 46) {
                                switch (iLJI) {
                                    case 3:
                                        IRoom iRoom = this.f;
                                        if (iRoom != null && iRoom.getRoomAuthStatus() != null) {
                                            this.f.getRoomAuthStatus().setEnableChat(false);
                                            if (this.f.getRoomAuthStatus().getRoomAuthSpecialStyle() == null) {
                                                this.f.getRoomAuthStatus().setRoomAuthSpecialStyle((IRoomAuthStatus.IRoomAuthSpecialStyle) C21248617yr.LIZLLL(IRoomAuthStatus.IRoomAuthSpecialStyle.class));
                                            }
                                            if (this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle() == null) {
                                                this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().setChatStyle((IRoomAuthStatusStyle) C21248617yr.LIZLLL(IRoomAuthStatusStyle.class));
                                            }
                                            if (iRoomVerifyMessage.getUnableStyle() == 1 && !TextUtils.isEmpty(iRoomVerifyMessage.getTipContent())) {
                                                this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle().setUnableStyle(iRoomVerifyMessage.getUnableStyle());
                                                this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle().setContent(iRoomVerifyMessage.getTipContent());
                                            } else {
                                                this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle().setUnableStyle(0);
                                                this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle().setContent("");
                                            }
                                            this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle().setSwitchStatusAnchorTipMsg(iRoomVerifyMessage.getSwitchStatusAnchorTipMsg());
                                            this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle().setSwitchStatusTipMsg(iRoomVerifyMessage.getSwitchStatusTipMsg());
                                        }
                                        ((InterfaceC1576300r0r) getViewInterface()).Lc();
                                        break;
                                    case 4:
                                        IRoom iRoom2 = this.f;
                                        if (iRoom2 != null && iRoom2.getRoomAuthStatus() != null) {
                                            this.f.getRoomAuthStatus().setEnableChat(true);
                                            if (this.f.getRoomAuthStatus().getRoomAuthSpecialStyle() == null) {
                                                this.f.getRoomAuthStatus().setRoomAuthSpecialStyle((IRoomAuthStatus.IRoomAuthSpecialStyle) C21248617yr.LIZLLL(IRoomAuthStatus.IRoomAuthSpecialStyle.class));
                                            }
                                            if (this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle() == null) {
                                                this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().setChatStyle((IRoomAuthStatusStyle) C21248617yr.LIZLLL(IRoomAuthStatusStyle.class));
                                            }
                                            this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle().setSwitchStatusAnchorTipMsg(iRoomVerifyMessage.getSwitchStatusAnchorTipMsg());
                                            this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle().setSwitchStatusTipMsg(iRoomVerifyMessage.getSwitchStatusTipMsg());
                                        }
                                        ((InterfaceC1576300r0r) getViewInterface()).Lc();
                                        break;
                                    case 5:
                                        this.g = false;
                                        IRoom iRoom3 = this.f;
                                        if (iRoom3 != null && iRoom3.getRoomAuthStatus() != null) {
                                            this.f.getRoomAuthStatus().setEnableDanmaku(false);
                                        }
                                        ((InterfaceC1576300r0r) getViewInterface()).EJ(this.g);
                                        break;
                                    case 6:
                                        this.g = true;
                                        IRoom iRoom4 = this.f;
                                        if (iRoom4 != null && iRoom4.getRoomAuthStatus() != null) {
                                            this.f.getRoomAuthStatus().setEnableDanmaku(true);
                                        }
                                        ((InterfaceC1576300r0r) getViewInterface()).EJ(this.g);
                                        break;
                                    case 7:
                                        IRoom iRoom5 = this.f;
                                        if (iRoom5 != null && iRoom5.getRoomAuthStatus() != null) {
                                            this.f.getRoomAuthStatus().setEnableGift(false);
                                        }
                                        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                                        if (iRoomContextService != null && iRoomContextService.getRoomDataContext(this.mDataCenter, 0L).getRoom() != null && (value2 = iRoomContextService.getRoomDataContext(this.mDataCenter, 0L).getRoom().getValue()) != null && value2.getRoomAuthStatus() != null) {
                                            value2.getRoomAuthStatus().setEnableGift(false);
                                        }
                                        LJJJLZIJ(8);
                                        break;
                                    case 8:
                                        IRoom iRoom6 = this.f;
                                        if (iRoom6 != null && iRoom6.getRoomAuthStatus() != null) {
                                            this.f.getRoomAuthStatus().setEnableGift(true);
                                        }
                                        IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                                        if (iRoomContextService2 != null && iRoomContextService2.getRoomDataContext(this.mDataCenter, 0L).getRoom() != null && (value = iRoomContextService2.getRoomDataContext(this.mDataCenter, 0L).getRoom().getValue()) != null) {
                                            value.getRoomAuthStatus().setEnableGift(true);
                                        }
                                        ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).syncGiftList(4);
                                        LJJJLZIJ(0);
                                        break;
                                    default:
                                        switch (iLJI) {
                                            case 21:
                                                IRoom iRoom7 = this.f;
                                                if (iRoom7 != null) {
                                                    iRoom7.setTitle(iRoomVerifyMessage.getContent());
                                                }
                                                DataCenter dataCenter = this.mDataCenter;
                                                if (dataCenter != null) {
                                                    dataCenter.lambda$put$1("data_room_title", iRoomVerifyMessage.getContent());
                                                    break;
                                                }
                                                break;
                                            case MotionEventCompat.AXIS_GAS /* 22 */:
                                                IRoom iRoom8 = this.f;
                                                if (iRoom8 != null) {
                                                    iRoom8.setShortTitle(iRoomVerifyMessage.getContent());
                                                }
                                                DataCenter dataCenter2 = this.mDataCenter;
                                                if (dataCenter2 != null) {
                                                    dataCenter2.lambda$put$1("data_room_short_title", iRoomVerifyMessage.getContent());
                                                    break;
                                                }
                                                break;
                                            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                IRoom iRoom9 = this.f;
                                                if (iRoom9 != null) {
                                                    iRoom9.setIntroduction(iRoomVerifyMessage.getContent());
                                                }
                                                DataCenter dataCenter3 = this.mDataCenter;
                                                if (dataCenter3 != null) {
                                                    dataCenter3.lambda$put$1("data_room_introduction", iRoomVerifyMessage.getContent());
                                                    break;
                                                }
                                                break;
                                            case 24:
                                                IRoom iRoom10 = this.f;
                                                if (iRoom10 != null && iRoom10.getRoomAuthStatus() != null) {
                                                    this.f.getRoomAuthStatus().enableBanner(2);
                                                }
                                                DataCenter dataCenter4 = this.mDataCenter;
                                                if (dataCenter4 != null) {
                                                    dataCenter4.lambda$put$1("data_room_banner_status", Boolean.FALSE);
                                                    break;
                                                }
                                                break;
                                            case MotionEventCompat.AXIS_TILT /* 25 */:
                                                IRoom iRoom11 = this.f;
                                                if (iRoom11 != null && iRoom11.getRoomAuthStatus() != null) {
                                                    this.f.getRoomAuthStatus().enableBanner(1);
                                                }
                                                DataCenter dataCenter5 = this.mDataCenter;
                                                if (dataCenter5 != null) {
                                                    dataCenter5.lambda$put$1("data_room_banner_status", Boolean.TRUE);
                                                    break;
                                                }
                                                break;
                                            case 26:
                                                IRoom iRoom12 = this.f;
                                                if (iRoom12 != null && (roomAuthStatus2 = iRoom12.getRoomAuthStatus()) != null && (iCommunityRoomAuthStatus2 = (ICommunityRoomAuthStatus) roomAuthStatus2.castToOrNull(ICommunityRoomAuthStatus.class)) != null) {
                                                    iCommunityRoomAuthStatus2.setEnableAudioComment(1L);
                                                }
                                                DataCenter dataCenter6 = this.mDataCenter;
                                                if (dataCenter6 != null) {
                                                    dataCenter6.lambda$put$1("data_room_audio_comment_enable", Boolean.TRUE);
                                                    break;
                                                }
                                                break;
                                            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                                IRoom iRoom13 = this.f;
                                                if (iRoom13 != null && (roomAuthStatus = iRoom13.getRoomAuthStatus()) != null && (iCommunityRoomAuthStatus = (ICommunityRoomAuthStatus) roomAuthStatus.castToOrNull(ICommunityRoomAuthStatus.class)) != null) {
                                                    iCommunityRoomAuthStatus.setEnableAudioComment(2L);
                                                }
                                                DataCenter dataCenter7 = this.mDataCenter;
                                                if (dataCenter7 != null) {
                                                    dataCenter7.lambda$put$1("data_room_audio_comment_enable", Boolean.FALSE);
                                                    break;
                                                }
                                                break;
                                            default:
                                                switch (iLJI) {
                                                    case 30:
                                                        DataCenter dataCenter8 = this.mDataCenter;
                                                        if (dataCenter8 != null) {
                                                            dataCenter8.lambda$put$1("cmd_media_room_comment_hide_on_typing", Boolean.TRUE);
                                                            break;
                                                        }
                                                        break;
                                                    case 31:
                                                        DataCenter dataCenter9 = this.mDataCenter;
                                                        if (dataCenter9 != null) {
                                                            dataCenter9.lambda$put$1("cmd_media_room_comment_hide_on_typing", Boolean.FALSE);
                                                            break;
                                                        }
                                                        break;
                                                    case 32:
                                                        IRoom iRoom14 = this.f;
                                                        if (iRoom14 != null && iRoom14.getRoomAuthStatus() != null) {
                                                            if (this.f.getRoomAuthStatus().getRoomAuthSpecialStyle() == null) {
                                                                IRoomAuthStatus.IRoomAuthSpecialStyle iRoomAuthSpecialStyle = (IRoomAuthStatus.IRoomAuthSpecialStyle) C21248617yr.LIZLLL(IRoomAuthStatus.IRoomAuthSpecialStyle.class);
                                                                iRoomAuthSpecialStyle.setShareStyle((IRoomAuthStatusStyle) C21248617yr.LIZLLL(IRoomAuthStatusStyle.class));
                                                                this.f.getRoomAuthStatus().setRoomAuthSpecialStyle(iRoomAuthSpecialStyle);
                                                            }
                                                            if (this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getShareStyle() == null) {
                                                                this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().setShareStyle((IRoomAuthStatusStyle) C21248617yr.LIZLLL(IRoomAuthStatusStyle.class));
                                                            }
                                                            if (iRoomVerifyMessage.getUnableStyle() == 1 && !TextUtils.isEmpty(iRoomVerifyMessage.getTipContent())) {
                                                                this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getShareStyle().setUnableStyle(iRoomVerifyMessage.getUnableStyle());
                                                                this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getShareStyle().setContent(iRoomVerifyMessage.getTipContent());
                                                            } else {
                                                                this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getShareStyle().setUnableStyle(0);
                                                                this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getShareStyle().setContent("");
                                                            }
                                                        }
                                                        DataCenter dataCenter10 = this.mDataCenter;
                                                        if (dataCenter10 != null) {
                                                            dataCenter10.lambda$put$1("cmd_media_room_hide_share", Boolean.TRUE);
                                                            break;
                                                        }
                                                        break;
                                                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                                        IRoom iRoom15 = this.f;
                                                        if (iRoom15 != null && iRoom15.getRoomAuthStatus() != null && this.f.getRoomAuthStatus().getRoomAuthSpecialStyle() != null) {
                                                            this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().setShareStyle(null);
                                                        }
                                                        DataCenter dataCenter11 = this.mDataCenter;
                                                        if (dataCenter11 != null) {
                                                            dataCenter11.lambda$put$1("cmd_media_room_hide_share", Boolean.FALSE);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        switch (iLJI) {
                                                            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                                                                DataCenter dataCenter12 = this.mDataCenter;
                                                                if (dataCenter12 != null) {
                                                                    dataCenter12.lambda$put$1("cmd_enable_click_online", Boolean.FALSE);
                                                                    break;
                                                                }
                                                                break;
                                                            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                                                                DataCenter dataCenter13 = this.mDataCenter;
                                                                if (dataCenter13 != null) {
                                                                    dataCenter13.lambda$put$1("cmd_enable_click_online", Boolean.TRUE);
                                                                    break;
                                                                }
                                                                break;
                                                            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                                                                DataCenter dataCenter14 = this.mDataCenter;
                                                                if (dataCenter14 != null) {
                                                                    dataCenter14.lambda$put$1("cmd_enable_room_contributor", Boolean.FALSE);
                                                                    break;
                                                                }
                                                                break;
                                                            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                                                                DataCenter dataCenter15 = this.mDataCenter;
                                                                if (dataCenter15 != null) {
                                                                    dataCenter15.lambda$put$1("cmd_enable_room_contributor", Boolean.TRUE);
                                                                    break;
                                                                }
                                                                break;
                                                            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                                                                DataCenter dataCenter16 = this.mDataCenter;
                                                                if (dataCenter16 != null) {
                                                                    dataCenter16.lambda$put$1("cmd_switch_up_right_pv", Boolean.FALSE);
                                                                    break;
                                                                }
                                                                break;
                                                            case 40:
                                                                DataCenter dataCenter17 = this.mDataCenter;
                                                                if (dataCenter17 != null) {
                                                                    dataCenter17.lambda$put$1("cmd_switch_up_right_pv", Boolean.TRUE);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                switch (iLJI) {
                                                                    case 51:
                                                                        IRoom iRoom16 = this.f;
                                                                        if (iRoom16 != null && iRoom16.getRoomAuthStatus() != null) {
                                                                            this.f.getRoomAuthStatus().enableVideoShare(1);
                                                                        }
                                                                        DataCenter dataCenter18 = this.mDataCenter;
                                                                        if (dataCenter18 != null) {
                                                                            dataCenter18.lambda$put$1("data_room_video_comment_share_enable", Boolean.TRUE);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 52:
                                                                        IRoom iRoom17 = this.f;
                                                                        if (iRoom17 != null && iRoom17.getRoomAuthStatus() != null) {
                                                                            this.f.getRoomAuthStatus().enableVideoShare(2);
                                                                        }
                                                                        DataCenter dataCenter19 = this.mDataCenter;
                                                                        if (dataCenter19 != null) {
                                                                            dataCenter19.lambda$put$1("data_room_video_comment_share_enable", Boolean.FALSE);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 53:
                                                                        IRoom iRoom18 = this.f;
                                                                        if (iRoom18 != null && iRoom18.getRoomAuthStatus() != null && this.f.getRoomAuthStatus().getRoomAuthSpecialStyle() != null && this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle() != null) {
                                                                            this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle().setAnchorSwitchForPaidLive(1);
                                                                            this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle().setContentForPaidLive(iRoomVerifyMessage.getTipContent());
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 54:
                                                                        IRoom iRoom19 = this.f;
                                                                        if (iRoom19 != null && iRoom19.getRoomAuthStatus() != null && this.f.getRoomAuthStatus().getRoomAuthSpecialStyle() != null && this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle() != null) {
                                                                            this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle().setAnchorSwitchForPaidLive(2);
                                                                            this.f.getRoomAuthStatus().getRoomAuthSpecialStyle().getChatStyle().setContentForPaidLive(iRoomVerifyMessage.getTipContent());
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                        }
                                                }
                                        }
                                }
                            } else {
                                IRoom iRoom20 = this.f;
                                if (iRoom20 != null && iRoom20.getRoomAuthStatus() != null) {
                                    LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Receive ACTION_ANCHOR_SET_COMMENT_ENABLE:");
                                    sb.append(iRoomVerifyMessage.getAnchorSwitch());
                                    String strRelease = StringBuilderCache.release(sb);
                                    liveTraceLoggerInst.getClass();
                                    AbstractC212611182c.LIZ("ttlive_comment", strRelease);
                                    IRoomAuthStatus roomAuthStatus3 = this.f.getRoomAuthStatus();
                                    IRoomAuthStatus.IRoomAuthSpecialStyle roomAuthSpecialStyle = roomAuthStatus3.getRoomAuthSpecialStyle();
                                    if (roomAuthSpecialStyle == null) {
                                        roomAuthSpecialStyle = (IRoomAuthStatus.IRoomAuthSpecialStyle) C21248617yr.LIZLLL(IRoomAuthStatus.IRoomAuthSpecialStyle.class);
                                        roomAuthStatus3.setRoomAuthSpecialStyle(roomAuthSpecialStyle);
                                    }
                                    IRoomAuthStatusStyle chatStyle = roomAuthSpecialStyle.getChatStyle();
                                    if (chatStyle == null) {
                                        chatStyle = (IRoomAuthStatusStyle) C21248617yr.LIZLLL(IRoomAuthStatusStyle.class);
                                        roomAuthSpecialStyle.setChatStyle(chatStyle);
                                    }
                                    chatStyle.setContent(iRoomVerifyMessage.getTipContent());
                                    chatStyle.setAnchorSwitch(iRoomVerifyMessage.getAnchorSwitch());
                                }
                            }
                        } else {
                            DataCenter dataCenter20 = this.mDataCenter;
                            if (dataCenter20 != null) {
                                dataCenter20.lambda$put$1("data_top_left_label", iRoomVerifyMessage.getContent());
                            }
                        }
                    } else {
                        IRoom iRoom21 = this.f;
                        if (iRoom21 != null && iRoom21.getRoomAuthStatus() != null) {
                            this.f.getRoomAuthStatus().setEnableDigg(true);
                        }
                        LJJJLL(0);
                    }
                } else {
                    IRoom iRoom22 = this.f;
                    if (iRoom22 != null && iRoom22.getRoomAuthStatus() != null) {
                        this.f.getRoomAuthStatus().setEnableDigg(false);
                    }
                    LJJJLL(8);
                }
            }
            if ((iMessage instanceof C0A0K) && (lowPcuGuideData = ((C0A0K) iMessage).a) != null) {
                ((InterfaceC1576300r0r) getViewInterface()).OI(lowPcuGuideData.status, lowPcuGuideData.guideText);
            }
        }
    }

    public final void LJJJJLI(long j, long j2, Throwable th, boolean z) {
        long roomId;
        String message;
        int errorCode;
        IRoom value;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && iRoomContextService.getRoomDataContext(this.mDataCenter, 0L).getRoom() != null && (value = iRoomContextService.getRoomDataContext(this.mDataCenter, 0L).getRoom().getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        if (z) {
            ((InterfaceC1148640ft5) C1486650ogG.LIZJ(InterfaceC1148640ft5.class)).getPrivilegeSlardarMonitor().LJ(roomId, j, j2, currentUserIdStr);
            return;
        }
        String str = "Unknown";
        if (th instanceof CustomApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            errorCode = apiServerException.getErrorCode();
            message = apiServerException.getErrorMsg();
        } else {
            if (th == null) {
                message = "Unknown";
            } else {
                message = th.getMessage();
            }
            errorCode = 0;
        }
        if (message != null) {
            str = message;
        }
        ((InterfaceC1148640ft5) C1486650ogG.LIZJ(InterfaceC1148640ft5.class)).getPrivilegeSlardarMonitor().LJIIIIZZ(errorCode, currentUserIdStr, roomId, str, j);
    }

    public final void LJJJJLL(long j, boolean z, int i, Throwable th) {
        long roomId;
        String message;
        int errorCode;
        IRoom value;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && iRoomContextService.getRoomDataContext(this.mDataCenter, 0L).getRoom() != null && (value = iRoomContextService.getRoomDataContext(this.mDataCenter, 0L).getRoom().getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        if (z) {
            ((InterfaceC1148640ft5) C1486650ogG.LIZJ(InterfaceC1148640ft5.class)).getPrivilegeSlardarMonitor().LIZJ(i, roomId, j, currentUserIdStr);
            return;
        }
        String str = "Unknown";
        if (th instanceof CustomApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            errorCode = apiServerException.getErrorCode();
            message = apiServerException.getErrorMsg();
        } else {
            if (th == null) {
                message = "Unknown";
            } else {
                message = th.getMessage();
            }
            errorCode = 0;
        }
        if (message != null) {
            str = message;
        }
        ((InterfaceC1148640ft5) C1486650ogG.LIZJ(InterfaceC1148640ft5.class)).getPrivilegeSlardarMonitor().LIZLLL(i, errorCode, roomId, currentUserIdStr, str);
    }

    public final void LJJJJZ(final long j, final String str, final boolean z, boolean z2) {
        int i;
        IAudioChatMessage iAudioChatMessage;
        String string;
        int i2;
        C1578240r3z.LIZJ("audio");
        if (z2) {
            C1591070rOg.LIZIZ(InputValueNode.SendAudio);
        }
        HashMap map = new HashMap();
        map.put("is_from_click_event", Boolean.valueOf(z2));
        final SendAudioEvent sendAudioEvent = new SendAudioEvent(str, ISendCommentEvent.Sender.CommentWidget, map);
        if (this.j != null && !TextUtils.isEmpty(str) && (i = this.e) <= 2) {
            this.e = i + 1;
            IBaseUser currentUser = (IBaseUser) this.mDataCenter.get("data_user_in_room");
            if (currentUser == null) {
                currentUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUser();
            }
            if (z) {
                AudioChatUpdateMessage audioChatUpdateMessageLIZ = C1576700r1V.LIZ(str);
                audioChatUpdateMessageLIZ.setLocalInsertMsg(true);
                audioChatUpdateMessageLIZ.updateField = 1;
                iAudioChatMessage = audioChatUpdateMessageLIZ;
            } else {
                long id = this.f.getId();
                Intrinsics.checkNotNullParameter(currentUser, "currentUser");
                IAudioChatMessage iAudioChatMessage2 = (IAudioChatMessage) ((FlexModel) C21248617yr.LIZLLL(IAudioChatMessage.class));
                ICommonMessageData iCommonMessageData = (ICommonMessageData) ((FlexModel) C21248617yr.LIZLLL(ICommonMessageData.class));
                iCommonMessageData.setRoomId(id);
                iCommonMessageData.setShowMsg(true);
                iCommonMessageData.setMethod("WebcastAudioChatMessage");
                iAudioChatMessage2.setBaseMessage(iCommonMessageData);
                iAudioChatMessage2.setAudioPath(str);
                iAudioChatMessage2.setAudioDuration(j);
                iAudioChatMessage2.setUserInfo(currentUser);
                iAudioChatMessage2.setMessageMethod("WebcastAudioChatMessage");
                iAudioChatMessage2.setLocalInsertMsg(true);
                iAudioChatMessage2.setReadStatus(1);
                iAudioChatMessage = iAudioChatMessage2;
            }
            iAudioChatMessage.setSendStatus(2);
            C1588460rKT.LIZLLL(iAudioChatMessage, PSMessageAction.SYSTEM);
            if (C1585750rG6.LIZ(currentUser)) {
                iAudioChatMessage.setMessageIdentity((MessageIdentity) ((HashMap) C1351740lAf.LIZ).get(currentUser.getIdString()));
            }
            ((InterfaceC1576300r0r) getViewInterface()).Bc1(iAudioChatMessage);
            long id2 = this.f.getId();
            C1576460r17 c1576460r17 = new C1576460r17(id2, j);
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null) {
                if (Boolean.TRUE.equals(iRoomContextService.getRoomDataContext(this.mDataCenter, 0L).LLFZ())) {
                    long jLIZIZ = C902570ZMe.LIZIZ(this.mDataCenter);
                    if (iRoomContextService.getRoomDataContext(this.mDataCenter, 0L).x0()) {
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                    C1576450r16 c1576450r16 = new C1576450r16(C1576750r1a.LIZ(this.f), i2);
                    c1576460r17.LIZ = Long.valueOf(jLIZIZ);
                    c1576460r17.LIZIZ = c1576450r16;
                }
                long jLongValue = iRoomContextService.getRoomDataContext(this.mDataCenter, 0L).getCameraId().getValue().longValue();
                if (jLongValue > 0) {
                    c1576460r17.LIZJ = String.valueOf(jLongValue);
                }
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            CompositeDisposable compositeDisposable = this.j;
            TypedFile typedFile = new TypedFile("application/octet-stream", new File(str));
            CommentApi commentApi = (CommentApi) LiveClient.get().getService(CommentApi.class);
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("room_id", String.valueOf(id2));
            pairArr[1] = TuplesKt.to("audio_duration", String.valueOf(j));
            Long l = c1576460r17.LIZ;
            String strLIZ = null;
            if (l != null) {
                string = l.toString();
            } else {
                string = null;
            }
            pairArr[2] = TuplesKt.to("flow_time", string);
            pairArr[3] = TuplesKt.to("team_id", String.valueOf(0L));
            pairArr[4] = TuplesKt.to("host_channel_id", String.valueOf(0L));
            pairArr[5] = TuplesKt.to("camera_id", c1576460r17.LIZJ);
            C1576450r16 c1576450r162 = c1576460r17.LIZIZ;
            if (c1576450r162 != null) {
                strLIZ = c1576450r162.LIZ();
            }
            pairArr[6] = TuplesKt.to("episode_info_str", strLIZ);
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapMapOf.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Observable<C941030aUE<AudioChatResult>> observableSendAudioMessage = commentApi.sendAudioMessage(new HashMap<>(linkedHashMap), typedFile);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            final IAudioChatMessage iAudioChatMessage3 = iAudioChatMessage;
            compositeDisposable.add(observableSendAudioMessage.compose(new C945080aal()).subscribe(new Consumer() { // from class: X.0r0v
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:28:0x00dc  */
                @Override // io.reactivex.functions.Consumer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void accept(java.lang.Object r16) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 287
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1576340r0v.accept(java.lang.Object):void");
                }
            }, new Consumer() { // from class: X.0r0u
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    C1576430r14 c1576430r14 = this.a;
                    SendAudioEvent sendAudioEvent2 = sendAudioEvent;
                    String str2 = str;
                    boolean z3 = z;
                    long j2 = j;
                    Throwable th = (Throwable) obj;
                    c1576430r14.getClass();
                    C1578240r3z.LJ("audio", th.getMessage(), th);
                    C1578250r40.LJ("audio", "network error", th);
                    c1576430r14.e--;
                    RxBus.LIZJ().LIZ(new SendCommentResult(sendAudioEvent2, false));
                    if (c1576430r14.getViewInterface() != 0) {
                        AudioChatUpdateMessage audioChatUpdateMessageLIZ2 = C1576700r1V.LIZ(str2);
                        audioChatUpdateMessageLIZ2.isResend = z3;
                        audioChatUpdateMessageLIZ2.sendStatus = 1;
                        audioChatUpdateMessageLIZ2.updateField = 1;
                        audioChatUpdateMessageLIZ2.audioDuration = j2;
                        if (th instanceof Exception) {
                            ((InterfaceC1576300r0r) c1576430r14.getViewInterface()).dC0((Exception) th, audioChatUpdateMessageLIZ2);
                        }
                    }
                }
            }));
            return;
        }
        RxBus.LIZJ().LIZ(new SendCommentResult(sendAudioEvent, false));
    }
}
