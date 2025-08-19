package X;

import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfig;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0rkR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604560rkR {
    public static JSONObject LIZ(BaseEnterUserMessage baseEnterUserMessage) throws JSONException {
        IMemberMessage.IEffectConfigBean iEffectConfigBean;
        JSONObject jSONObject = new JSONObject();
        if (baseEnterUserMessage != null && (iEffectConfigBean = baseEnterUserMessage.LJIIJ) != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "anim_asset_id", String.valueOf(iEffectConfigBean.getAnimAssetId()));
            BaseMonitor.LJIILJJIL(jSONObject, "center_anim_asset_id", String.valueOf(iEffectConfigBean.getCenterAnimAssetId()));
            BaseMonitor.LJIILJJIL(jSONObject, "mp4_anim_asset_id", String.valueOf(iEffectConfigBean.getCenterMP4AnimAssetId()));
        }
        return jSONObject;
    }

    @JvmStatic
    public static void LJFF(BaseEnterUserMessage msg) {
        String dressId;
        C1604570rkS c1604570rkS;
        IDressProfilePreviewConfig iDressProfilePreviewConfig;
        InterfaceC1604640rkZ interfaceC1604640rkZLJII;
        Map<String, ? extends ITextPiece> textValueOverrides;
        InterfaceC1591810rPs roomDataContext;
        User user;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str = msg.LIZ;
        boolean z = false;
        if (str != null && str.length() > 0) {
            z = true;
        }
        if (z) {
            String str2 = msg.LIZ;
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            String idString = null;
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (user = roomDataContext.getUser()) != null) {
                idString = user.getIdString();
            }
            if (Intrinsics.areEqual(str2, idString)) {
                return;
            }
        }
        IMemberMessage.IEffectConfigBean iEffectConfigBean = msg.LJIIJ;
        if (iEffectConfigBean == null || (dressId = iEffectConfigBean.getDressId()) == null || (c1604570rkS = (C1604570rkS) C1635900sYz.LIZ().getDressData(dressId, 2, "RevenueUtilsKt.prepareDressProfilePreview")) == null || (iDressProfilePreviewConfig = c1604570rkS.LJIILIIL) == null || (interfaceC1604640rkZLJII = C1635900sYz.LJII()) == null || (textValueOverrides = iEffectConfigBean.getTextValueOverrides()) == null || iDressProfilePreviewConfig.getProfilePreviewAssetId() <= 0) {
            return;
        }
        C1604850rku c1604850rku = new C1604850rku(iDressProfilePreviewConfig, c1604570rkS, textValueOverrides, msg.LIZJ);
        c1604850rku.LIZIZ.put("wear_id", dressId);
        interfaceC1604640rkZLJII.Ri1(c1604850rku);
    }

    public static boolean LIZJ(BaseEnterUserMessage baseEnterUserMessage, String str) {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(baseEnterUserMessage, "<this>");
        String str2 = baseEnterUserMessage.LIZ;
        if (str == null) {
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                str = iMiddlewareUserCenterUser.getCurrentUserIdStr();
            } else {
                str = null;
            }
        }
        return Intrinsics.areEqual(str2, str);
    }

    public static C1605920rmd LIZIZ(int i, int i2, int i3) {
        int iLJJI = C1621630sBy.LJJI();
        Float value = new SettingKey<Float>() { // from class: X.01jz
            {
                Float.valueOf(450.0f);
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        int iMin = Math.min(iLJJI, C1621630sBy.LIZJ(value.floatValue()));
        int i4 = (i2 * iMin) / i;
        return new C1605920rmd(i3 - (i4 / 2), iMin, i4);
    }

    public static void LIZLLL(BaseEnterUserMessage msg, String step, boolean z, String str, JSONObject jSONObject) {
        String currentUserIdStr;
        IRoom value;
        int type;
        String dressId;
        String idStr;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(step, "step");
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        String anchorId = null;
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        if (!LIZJ(msg, currentUserIdStr)) {
            return;
        }
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        IMemberMessage.IEffectConfigBean iEffectConfigBean = msg.LJIIJ;
        if (iEffectConfigBean != null) {
            type = iEffectConfigBean.getType();
        } else {
            type = -1;
        }
        sb.append(type);
        sb.append('_');
        IMemberMessage.IEffectConfigBean iEffectConfigBean2 = msg.LJIIJ;
        if (iEffectConfigBean2 == null || (dressId = iEffectConfigBean2.getDressId()) == null) {
            dressId = "";
        }
        sb.append(dressId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[trace user enter] step=");
        sb2.append(step);
        sb2.append(", error=");
        sb2.append(str);
        sb2.append(", message=");
        sb2.append(msg.LJIILLIIL);
        ALogger.d("RevenueUtils", StringBuilderCache.release(sb2));
        if (value != null) {
            anchorId = value.getAnchorId();
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        TraceMonitor.monitorEvent(new C2237351Cao("ttlive_privilege_user_enter", "user_enter", strRelease, "webcast_client_privilege_user_enter", step, idStr, anchorId, currentUserIdStr, Integer.valueOf(z ? 1 : 0), str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("message_id", Long.valueOf(msg.LJIILLIIL))), 8), jSONObject);
    }
}
