package com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel;

import X.C078W;
import X.C0AZT;
import X.C0PR3;
import X.C0PWP;
import X.C1295704vQ;
import X.C12M5;
import X.C1637570sbg;
import X.C1673506aA;
import X.C269880Ab9;
import X.C270760AcZ;
import X.C309360Bxj;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import Y.AConsumerS271S0200000_5;
import Y.AConsumerS93S0100000_5;
import Y.AObjectS145S0100000_5;
import android.content.Context;
import android.text.SpannableString;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.GroupInfo;
import com.bytedance.android.live.ktv.common.model.api.GroupInfoResponse;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.card.KtvRoomCardWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.KtvInteractGroupDialog;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS13S0000100_5;
import kotlin.jvm.internal.ALambdaS1S1100200_5;
import kotlin.jvm.internal.ALambdaS22S0200100_5;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS77S1300000_5;
import kotlin.jvm.internal.ALambdaS87S1200000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes51.dex */
public final class KtvGroupViewModel extends ViewModel implements OnMessageListener {
    public final DataCenter a;
    public final C0PR3 b;
    public final IRoom c;
    public final CompositeDisposable d;
    public final CompositeDisposable e;
    public final NextLiveData<SpannableString> f;
    public boolean g;
    public GroupInfo h;
    public final C0AZT i;
    public final AObjectS145S0100000_5 j;
    public final HashMap<String, Long> k;

    public final void Yk1() {
        long id;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONArray jSONArray = new JSONArray();
        ALogger.i("KtvGroupViewModel", "checkSetting");
        KtvRoomApi ktvRoomApi = (KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class);
        String string = jSONArray.toString();
        IRoom iRoom = this.c;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        Single<C12M5<ILinkmicAudienceSettingResponse>> audienceSettings = ktvRoomApi.getAudienceSettings(string, id);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(audienceSettings.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 99), 41), new AConsumerS93S0100000_5((Function1) new ALambdaS13S0000100_5(jCurrentTimeMillis, 16), 41)), this.d);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.d.dispose();
        this.e.dispose();
        C0AZT c0azt = this.i;
        if (c0azt != null) {
            ToolbarButton key = ToolbarButton.KTV_GROUP;
            Intrinsics.checkNotNullParameter(key, "key");
            C078W c078w = c0azt.b.get(key);
            if (c078w != null) {
                C1673506aA.LIZJ().LJFF(c078w, key);
            }
        }
        IInteractService.linkMicSettings.removeObserver(this.j);
        IMessageManager iMessageManager = (IMessageManager) this.a.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    public final void el1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GroupInfo groupInfo = this.h;
        if (groupInfo == null) {
            al1(new ALambdaS87S1200000_5(this, context, "interact_function", 3), false);
        } else {
            dl1(context, String.valueOf(Long.valueOf(groupInfo.getId())), "interact_function");
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        int i;
        LinkMicGuideMessage.JoinGroupChatGuideContent joinGroupChatGuideContent;
        String str;
        int i2;
        if (iMessage instanceof LinkMicGuideMessage) {
            if (!C270760AcZ.LJIIIIZZ()) {
                LinkMicGuideMessage msg = (LinkMicGuideMessage) iMessage;
                Intrinsics.checkNotNullParameter(msg, "msg");
                LinkMicGuideMessage.JoinGroupChatGuideContent joinGroupChatGuideContent2 = msg.joinGroupChatGuideContent;
                if (joinGroupChatGuideContent2 != null) {
                    i = joinGroupChatGuideContent2.group_type;
                } else {
                    i = 0;
                }
                if (i == LinkMicGuideMessage.GroupType.KtvGroup.value) {
                    long j = msg.guidelineType;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onMessage LinkMicGuideMessage, type:");
                    sb.append(j);
                    String strRelease = StringBuilderCache.release(sb);
                    String strLIZIZ = C269880Ab9.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(", invoke class :");
                    sb2.append(KtvGroupViewModel.class.getSimpleName());
                    ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                    if (j == 5) {
                        LinkMicGuideMessage.CreateGroupChatGuideContent createGroupChatGuideContent = msg.createGroupChatGuideContent;
                        Context context = this.b.context;
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        String headerText = createGroupChatGuideContent.headerText;
                        Intrinsics.checkNotNullExpressionValue(headerText, "headerText");
                        String bodyText = createGroupChatGuideContent.bodyText;
                        Intrinsics.checkNotNullExpressionValue(bodyText, "bodyText");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new KtvInteractGroupDialog(context, true, headerText, bodyText, null, "", "", null));
                        return;
                    }
                    if (j != 6 || (joinGroupChatGuideContent = msg.joinGroupChatGuideContent) == null) {
                        return;
                    }
                    if (this.g && joinGroupChatGuideContent.guide_source == LinkMicGuideMessage.GuideSource.SingingRank.value) {
                        String strLIZIZ2 = C269880Ab9.LIZIZ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("cannot show KtvInteractGroupDialog");
                        sb3.append(", invoke class :");
                        sb3.append(KtvGroupViewModel.class.getSimpleName());
                        ALogger.i(strLIZIZ2, StringBuilderCache.release(sb3));
                        return;
                    }
                    int i3 = joinGroupChatGuideContent.guide_source;
                    LinkMicGuideMessage.GuideSource guideSource = LinkMicGuideMessage.GuideSource.SingingRank;
                    if (i3 == guideSource.value) {
                        this.g = true;
                    }
                    if (this.b.context == null) {
                        return;
                    }
                    Context context2 = this.b.context;
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    String headerText2 = joinGroupChatGuideContent.headerText;
                    Intrinsics.checkNotNullExpressionValue(headerText2, "headerText");
                    String bodyText2 = joinGroupChatGuideContent.bodyText;
                    Intrinsics.checkNotNullExpressionValue(bodyText2, "bodyText");
                    List<ImageModel> list = joinGroupChatGuideContent.iconsList;
                    String conversationID = joinGroupChatGuideContent.conversationID;
                    Intrinsics.checkNotNullExpressionValue(conversationID, "conversationID");
                    String string = joinGroupChatGuideContent.conversationShortID.toString();
                    int i4 = joinGroupChatGuideContent.guide_source;
                    if (i4 == guideSource.value) {
                        str = "sing_rank";
                    } else if (i4 == LinkMicGuideMessage.GuideSource.Invitation.value) {
                        str = "anchor_invite";
                    } else {
                        str = "";
                    }
                    KtvInteractGroupDialog ktvInteractGroupDialog = new KtvInteractGroupDialog(context2, false, headerText2, bodyText2, list, conversationID, string, str);
                    if (joinGroupChatGuideContent.guide_source == LinkMicGuideMessage.GuideSource.Invitation.value) {
                        i2 = 24;
                    } else {
                        i2 = 23;
                    }
                    ktvInteractGroupDialog.setSource_type(i2);
                    KtvContext.L1.getClass();
                    if (C0PWP.LJI().Fl1()) {
                        String strLIZIZ3 = C269880Ab9.LIZIZ();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("is singing,show group invitation later");
                        sb4.append(", invoke class :");
                        sb4.append(KtvGroupViewModel.class.getSimpleName());
                        ALogger.i(strLIZIZ3, StringBuilderCache.release(sb4));
                        Disposable disposableKl1 = C0PWP.LJI().Kl1(null, false, new AConsumerS271S0200000_5(ktvInteractGroupDialog, this, 1));
                        if (disposableKl1 == null) {
                            return;
                        }
                        RxUtilKt.LIZIZ(disposableKl1, this.e);
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(ktvInteractGroupDialog);
                    return;
                }
            }
            String strLIZIZ4 = C269880Ab9.LIZIZ();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("cannot show KtvInteractGroupDialog");
            sb5.append(", invoke class :");
            sb5.append(KtvGroupViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ4, StringBuilderCache.release(sb5));
        }
    }

    public KtvGroupViewModel(DataCenter dataCenter, KtvRoomCardWidget widget) {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.a = dataCenter;
        this.b = widget;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.c = value;
        this.d = new CompositeDisposable();
        this.e = new CompositeDisposable();
        this.f = new NextLiveData<>();
        C0AZT c0azt = new C0AZT(widget);
        this.i = c0azt;
        AObjectS145S0100000_5 aObjectS145S0100000_5 = new AObjectS145S0100000_5(this, 25);
        this.j = aObjectS145S0100000_5;
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getIntType(), this);
        }
        IInteractService.linkMicSettings.observe(c0azt, aObjectS145S0100000_5, true);
        if (C270760AcZ.LJIIIIZZ()) {
            c0azt.LIZ(ToolbarButton.KTV_GROUP);
        }
        this.k = new HashMap<>();
    }

    public final void bl1(long j, String uid) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(uid, "uid");
        long jCurrentTimeMillis = System.currentTimeMillis() - 60000;
        Long l = this.k.get(uid);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (jCurrentTimeMillis < jLongValue) {
            ToastUtil.centerToast("当前操作过于频繁");
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inviteToKtvGroup error,shorter than one minute");
            sb.append(", invoke class :");
            sb.append(KtvGroupViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return;
        }
        al1(new ALambdaS1S1100200_5(j, uid, System.currentTimeMillis(), this, 1), false);
    }

    public final void Zk1(Context context, String page) {
        String ownerUserIdString;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IBaseUser owner;
        String realNickName;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(page, "page");
        if (!C270760AcZ.LJIIIIZZ()) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createGroup error,isn't anchor");
            sb.append(", invoke class :");
            sb.append(KtvGroupViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return;
        }
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        String strSubstring = "";
        if (interfaceC1591810rPsLJIIJ == null || (room2 = interfaceC1591810rPsLJIIJ.getRoom()) == null || (value2 = room2.getValue()) == null || (ownerUserIdString = value2.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ2 != null && (room = interfaceC1591810rPsLJIIJ2.getRoom()) != null && (value = room.getValue()) != null && (owner = value.getOwner()) != null && (realNickName = owner.getRealNickName()) != null) {
            strSubstring = realNickName;
        }
        if (strSubstring.length() > 8) {
            strSubstring = strSubstring.substring(0, 8);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        IMiddlewareHostSocial iMiddlewareHostSocial = (IMiddlewareHostSocial) ServiceManager.getService(IMiddlewareHostSocial.class);
        if (iMiddlewareHostSocial != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("{\"anchor_id\": ");
            sb2.append(ownerUserIdString);
            sb2.append('}');
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strSubstring);
            sb3.append("歌友群");
            iMiddlewareHostSocial.createCommonGroup(context, ownerUserIdString, currentScene, MapsKt__MapsKt.mapOf(TuplesKt.to("ktv_group", StringBuilderCache.release(sb2)), TuplesKt.to("group_create_type", "11"), TuplesKt.to("group_entry_limit", "{\"webcast_connect_count\": \"7\"}"), TuplesKt.to("group_name", StringBuilderCache.release(sb3))), new ALambdaS87S1200000_5(this, context, page, 2));
        }
    }

    public final void al1(Function1<? super GroupInfo, Unit> function1, boolean z) {
        Long lValueOf;
        GroupInfo groupInfo;
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGroupInfo");
        sb.append(", invoke class :");
        sb.append(KtvGroupViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        if (!z && (groupInfo = this.h) != null) {
            function1.invoke(groupInfo);
            return;
        }
        IRoom iRoom = this.c;
        if (iRoom != null && (lValueOf = Long.valueOf(iRoom.getRoomId())) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Observable<C12M5<GroupInfoResponse>> groupInfo2 = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getGroupInfo(lValueOf.longValue(), 1);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(groupInfo2.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS22S0200100_5(this, (KtvGroupViewModel) function1, (Function1<? super GroupInfo, Unit>) jCurrentTimeMillis, 12L), 41), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(this, jCurrentTimeMillis, 87), 41)), this.d);
            return;
        }
        String strLIZIZ2 = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getGroupInfo roomid is null");
        sb2.append(", invoke class :");
        sb2.append(KtvGroupViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ2, StringBuilderCache.release(sb2));
    }

    public final void cl1(final int i, final int i2, final Function1<? super Integer, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        al1(new Function1<GroupInfo, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel$joinGroup$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GroupInfo groupInfo) {
                IRoom value;
                String ownerUserIdString;
                String ownerUserIdString2;
                IMiddlewareHostSocial iMiddlewareHostSocial;
                InterfaceC1162204Zt<IRoom> room;
                IRoom value2;
                InterfaceC1162204Zt<IRoom> room2;
                GroupInfo groupInfo2 = groupInfo;
                if (groupInfo2 != null) {
                    KtvGroupViewModel ktvGroupViewModel = this.this$0;
                    int i3 = i;
                    int i4 = i2;
                    final Function1<Integer, Unit> function1 = cb;
                    String strValueOf = String.valueOf(groupInfo2.getId());
                    ktvGroupViewModel.getClass();
                    InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                    Integer numValueOf = null;
                    if (interfaceC1591810rPsLJIIJ != null && (room2 = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
                        value = room2.getValue();
                    } else {
                        value = null;
                    }
                    InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
                    if (interfaceC1591810rPsLJIIJ2 != null && (room = interfaceC1591810rPsLJIIJ2.getRoom()) != null && (value2 = room.getValue()) != null) {
                        ownerUserIdString = value2.getOwnerUserIdString();
                    } else {
                        ownerUserIdString = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("{\"anchor_id\": ");
                    sb.append(ownerUserIdString);
                    if (i3 != 24) {
                        sb.append(", \"enter_type\": ");
                        sb.append(i4);
                    }
                    sb.append('}');
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("source_type", String.valueOf(i3)), TuplesKt.to("ktv_group", String.valueOf(StringBuilderCache.release(sb))));
                    if (i3 == 24) {
                        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
                        if (iMiddleWareHostContext != null) {
                            numValueOf = Integer.valueOf(iMiddleWareHostContext.appId());
                        }
                        String strValueOf2 = String.valueOf(numValueOf);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("{\"invitee\":{\"source_app_id\":");
                        sb2.append(strValueOf2);
                        sb2.append("},\"invitor\":{\"im_user_id\":");
                        sb2.append(ownerUserIdString);
                        sb2.append('}');
                        mapMutableMapOf.put("invitation", StringBuilderCache.release(sb2));
                    }
                    if (value != null && (ownerUserIdString2 = value.getOwnerUserIdString()) != null && (iMiddlewareHostSocial = (IMiddlewareHostSocial) ServiceManager.getService(IMiddlewareHostSocial.class)) != null) {
                        Context context = ktvGroupViewModel.b.context;
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                        currentUserIdStr.toString();
                        iMiddlewareHostSocial.joinKtvGroup(context, strValueOf, strValueOf, currentUserIdStr, ownerUserIdString2, ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene(), mapMutableMapOf, new Function4<Integer, Integer, String, Long, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel$realJoinGroup$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, String str, Long l) {
                                Function1<Integer, Unit> function12 = function1;
                                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS77S1300000_5(num2, (Integer) function12, (Function1<? super Integer, Unit>) l, (Long) str, (String) 1));
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
                return Unit.INSTANCE;
            }
        }, false);
    }

    public static void dl1(Context context, String str, String str2) {
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        DialogFragment dialogFragmentStartGroupManagerFragment = ((IMiddlewareHostAction) ServiceManager.LJIIJ(IMiddlewareHostAction.class)).startGroupManagerFragment(str, "live_song", new IMiddlewareHostAction.IMFansGroupManagerCallback() { // from class: X.0AZR
            @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction.IMFansGroupManagerCallback
            public final void onBackPressed(Object obj) {
            }
        }, new IMiddlewareHostAction.IMFansGroupManagerClickCallback() { // from class: X.0AZS
            @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction.IMFansGroupManagerClickCallback
            public final void onLeftTitleClick(Object obj) {
            }
        });
        if (dialogFragmentStartGroupManagerFragment != null && fragmentActivityLIZIZ != null) {
            KtvLoggerHelper.LJJJJLI("livesdk_ktv_friends_group_detail_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("source", str2)));
            dialogFragmentStartGroupManagerFragment.show(fragmentActivityLIZIZ.getSupportFragmentManager(), "startGroupManagerFragment");
            return;
        }
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realStartGroupManagerFragment IS NULL");
        sb.append(", invoke class :");
        sb.append(KtvGroupViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
    }
}
