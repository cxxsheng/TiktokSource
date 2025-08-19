package X;

import X.C1747320vSh;
import X.C1747340vSj;
import Y.AConsumerS121S0100000_34;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.TextPushGuideContent;
import com.ss.android.ugc.aweme.im.internal.INotificationService;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMContinuesChatPushGuideLocalSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImReplyFriendsPushExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.TextPushGuideSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ClickNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IconNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.IMNoticeLocalInsertUtil;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationSetting;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vSh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747320vSh implements InterfaceC1702760uIp, ByteXGenericLifecycleObserver {
    public static Message i;
    public static String j;
    public final AdapterController<Message> a;
    public final LifecycleOwner b;
    public final SessionInfo c;
    public final InterfaceC1747350vSk d;
    public final Fragment e;
    public C1747330vSi f;
    public final int g;
    public int h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.b.getLifecycle().removeObserver(this);
        C1747330vSi c1747330vSi = this.f;
        if (c1747330vSi != null) {
            AdapterController<Message> adapterController = this.a;
            if (adapterController != null) {
                adapterController.LJFF(c1747330vSi);
            }
            this.f = null;
        }
        this.d.LIZIZ(null);
    }

    public static boolean LJFF(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() != 1 && num.intValue() != 14 && num.intValue() != 1002 && num.intValue() != 1004 && num.intValue() != 1006 && num.intValue() != 1007 && num.intValue() != 1008 && num.intValue() != 1010 && num.intValue() != 1011 && num.intValue() != 1012 && num.intValue() != 9990 && num.intValue() != 9995 && num.intValue() != 9996 && num.intValue() != 89 && num.intValue() != 93) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1702760uIp
    public final void LIZ(AdapterController<Message> adapterController) {
        List<Message> listLJIILLIIL;
        Message message = i;
        if (message != null && adapterController != null && (listLJIILLIIL = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) != null && listLJIILLIIL.size() > 0 && listLJIILLIIL != null) {
            int i2 = 0;
            for (Object obj : listLJIILLIIL) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Message message2 = (Message) obj;
                if (message2.getOrderIndex() < message.getOrderIndex() && Intrinsics.areEqual(message2.getConversationId(), j)) {
                    adapterController.LJIIJ(i2, CollectionsKt__CollectionsJVMKt.listOf(message));
                    return;
                }
                i2 = i3;
            }
        }
    }

    public final void LJ(Message message) {
        int i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextPushGuideManager");
        sb.append(i);
        sb.append(' ');
        sb.append(ThreadMethodProxy.currentThread());
        IMLog.i(StringBuilderCache.release(sb));
        if (i == null && message.isSelf() && LJFF(Integer.valueOf(message.getMsgType())) && message.getMsgStatus() != 5 && (i2 = this.h) <= this.g) {
            this.h = i2 + 1;
            TextPushGuideContent textPushGuideContent = new TextPushGuideContent();
            String str = C1ITA.LIZJ;
            if (str == null) {
                str = "开启朋友通知";
            }
            textPushGuideContent.setPushTitleV2(str);
            String str2 = C1ITA.LIZLLL;
            if (str2 == null) {
                str2 = "不错过朋友的每一条消息";
            }
            textPushGuideContent.setPushContentV2(str2);
            textPushGuideContent.setNoticeUrlV2(ImPushGuideUnificationSetting.LIZ().LIZJ());
            textPushGuideContent.setPushActionV2(C1ITA.LJ);
            IMLog.i("TextPushGuideManagermockTextPushGuideMsgV2 is it");
            C1747340vSj.LIZ(LIZLLL(GsonUtil.LJIIJJI(textPushGuideContent), null, null, null));
            Message message2 = i;
            if (message2 != null) {
                j = this.c.getConversationId();
                this.d.LIZ(CollectionsKt__CollectionsJVMKt.listOf(message2), "TextPushGuideManager.setTextPushGuideMsg");
                DefaultIMOpenPushService.LJIILIIL().LJIIJ("show", "send_message");
            }
            C1754270vdu.LJII().LJFF(0.0d, "");
        }
    }

    public final Message LIZJ(String str, String str2, String str3) {
        String str4 = str;
        String str5 = str3;
        IMNoticeLocalInsertUtil iMNoticeLocalInsertUtil = IMNoticeLocalInsertUtil.LIZ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IconNoticePiece("text_push_guide_notice_icon", 16, 16));
        String str6 = C1ITA.LJFF;
        if (str6 == null) {
            str6 = "开启消息通知，及时接收对方消息";
        }
        arrayList.add(new TextNoticePiece(str6, true));
        String str7 = C1ITA.LJI;
        if (str7 == null) {
            str7 = "去开启";
        }
        Pair[] pairArr = new Pair[3];
        String str8 = "";
        if (str5 == null) {
            str5 = "";
        }
        pairArr[0] = TuplesKt.to("text_notice", str5);
        if (str4 == null) {
            str4 = "";
        }
        pairArr[1] = TuplesKt.to("group_id", str4);
        if (str2 != null) {
            str8 = str2;
        }
        pairArr[2] = TuplesKt.to("rule_id", str8);
        arrayList.add(new ClickNoticePiece(str7, 100001, null, MapsKt__MapsKt.mapOf(pairArr), true));
        SystemContent systemContentClientSetTipsSystemContent = iMNoticeLocalInsertUtil.clientSetTipsSystemContent(100, "text_notice", arrayList);
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(C1723450uqC.LIZ().LJII(this.c.getConversationId()));
        builderLIZ.msgType(1);
        builderLIZ.content(GsonUtil.LJIIJJI(systemContentClientSetTipsSystemContent));
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(2);
        messageBuild.putLocalCache(-1, Boolean.TRUE);
        return messageBuild;
    }

    public final Message LIZLLL(String str, String str2, String str3, String str4) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.c.getConversationId());
        if (conversationLJII == null) {
            return null;
        }
        if (C581150Mk2.LIZ) {
            return LIZJ(str2, str3, str4);
        }
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(conversationLJII);
        builderLIZ.msgType(9989);
        builderLIZ.content(str);
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(2);
        messageBuild.putLocalCache(-1, Boolean.TRUE);
        return messageBuild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0vSi, androidx.recyclerview.widget.RecyclerView$AdapterDataObserver] */
    public C1747320vSh(AdapterController adapterController, LifecycleOwner lifecycleOwner, SessionInfo sessionInfo, C1714960ucV messageHandle, Fragment fragment) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(messageHandle, "messageHandle");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = adapterController;
        this.b = lifecycleOwner;
        this.c = sessionInfo;
        this.d = messageHandle;
        this.e = fragment;
        this.g = ((C785380Ukf) TextPushGuideSettings.LIZIZ.getValue()).LIZJ();
        lifecycleOwner.getLifecycle().addObserver(this);
        ?? r0 = new RecyclerView.AdapterDataObserver() { // from class: X.0vSi
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i2, int i3) {
                AdapterController<Message> adapterController2;
                int i4;
                String str;
                String str2;
                super.onItemRangeInserted(i2, i3);
                final C1747320vSh c1747320vSh = this.LIZ;
                c1747320vSh.getClass();
                if (((C1748360vUN) IMContinuesChatPushGuideLocalSetting.LIZIZ.getValue()).LIZLLL()) {
                    AdapterController<Message> adapterController3 = c1747320vSh.a;
                    if (adapterController3 != null) {
                        if (adapterController3.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY).isEmpty()) {
                            IMLog.LIZIZ("TextPushGuideManager", "MessageList is Empty");
                            return;
                        }
                        Message message = (Message) CollectionsKt___CollectionsKt.first((List) c1747320vSh.a.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY));
                        if (C1747320vSh.i != null || !C1747320vSh.LJFF(Integer.valueOf(message.getMsgType()))) {
                            return;
                        }
                        boolean z = C581150Mk2.LIZ;
                        if (z) {
                            str = "开启消息通知，及时接收对方消息 去开启";
                        } else {
                            str = "想及时收到对方的回复，快去打开消息推送设置吧。";
                        }
                        if (z) {
                            str2 = "去开启";
                        } else {
                            str2 = "打开消息推送设置";
                        }
                        C1747340vSj.LIZ(c1747320vSh.LIZIZ(str, str2, 0.0d, "", "0"));
                        Message message2 = C1747320vSh.i;
                        if (message2 == null) {
                            return;
                        }
                        C1747320vSh.j = c1747320vSh.c.getConversationId();
                        c1747320vSh.d.LIZ(CollectionsKt__CollectionsJVMKt.listOf(message2), "TextPushGuideManager.setTextPushGuideMsg");
                        DefaultIMOpenPushService.LJIILIIL().LJIIJ("show", "send_message");
                        return;
                    }
                    return;
                }
                INotificationService iNotificationServiceLJII = C1754270vdu.LJII();
                SessionInfo sessionInfo2 = c1747320vSh.c;
                DefaultIMOpenPushService.LJIILIIL().LIZ();
                if (!iNotificationServiceLJII.LJ(false, sessionInfo2) || (adapterController2 = c1747320vSh.a) == null) {
                    return;
                }
                List<Message> listLJIILLIIL = adapterController2.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY);
                if (listLJIILLIIL.isEmpty()) {
                    IMLog.LIZIZ("TextPushGuideManager", "MessageList is Empty");
                    return;
                }
                Message message3 = (Message) CollectionsKt___CollectionsKt.first((List) listLJIILLIIL);
                if (ImPushGuideUnificationExp.LIZIZ().getNotice_use_psort()) {
                    if (c1747320vSh.a == null || C1747320vSh.i != null || !message3.isSelf() || !C1747320vSh.LJFF(Integer.valueOf(message3.getMsgType())) || message3.getMsgStatus() == 5 || (i4 = c1747320vSh.h) > c1747320vSh.g) {
                        return;
                    }
                    c1747320vSh.h = i4 + 1;
                    if ((ImReplyFriendsPushExp.LIZ & 2) != 0) {
                        final AdapterController<Message> adapterController4 = c1747320vSh.a;
                        if (adapterController4 == null) {
                            return;
                        }
                        PlatformAbility.LIZIZ.getAwemePush().LJIIIIZZ(new Function4<String, String, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.push.guide.TextPushGuideManager$registerPitayaV2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(String str3, String str4, String str5, String str6) {
                                String contentStr = str3;
                                String groupId = str4;
                                String ruleId = str5;
                                String textNotice = str6;
                                Intrinsics.checkNotNullParameter(contentStr, "contentStr");
                                Intrinsics.checkNotNullParameter(groupId, "groupId");
                                Intrinsics.checkNotNullParameter(ruleId, "ruleId");
                                Intrinsics.checkNotNullParameter(textNotice, "textNotice");
                                Message message4 = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) adapterController4.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY));
                                if (message4 != null && C1747320vSh.i == null) {
                                    C1747320vSh c1747320vSh2 = c1747320vSh;
                                    Integer numValueOf = Integer.valueOf(message4.getMsgType());
                                    c1747320vSh2.getClass();
                                    if (C1747320vSh.LJFF(numValueOf)) {
                                        C1747340vSj.LIZ(c1747320vSh.LIZLLL(contentStr, groupId, ruleId, textNotice));
                                        Message message5 = C1747320vSh.i;
                                        if (message5 != null) {
                                            C1747320vSh c1747320vSh3 = c1747320vSh;
                                            C1747320vSh.j = c1747320vSh3.c.getConversationId();
                                            c1747320vSh3.d.LIZ(CollectionsKt__CollectionsJVMKt.listOf(message5), "TextPushGuideManager.registerPitayaV2");
                                            DefaultIMOpenPushService.LJIILIIL().LJIIJ("show", "send_message");
                                        }
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                    PushGuideManager.LIZ.getClass();
                    PushGuideManager.LJIIJJI("first_send_message").subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(c1747320vSh, 395), 38), new AConsumerS121S0100000_34(new ALambdaS507S0200000_34(c1747320vSh, message3, 43), 38));
                    return;
                }
                c1747320vSh.LJ(message3);
            }
        };
        this.f = r0;
        if (adapterController != 0) {
            adapterController.LJIILJJIL(r0);
        }
        messageHandle.LIZIZ(this);
    }

    public final Message LIZIZ(String str, String str2, double d, String str3, String str4) {
        if (C581150Mk2.LIZ) {
            return LIZJ(String.valueOf(d), str4, null);
        }
        TextPushGuideContent textPushGuideContent = new TextPushGuideContent();
        textPushGuideContent.setPushContent(str);
        textPushGuideContent.setPushKey(str2);
        textPushGuideContent.setGroupId(Double.valueOf(d));
        textPushGuideContent.setRuleId(str4);
        textPushGuideContent.setExtraStr(str3);
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(C1723450uqC.LIZ().LJII(this.c.getConversationId()));
        builderLIZ.msgType(9989);
        builderLIZ.content(GsonUtil.LJIIJJI(textPushGuideContent));
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(2);
        messageBuild.putLocalCache(-1, Boolean.TRUE);
        return messageBuild;
    }
}
