package X;

import Y.AActionS585S0100000_22;
import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.model.RechargeCurrentCacheData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileFollowInfo;
import com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityMainRoom;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.RoomGameData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomGameDataChannelConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0atS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956670atS {
    public final InterfaceC956700atV LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final MutableLiveData<Integer> LIZLLL;

    public C956670atS(InterfaceC956700atV profileViewModel) {
        Intrinsics.checkNotNullParameter(profileViewModel, "profileViewModel");
        this.LIZ = profileViewModel;
        this.LIZLLL = new MutableLiveData<>();
    }

    public final void LIZIZ(int i) {
        if (i == 0 && this.LIZJ) {
            i = 3;
        }
        this.LIZ.I().setFollowStatus(i);
        if (this.LIZ.vV()) {
            this.LIZLLL.postValue(Integer.valueOf(i));
        }
    }

    public final void LIZ(final Context context, final String clickPosition, final String mFromSource) throws JSONException {
        String str;
        boolean z;
        HashMap<String, String> followExtraParamsMap;
        ICommunityMainRoom iCommunityMainRoom;
        RoomGameData gameData;
        RoomGameDataChannelConfig roomGameDataChannelConfig;
        String gameId;
        String fusionTagId;
        Object obj;
        String idString;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Intrinsics.checkNotNullParameter(mFromSource, "mFromSource");
        final NewProfileUser newProfileUserI = this.LIZ.I();
        C955830as6 c955830as6Qi = this.LIZ.Qi();
        final InterfaceC955840as7 room = this.LIZ.getRoom();
        final String idStr = this.LIZ.I().baseProfileInfo.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
        final DataCenter dataCenterBc = this.LIZ.Bc();
        final IRoom iRoomF50 = this.LIZ.f50();
        if (c955830as6Qi.LJFF) {
            str = "live_anchor_c_audience";
        } else if (c955830as6Qi.LJ) {
            str = "live_audience_c_anchor";
        } else if (c955830as6Qi.LJI) {
            str = "right_anchor";
        } else if (c955830as6Qi.LJII) {
            str = "link_room_fight";
        } else {
            str = "live_audience_c_audience";
        }
        if (!newProfileUserI.isFollowing()) {
            if (dataCenterBc != null) {
                this.LIZ.ph().getClass();
                Intrinsics.checkNotNullParameter(room, "room");
                if (Intrinsics.areEqual(idStr, room.getOwnerUserIdStr())) {
                    if (DouPlusUtil.LIZJ(dataCenterBc)) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            String ownerUserIdStr = room.getOwnerUserIdStr();
                            ownerUserIdStr.toString();
                            jSONObject.put("anchor_id", ownerUserIdStr);
                            jSONObject.put("room_id", room.getId());
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.use3.new17", "ldouplu1foltra", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        C0BZY.LIZJ().getLiveRoomEventParamUtils().handleLiveAdExtraData(jSONObject);
                        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                        C956800atf c956800atf = new C956800atf();
                        c956800atf.LIZ(jSONObject);
                        c956800atf.LIZIZ(DouPlusUtil.LJ(dataCenterBc));
                        iLiveDouPlusService.logEvent(true, "live_ad", "follow", c956800atf.LIZ);
                    }
                    if (DouPlusUtil.LIZLLL(dataCenterBc)) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            IBaseUser owner = room.getOwner();
                            if (owner != null) {
                                idString = owner.getIdString();
                            } else {
                                idString = null;
                            }
                            jSONObject2.put("anchor_id", idString);
                            jSONObject2.put("room_id", String.valueOf(room.getId()));
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.l.pr.use3.new17", "ldouplu1foltra", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        C0BZY.LIZJ().getLiveRoomEventParamUtils().handleLiveAdExtraData(jSONObject2);
                        ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                        C956800atf c956800atf2 = new C956800atf();
                        c956800atf2.LIZ(jSONObject2);
                        c956800atf2.LIZIZ(DouPlusUtil.LJFF(dataCenterBc));
                        iLiveDouPlusService2.logEvent(true, "live_ad", "follow", c956800atf2.LIZ);
                    }
                }
            }
            NewProfileTrackUseCase newProfileTrackUseCasePh = this.LIZ.ph();
            boolean z2 = !newProfileUserI.isFollowing();
            ProfileFollowInfo profileFollowInfo = newProfileUserI.followInfo;
            if (profileFollowInfo != null && profileFollowInfo.getFollowStatus() == 3) {
                z = true;
            } else {
                z = false;
            }
            newProfileTrackUseCasePh.LJIIL(mFromSource, clickPosition, z2, z);
            NewProfileTrackUseCase newProfileTrackUseCasePh2 = this.LIZ.ph();
            newProfileTrackUseCasePh2.getClass();
            try {
                IRoom iRoomLIZIZ = newProfileTrackUseCasePh2.LIZ.getRoom().LIZIZ();
                if ((iRoomLIZIZ instanceof IRoom) && iRoomLIZIZ != null && (iCommunityMainRoom = (ICommunityMainRoom) iRoomLIZIZ.castTo(ICommunityMainRoom.class)) != null && (gameData = iCommunityMainRoom.getGameData()) != null && (roomGameDataChannelConfig = gameData.getRoomGameDataChannelConfig()) != null && (gameId = roomGameDataChannelConfig.getGameId()) != null && gameId.length() != 0 && (fusionTagId = roomGameDataChannelConfig.getFusionTagId()) != null && fusionTagId.length() != 0) {
                    String idStr2 = newProfileTrackUseCasePh2.LIZ.I().baseProfileInfo.getIdStr();
                    Intrinsics.checkNotNullExpressionValue(idStr2, "<get-idStr>(...)");
                    if (Intrinsics.areEqual(idStr2, iRoomLIZIZ.getAnchorId())) {
                        HashMap map = new HashMap();
                        String gameId2 = roomGameDataChannelConfig.getGameId();
                        String str2 = "";
                        if (gameId2 == null) {
                            gameId2 = "";
                        }
                        map.put("game_id", gameId2);
                        map.put("action_type", "follow");
                        String creativeId = LiveAdLog.inst().getCreativeId();
                        if (creativeId == null || creativeId.length() == 0) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        map.put("is_ads", obj);
                        map.put("host_id", iRoomLIZIZ.getAnchorId());
                        map.put("content_id", String.valueOf(iRoomLIZIZ.getId()));
                        map.put(Scene.SCENE_SERVICE, "0");
                        String requestId = iRoomLIZIZ.getRequestId();
                        if (requestId != null) {
                            str2 = requestId;
                        }
                        map.put("req_id", str2);
                        C0BZY.LIZJ().getIHostGameCP().LIZJ(map);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.pr.use3.new17", "lfolgacp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            String requestId2 = room.getRequestId();
            long id = room.getId();
            String labels = room.getLabels();
            if (!this.LIZIZ) {
                this.LIZIZ = true;
                FollowParams.BuilderForKt builderForKt = new FollowParams.BuilderForKt();
                builderForKt.setUserId(idStr);
                FollowParams.BuilderForKt builderForKt2 = builderForKt;
                builderForKt2.setRequestId(requestId2);
                builderForKt2.setEnterLiveSource("live_detail");
                builderForKt2.setFromLabel(str);
                builderForKt2.setRoomId(id);
                builderForKt2.setRoomLabels(labels);
                UserProfileEvent userProfileEventIc = this.LIZ.ic();
                if (userProfileEventIc == null || (followExtraParamsMap = userProfileEventIc.getExtraFollowParams()) == null) {
                    followExtraParamsMap = LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_DEFAULT);
                }
                builderForKt2.setExtraParams(followExtraParamsMap);
                Disposable disposableSubscribe = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().followWithSync(context, iRoomF50, builderForKt2.build()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 124), 37), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 125), 37), new AActionS585S0100000_22(this, 1));
                if (disposableSubscribe != null) {
                    C957410aue c957410aueBq0 = this.LIZ.Bq0();
                    c957410aueBq0.getClass();
                    c957410aueBq0.LIZ.add(disposableSubscribe);
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual("anchor_recommend", clickPosition)) {
            return;
        }
        C0BVD.LIZ().getClass();
        LiveDialog.Builder builderLIZIZ = C0BVD.LIZIZ(context);
        builderLIZIZ.LJFF(R.string.__res_0x7f11a3ee);
        final String str3 = str;
        builderLIZIZ.LIZIZ(0, R.string.__res_0x7f11a812, new DialogInterface.OnClickListener() { // from class: X.0atT
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
                Activity activity;
                HashMap<String, String> followExtraParamsMap2;
                RechargeCurrentCacheData currentRechargeCacheDataObject = ((InterfaceC21151417jB) C1486650ogG.LIZJ(InterfaceC21151417jB.class)).getCurrentRechargeCacheDataObject();
                boolean z3 = false;
                if (currentRechargeCacheDataObject != null) {
                    currentRechargeCacheDataObject.setFollowed(false);
                }
                dialogInterface.dismiss();
                if (newProfileUserI.followInfo == null) {
                    return;
                }
                DataCenter dataCenter = dataCenterBc;
                if (dataCenter != null) {
                    C956670atS c956670atS = this;
                    Context context2 = context;
                    InterfaceC955840as7 room2 = room;
                    String userId = idStr;
                    c956670atS.LIZ.ph().getClass();
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(room2, "room");
                    Intrinsics.checkNotNullParameter(userId, "userId");
                    if (Intrinsics.areEqual(userId, room2.getOwnerUserIdStr())) {
                        if (DouPlusUtil.LIZJ(dataCenter)) {
                            JSONObject jSONObject3 = new JSONObject();
                            try {
                                String ownerUserIdStr2 = room2.getOwnerUserIdStr();
                                ownerUserIdStr2.toString();
                                jSONObject3.put("anchor_id", ownerUserIdStr2);
                                jSONObject3.put("room_id", room2.getId());
                            } catch (JSONException e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.a.l.pr.use3.new17", "lcom7adcan1foltra", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            }
                            ILiveDouPlusService iLiveDouPlusService3 = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                            C956800atf c956800atf3 = new C956800atf();
                            c956800atf3.LIZ(jSONObject3);
                            c956800atf3.LIZIZ(DouPlusUtil.LJ(dataCenter));
                            iLiveDouPlusService3.logEvent(true, "live_ad", "follow_cancel", c956800atf3.LIZ);
                        }
                        if (DouPlusUtil.LIZLLL(dataCenter)) {
                            JSONObject jSONObject4 = new JSONObject();
                            try {
                                String ownerUserIdStr3 = room2.getOwnerUserIdStr();
                                ownerUserIdStr3.toString();
                                jSONObject4.put("anchor_id", ownerUserIdStr3);
                                jSONObject4.put("room_id", room2.getId());
                            } catch (JSONException e4) {
                                CatcherTrace.reportThrowable(e4, "c.b.a.l.pr.use3.new17", "lcom7adcan1foltra", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            }
                            ILiveDouPlusService iLiveDouPlusService4 = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                            C956800atf c956800atf4 = new C956800atf();
                            c956800atf4.LIZ(jSONObject4);
                            c956800atf4.LIZIZ(DouPlusUtil.LJFF(dataCenter));
                            iLiveDouPlusService4.logEvent(true, "live_ad", "follow_cancel", c956800atf4.LIZ);
                        }
                    }
                }
                NewProfileTrackUseCase newProfileTrackUseCasePh3 = this.LIZ.ph();
                boolean z4 = !newProfileUserI.isFollowing();
                ProfileFollowInfo profileFollowInfo2 = newProfileUserI.followInfo;
                if (profileFollowInfo2 != null && profileFollowInfo2.getFollowStatus() == 3) {
                    z3 = true;
                }
                newProfileTrackUseCasePh3.LJIIL(mFromSource, clickPosition, z4, z3);
                C956670atS c956670atS2 = this;
                Context context3 = context;
                IRoom iRoom = iRoomF50;
                int followStatus = (int) newProfileUserI.followInfo.getFollowStatus();
                String str4 = idStr;
                long id2 = room.getId();
                String str5 = str3;
                c956670atS2.getClass();
                if (context3 instanceof Fragment) {
                    activity = ((Fragment) context3).getActivity();
                } else {
                    activity = null;
                }
                if (context3 instanceof Activity) {
                    activity = (Activity) context3;
                }
                if (activity != null) {
                    UnFollowParams.BuilderForKt builderForKt3 = new UnFollowParams.BuilderForKt();
                    builderForKt3.setActivity(activity);
                    builderForKt3.setUserId(str4);
                    UnFollowParams.BuilderForKt builderForKt4 = builderForKt3;
                    builderForKt4.setFollowStatus(followStatus);
                    builderForKt4.setFromLabel(str5);
                    builderForKt4.setRoomId(id2);
                    UserProfileEvent userProfileEventIc2 = c956670atS2.LIZ.ic();
                    if (userProfileEventIc2 == null || (followExtraParamsMap2 = userProfileEventIc2.getExtraFollowParams()) == null) {
                        followExtraParamsMap2 = LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_DEFAULT);
                    }
                    builderForKt4.setExtraParams(followExtraParamsMap2);
                    Disposable disposableSubscribe2 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().unFollowWithSync(context3, iRoom, builderForKt4.build()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(c956670atS2, 126), 37), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(53), 37));
                    if (disposableSubscribe2 != null) {
                        C957410aue c957410aueBq02 = c956670atS2.LIZ.Bq0();
                        c957410aueBq02.getClass();
                        c957410aueBq02.LIZ.add(disposableSubscribe2);
                    }
                }
            }
        });
        builderLIZIZ.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0aud
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builderLIZIZ.LJII();
    }
}
