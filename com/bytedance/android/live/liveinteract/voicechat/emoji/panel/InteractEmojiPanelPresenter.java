package com.bytedance.android.live.liveinteract.voicechat.emoji.panel;

import X.AbstractC19783912Ly;
import X.C06GX;
import X.C0A2M;
import X.C0AZ6;
import X.C12M5;
import X.C1637570sbg;
import X.C309360Bxj;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.model.ContributeShowResponse;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.IInteractEntranceResponse;
import com.bytedance.android.livesdk.message.model.KtvHostConfig;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS1S0102100_5;
import kotlin.jvm.internal.ALambdaS22S0200100_5;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS88S1200000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class InteractEmojiPanelPresenter extends C06GX<C0AZ6> {
    public boolean b;
    public boolean c;
    public long d;
    public final CompositeDisposable e = new CompositeDisposable();

    @Override // X.C06GX
    public final void detachView() {
        super.detachView();
        this.e.clear();
    }

    public final void LJJJJL(long j, String targetUserId) {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Observable<ContributeShowResponse> observableContributeShow = ((LinkApi) LiveClient.get().getService(LinkApi.class)).contributeShow(j, KtExtFunsKt.parseLong(targetUserId), targetUserId, 0L, 1L);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableContributeShow.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 59), 206), new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 60), 206));
    }

    public final void LJJJJLL(long j, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Observable<C12M5<IInteractEntranceResponse>> observableFetchInteractEntrances = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).fetchInteractEntrances(j, KtExtFunsKt.parseLong(userId), userId);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableFetchInteractEntrances.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 61), 206), new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 62), 206));
    }

    public final void LJJJZ(LinkApi.UpdateMcAction action, String userId, Function1 onSuccess) {
        long roomId;
        IRoom value;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (C309360Bxj.LJIIJ() == null) {
            return;
        }
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        Single<AbstractC19783912Ly> singleUpdateMcStatus = linkApi.updateMcStatus(roomId, KtExtFunsKt.parseLong(userId), userId, action.ordinal());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleUpdateMcStatus.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS88S1200000_6(action, (LinkApi.UpdateMcAction) userId, (String) onSuccess, (Function1<? super KtvHostConfig.UpdateMcStatus, Unit>) 1), 206), new AConsumerS94S0100000_6(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.liveinteract.voicechat.emoji.panel.InteractEmojiPanelPresenter$updateMcStatus$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update_mc_status failed ");
                sb.append(th);
                ALogger.e("update_mc_status", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 206)), this.e);
    }

    public final void LJJJLIIL(IRoom room, IBaseUser iBaseUser, Function1<? super IBaseUser, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (iBaseUser == null) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("target_uid", iBaseUser.getIdString());
        map.put("user_open_id", iBaseUser.getIdString());
        map.put("current_room_id", String.valueOf(room.getId()));
        map.put("packed_level", "2");
        map.put("request_from", "admin");
        String secUid = iBaseUser.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        map.put("sec_target_uid", secUid);
        IMiddlewareBaseInteractService iMiddlewareBaseInteractService = (IMiddlewareBaseInteractService) ServiceManager.getService(IInteractService.class);
        if (iMiddlewareBaseInteractService != null && iMiddlewareBaseInteractService.isAnonymousUser(iBaseUser.getIdString())) {
            map.put("target_display_role", "2");
        }
        RxUtilKt.LIZIZ(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().queryUserWithParamsMap(map).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(onSuccess, (Function1<? super IBaseUser, Unit>) 65), 206), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(145), 206)), this.e);
    }

    public final void LJJJJLI(int i, int i2, long j, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<C12M5<ITalkRoomEmojiListResponse>> talkRoomEmojiList = ((LinkApi) LiveClient.get().getService(LinkApi.class)).getTalkRoomEmojiList(j, i, 2, i2, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.e.add(talkRoomEmojiList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS1S0102100_5(i, i2, jCurrentTimeMillis, this, 0), 206), new AConsumerS94S0100000_6((Function1) new ALambdaS1S0102100_5(i, i2, jCurrentTimeMillis, this, 1), 206)));
    }

    public final void LJJJLL(long j, ITalkRoomDynamicEmojiFlex emoji, int i, String toUserId) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (!this.b && System.currentTimeMillis() - this.d >= 1000) {
            this.b = true;
            this.d = System.currentTimeMillis();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Observable<C12M5<C0A2M>> observableSendTalkRoomInteractEmoji = ((LinkApi) LiveClient.get().getService(LinkApi.class)).sendTalkRoomInteractEmoji(j, emoji.getEmojiId(), i, 2, toUserId, toUserId);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableSendTalkRoomInteractEmoji.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(this, emoji, jCurrentTimeMillis, 16), 206), new AConsumerS94S0100000_6((Function1) new ALambdaS22S0200100_5(this, emoji, jCurrentTimeMillis, 2), 206));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0273 A[PHI: r12
      0x0273: PHI (r12v1 boolean) = (r12v0 boolean), (r12v0 boolean), (r12v10 boolean) binds: [B:121:0x026d, B:122:0x026f, B:8:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0278 A[PHI: r11 r12
      0x0278: PHI (r11v1 boolean) = (r11v0 boolean), (r11v6 boolean) binds: [B:125:0x0274, B:11:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0278: PHI (r12v2 boolean) = (r12v1 boolean), (r12v9 boolean) binds: [B:125:0x0274, B:11:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x027d A[PHI: r8 r11 r12
      0x027d: PHI (r8v1 boolean) = (r8v0 boolean), (r8v6 boolean) binds: [B:128:0x0279, B:14:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x027d: PHI (r11v2 boolean) = (r11v1 boolean), (r11v5 boolean) binds: [B:128:0x0279, B:14:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x027d: PHI (r12v3 boolean) = (r12v2 boolean), (r12v8 boolean) binds: [B:128:0x0279, B:14:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0215  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJJZI(com.bytedance.android.livesdkapi.depend.model.live.IRoom r13, boolean r14, java.lang.String r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.emoji.panel.InteractEmojiPanelPresenter.LJJJJZI(com.bytedance.android.livesdkapi.depend.model.live.IRoom, boolean, java.lang.String, boolean):void");
    }

    public final void LJJJJZ(long j, String str, String userId, String str2, String str3) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (this.c) {
            return;
        }
        this.c = true;
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        FollowParams.BuilderForKt builderForKt = new FollowParams.BuilderForKt();
        builderForKt.setUserId(userId);
        FollowParams.BuilderForKt builderForKt2 = builderForKt;
        builderForKt2.setRequestId(str);
        builderForKt2.setEnterLiveSource("live_detail");
        builderForKt2.setFromLabel(str2);
        builderForKt2.setRoomId(j);
        builderForKt2.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.TALK_ROOM_INTERACT_PANEL));
        builderForKt2.setRoomLabels(str3);
        iMiddlewareUserCenterUser.follow(builderForKt2.build()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 63), 206), new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 64), 206));
    }

    public final void LJJJLZIJ(Activity activity, int i, String userId, String str, long j) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (this.c) {
            return;
        }
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        UnFollowParams.BuilderForKt builderForKt = new UnFollowParams.BuilderForKt();
        builderForKt.setActivity(activity);
        builderForKt.setUserId(userId);
        UnFollowParams.BuilderForKt builderForKt2 = builderForKt;
        builderForKt2.setFollowStatus(i);
        builderForKt2.setFromLabel(str);
        builderForKt2.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.TALK_ROOM_INTERACT_PANEL));
        builderForKt2.setRoomId(j);
        iMiddlewareUserCenterUser.unFollow(builderForKt2.build()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 66), 206), new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 67), 206));
    }
}
