package com.bytedance.android.live.liveinteract.plantform.utils;

import X.C0Q6W;
import X.C21248617yr;
import Y.AConsumerS94S0100000_6;
import Y.AOSubscribeS759S0100000_6;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkedListUserInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LinkMicJsBridgeHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventName", "event_linkmic_onlinelist_update");
        jSONObject.put("list", jSONArray);
        ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).sendEventToAllJsBridges("H5_webcastNotification", jSONObject);
    }

    @JvmStatic
    public static final void LIZ(List<? extends ILinkPlayerInfoBridge> userList) {
        Intrinsics.checkNotNullParameter(userList, "userList");
        if (userList.isEmpty()) {
            return;
        }
        if (!((Boolean) C0Q6W.r2.getValue(null, C0Q6W.LIZ[405])).booleanValue()) {
            LIZIZ(LIZJ(userList));
            return;
        }
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS759S0100000_6(userList, 0)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(90), 136), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(91), 136));
    }

    public static JSONArray LIZJ(List list) {
        Object objCreateFailure;
        long j;
        long joinChannelTime;
        long expectLeaveTime;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) it.next();
            if (iLinkPlayerInfoBridge.getUser() != null && !TextUtils.isEmpty(iLinkPlayerInfoBridge.getInteractId())) {
                IAnchorLinkUserBridge iAnchorLinkUserBridge = (IAnchorLinkUserBridge) C21248617yr.LIZLLL(IAnchorLinkUserBridge.class);
                iAnchorLinkUserBridge.setUser(iLinkPlayerInfoBridge.getUser());
                iAnchorLinkUserBridge.setKSongUid(iLinkPlayerInfoBridge.getKSongUid());
                iAnchorLinkUserBridge.setLinkMicIdStr(iLinkPlayerInfoBridge.getInteractId());
                iAnchorLinkUserBridge.setLinkMicUniqueIdStr(iLinkPlayerInfoBridge.getMLinkMicUniqueIdStr());
                iAnchorLinkUserBridge.setStatus(iLinkPlayerInfoBridge.getLinkStatus());
                iAnchorLinkUserBridge.setLinkType(iLinkPlayerInfoBridge.getLinkType());
                iAnchorLinkUserBridge.setUserPosition(iLinkPlayerInfoBridge.getUserPosition());
                iAnchorLinkUserBridge.setSilenceStatus(iLinkPlayerInfoBridge.getSilenceStatus());
                iAnchorLinkUserBridge.setModifyTime(iLinkPlayerInfoBridge.getModifyTime());
                iAnchorLinkUserBridge.setRoleType(iLinkPlayerInfoBridge.getRoleType());
                iAnchorLinkUserBridge.setMcStatus(iLinkPlayerInfoBridge.getMcStatus());
                long currentTime = 0;
                if (iLinkPlayerInfoBridge.isBackground()) {
                    j = 1;
                } else {
                    j = 0;
                }
                iAnchorLinkUserBridge.setBackground(j);
                iAnchorLinkUserBridge.setContent((IListUserContentBridge) C21248617yr.LIZLLL(IListUserContentBridge.class));
                iAnchorLinkUserBridge.setMicPosTagInfo(iLinkPlayerInfoBridge.getMicPosTagInfo());
                IListUserLinkMicAudienceContentBridge iListUserLinkMicAudienceContentBridge = (IListUserLinkMicAudienceContentBridge) C21248617yr.LIZLLL(IListUserLinkMicAudienceContentBridge.class);
                iListUserLinkMicAudienceContentBridge.setFanTicket(iLinkPlayerInfoBridge.getFanTicket());
                iListUserLinkMicAudienceContentBridge.setFanTicketFuzzyStr(iLinkPlayerInfoBridge.getFanTicketDisplayStr());
                iListUserLinkMicAudienceContentBridge.setHost(iLinkPlayerInfoBridge.isHost());
                iListUserLinkMicAudienceContentBridge.setClientVersion(iLinkPlayerInfoBridge.getClientVersion());
                iListUserLinkMicAudienceContentBridge.setAppId(iLinkPlayerInfoBridge.getAppId());
                iListUserLinkMicAudienceContentBridge.setDevicePlatform(iLinkPlayerInfoBridge.getDevicePlatform());
                ILinkedListUserInfo linkedListUserInfo = iLinkPlayerInfoBridge.getLinkedListUserInfo();
                if (linkedListUserInfo != null) {
                    joinChannelTime = linkedListUserInfo.getJoinChannelTime();
                } else {
                    joinChannelTime = 0;
                }
                iListUserLinkMicAudienceContentBridge.setJoinChannelTime(joinChannelTime);
                ILinkedListUserInfo linkedListUserInfo2 = iLinkPlayerInfoBridge.getLinkedListUserInfo();
                if (linkedListUserInfo2 != null) {
                    expectLeaveTime = linkedListUserInfo2.getExpectLeaveTime();
                } else {
                    expectLeaveTime = 0;
                }
                iListUserLinkMicAudienceContentBridge.setExpectLeaveTime(expectLeaveTime);
                ILinkedListUserInfo linkedListUserInfo3 = iLinkPlayerInfoBridge.getLinkedListUserInfo();
                if (linkedListUserInfo3 != null) {
                    currentTime = linkedListUserInfo3.getCurrentTime();
                }
                iListUserLinkMicAudienceContentBridge.setCurrentTime(currentTime);
                iListUserLinkMicAudienceContentBridge.setListUserRole(iLinkPlayerInfoBridge.getListUserRole());
                IListUserContentBridge content = iAnchorLinkUserBridge.getContent();
                if (content != null) {
                    content.setLinkMicAudienceContent(iListUserLinkMicAudienceContentBridge);
                }
                arrayList.add(iAnchorLinkUserBridge);
            }
        }
        try {
            objCreateFailure = new JSONArray(GsonProtectorUtils.toJson(GsonHelper.get(), arrayList));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.ut.lin44", "tjar", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONArray jSONArray = (JSONArray) objCreateFailure;
        if (jSONArray == null) {
            return new JSONArray();
        }
        return jSONArray;
    }
}
