package com.bytedance.android.livesdk.interactivity;

import X.C1583550rCY;
import X.C1583600rCd;
import X.C1583910rD8;
import X.C1620750sAY;
import X.C1637570sbg;
import X.C260270A1u;
import X.C260300A1x;
import X.C289910BHu;
import X.C929830aCA;
import X.C941030aUE;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1485280oe3;
import X.InterfaceC1577120r2B;
import X.InterfaceC1584170rDY;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.ICommentService;
import com.bytedance.android.livesdk.interactivity.api.base.InteractionInfoApi;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AIClone;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AICloneConvItem;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AudienceMsgOptPanelStub;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.FusionEmojiBanList;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunctionList;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InteractionInfoResult;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.LikeIconInfo;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MatchChatInfo;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MentionChatApi;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MsgOptPanel;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.RecommendShortcutEmoji;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class InteractivityContextInitHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C260300A1x c260300A1x, InteractivityContext interactivityContext, RoomContext roomContext) {
        C1620750sAY c1620750sAY = new C1620750sAY(roomContext.isAnchor().getValue().booleanValue());
        List<C260270A1u> list = c260300A1x.LIZ;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (C260270A1u c260270A1u : list) {
                Intrinsics.checkNotNull(c260270A1u);
                IMessage iMessageLIZ = c1620750sAY.LIZ(c260270A1u);
                if (iMessageLIZ != null) {
                    arrayList.add(iMessageLIZ);
                }
            }
            interactivityContext.Qf().LIZ(new ALambdaS916S0100000_32(arrayList, (List<? extends Behavior>) 465));
        }
    }

    public static void LIZJ(RoomContext roomContext, InteractivityContext interactivityContext, CompositeDisposable compositeDisposable) {
        MentionChatApi mentionChatApi;
        Observable<C941030aUE<C260300A1x>> historyMentionChat;
        Disposable disposableSubscribe;
        LiveClient liveClient = LiveClient.get();
        if (liveClient != null && (mentionChatApi = (MentionChatApi) liveClient.getService(MentionChatApi.class)) != null && (historyMentionChat = mentionChatApi.getHistoryMentionChat(roomContext.getRoom().getValue().getRoomId())) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = historyMentionChat.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(interactivityContext, roomContext, 142), 253), new AConsumerS119S0100000_32((Function1) AFLambdaS369S0000000_15.get$arr$(133), 253))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
            }
        }
    }

    public static void LIZ(InteractionInfoResult interactionInfoResult, InteractivityContext interactivityContext, RoomContext roomContext, DataCenter dataCenter) {
        List<C1583910rD8> list;
        List<AICloneConvItem> list2;
        InterfaceC1577120r2B aIEntranceManager;
        if (interactionInfoResult != null) {
            LikeIconInfo likeIconInfo = interactionInfoResult.a;
            if (likeIconInfo != null) {
                interactivityContext.getLikeIconInfo().setValue(likeIconInfo);
            }
            MatchChatInfo matchChatInfo = interactionInfoResult.d;
            if (matchChatInfo != null) {
                interactivityContext.EI0().setValue(matchChatInfo);
            }
            RecommendShortcutEmoji recommendShortcutEmoji = interactionInfoResult.e;
            if (recommendShortcutEmoji != null) {
                interactivityContext.Ow().setValue(recommendShortcutEmoji);
                PluginProperty<RecommendShortcutEmoji> pluginProperty = InterfaceC1584170rDY.LJIIIIZZ;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, recommendShortcutEmoji);
            }
            C1583600rCd c1583600rCd = interactionInfoResult.f;
            if (c1583600rCd != null) {
                interactivityContext.Zu().LIZLLL(c1583600rCd);
            }
            InputFunctionList inputFunctionList = interactionInfoResult.g;
            if (inputFunctionList != null) {
                interactivityContext.EF().LIZLLL(inputFunctionList);
            }
            FusionEmojiBanList fusionEmojiBanList = interactionInfoResult.h;
            if (fusionEmojiBanList != null) {
                ((InterfaceC1702506eq) interactivityContext.z.LIZ(interactivityContext, InteractivityPlatformContext.f6564O[24])).LIZLLL(fusionEmojiBanList);
                interactivityContext.LD0().LIZ(new ALambdaS916S0100000_32(fusionEmojiBanList, 463));
            }
            MsgOptPanel msgOptPanel = interactionInfoResult.j;
            if (msgOptPanel != null) {
                C951570alE c951570alE = interactivityContext.b1;
                KProperty<?>[] kPropertyArr = InteractivityContext.v1;
                ((InterfaceC1702506eq) c951570alE.LIZ(interactivityContext, kPropertyArr[16])).LIZLLL(msgOptPanel);
                ((InterfaceC1702406ep) interactivityContext.Z.LIZ(interactivityContext, kPropertyArr[10])).LIZ(new ALambdaS916S0100000_32(msgOptPanel, 464));
            }
            interactivityContext.getClass();
            Intrinsics.checkNotNullParameter(roomContext, "roomContext");
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            AIClone aIClone = interactionInfoResult.i;
            boolean z = false;
            if (aIClone != null && (list2 = aIClone.aiCloneList) != null && (!list2.isEmpty())) {
                interactivityContext.Bc0().LIZLLL(aIClone);
                ICommentService iCommentService = (ICommentService) ServiceManager.getService(ICommentService.class);
                if (iCommentService != null && (aIEntranceManager = iCommentService.getAIEntranceManager(roomContext, dataCenter, aIClone.aiCloneList)) != null) {
                    interactivityContext.ZW0().LIZLLL(aIEntranceManager);
                }
            }
            AudienceMsgOptPanelStub audienceMsgOptPanelStub = interactionInfoResult.k;
            if (audienceMsgOptPanelStub != null && (list = audienceMsgOptPanelStub.a) != null && !list.isEmpty()) {
                interactivityContext.c61().LIZ(new ALambdaS916S0100000_32(audienceMsgOptPanelStub, 471));
            }
            C1583550rCY c1583550rCY = interactionInfoResult.l;
            if (c1583550rCY != null) {
                InterfaceC1702406ep<Boolean> interfaceC1702406epDZ = interactivityContext.dZ();
                if (c1583550rCY.LIZ == 1) {
                    z = true;
                }
                interfaceC1702406epDZ.LIZLLL(Boolean.valueOf(z));
            }
        }
    }

    public static void LIZLLL(RoomContext roomContext, InteractivityContext interactionContext, CompositeDisposable compositeDisposable, DataCenter dataCenter) {
        String str;
        IUser currentUser;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(interactionContext, "interactionContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.interactivity.InteractivityContextInitHelper$requestInteractionInfo$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        if (str2 == null) {
            str2 = "";
        }
        InteractionInfoApi interactionInfoApi = (InteractionInfoApi) LiveClient.get().getService(InteractionInfoApi.class);
        long roomId = roomContext.getRoom().getValue().getRoomId();
        if (DataCenterMiddlewareExKt.isInPreview(dataCenter)) {
            str = "preview_feed_v2";
        } else {
            str = "enter";
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        Disposable disposableSubscribe = interactionInfoApi.getInteractionInfo(roomId, str, C929830aCA.LIZ(currentUser), str2).doOnSubscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(interactionContext, 466), 253)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS255S0300000_32(interactionContext, roomContext, dataCenter, 26), 253), new AConsumerS119S0100000_32((Function1) AFLambdaS369S0000000_15.get$arr$(134), 253));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
    }
}
