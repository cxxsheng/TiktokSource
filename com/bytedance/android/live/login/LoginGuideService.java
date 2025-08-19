package com.bytedance.android.live.login;

import X.AbstractC1816306xC;
import X.C04YG;
import X.C07LA;
import X.C07LB;
import X.C07LC;
import X.C1802706v0;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C916080Zpz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC1702506eq;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.loginguide.LoginGuideScene;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.room.api.login.ILoginGuideService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveSettingUnloginSceneGuide;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class LoginGuideService implements ILoginGuideService {
    public final String tag = "LoginGuideService";

    @Override // com.bytedance.android.live.room.api.login.ILoginGuideService
    public C07LB createAutoLoginGuideLauncher(DataCenter dataCenter) {
        return new C07LC(dataCenter);
    }

    private final FragmentActivity getFragmentActivity(Context context) {
        if (context == null || (context instanceof Application)) {
            return null;
        }
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return getFragmentActivity(((ContextWrapper) context).getBaseContext());
    }

    @Override // com.bytedance.android.live.room.api.login.ILoginGuideService
    public boolean intercept(C07LA entrance) {
        C07LB c07lb;
        InterfaceC1702506eq interfaceC1702506eq;
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        if (!LiveSettingUnloginSceneGuide.clickJumpLoginEnable()) {
            ALogger.i(this.tag, "clickJumpLoginEnable is false");
            return false;
        }
        ActivityUtil.LIZ.getClass();
        FragmentActivity fragmentActivity = getFragmentActivity(ActivityUtil.LIZLLL());
        if (fragmentActivity == null) {
            ALogger.i(this.tag, "topActivity is null");
            return false;
        }
        if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin() || Intrinsics.areEqual(entrance.getScene(), C1802706v0.LIZJ)) {
            return false;
        }
        Object obj = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL.B6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[203])) != null) {
            obj = (ViewModel) interfaceC1702506eq.getValue();
        }
        if ((obj instanceof C07LB) && (c07lb = (C07LB) obj) != null) {
            c07lb.lO0();
        }
        toLogin(entrance, fragmentActivity);
        ALogger.i(this.tag, "intercept by unlogin");
        return true;
    }

    private final void toLogin(C07LA c07la, Activity activity) {
        Room value;
        String string;
        String strIsEcomCart;
        InterfaceC1162204Zt<Room> room;
        Room value2;
        StreamUrl streamUrl;
        String ownerUserIdString;
        InterfaceC1162204Zt<Room> room2;
        if (activity == null) {
            return;
        }
        Bundle bundle = new Bundle();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        Intrinsics.checkNotNull(filter, "null cannot be cast to non-null type com.bytedance.android.livesdk.log.filter.PageSourceFilter");
        AbstractC1816306xC abstractC1816306xC = (AbstractC1816306xC) filter;
        String str = abstractC1816306xC.LIZ.get("enter_from_merge");
        String str2 = abstractC1816306xC.LIZ.get("enter_method");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = abstractC1816306xC.LIZ.get("action_type");
        if (str4 == null) {
            str4 = "";
        }
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null) {
            value = room2.getValue();
        } else {
            value = null;
        }
        Pair[] pairArr = new Pair[5];
        boolean z = false;
        pairArr[0] = TuplesKt.to("enter_method_live", str2);
        pairArr[1] = TuplesKt.to("action_type_live", str4);
        if (value == null || (string = Long.valueOf(value.getRoomId()).toString()) == null) {
            string = "";
        }
        pairArr[2] = TuplesKt.to("room_id_live", string);
        if (value != null && (ownerUserIdString = value.getOwnerUserIdString()) != null) {
            str3 = ownerUserIdString;
        }
        pairArr[3] = TuplesKt.to("anchor_id_live", str3);
        if (value == null || (strIsEcomCart = value.isEcomCart()) == null) {
            strIsEcomCart = "0";
        }
        pairArr[4] = TuplesKt.to("is_ecom_live", strIsEcomCart);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(c07la.getLogParams());
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value2 = room.getValue()) != null && (streamUrl = value2.getStreamUrl()) != null && streamUrl.streamOrientation == 2) {
            z = true;
        }
        boolean zLJIIL = OrientationUtils.LJIIL();
        if (Intrinsics.areEqual(c07la.getScene().getId(), LoginGuideScene.LiveDefinitionBubble.INSTANCE.getId()) && z && zLJIIL) {
            mapMutableMapOf.put("enter_method", "definition_setting_icon");
        }
        bundle.putString("track_info", C916080Zpz.LIZIZ(mapMutableMapOf));
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
        builder.setEnterFrom(str);
        builder.setEnterMethod(c07la.getScene().LIZIZ);
        builder.setBundle(bundle);
        interfaceC1485280oe3User.login(activity, builder.build()).subscribe(new LiveEmptyObserver());
    }
}
