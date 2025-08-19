package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297330BeK {
    public static String LIZ = "";

    public static void LIZIZ(Context context, Map map) {
        boolean zBooleanValue;
        InterfaceC307920BvP playModeService;
        C307460Buf c307460BufLJIIJ;
        String str;
        IRoom value;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
            Boolean boolLIZ = C0C07.LL.LIZ();
            Intrinsics.checkNotNull(boolLIZ);
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            Boolean boolLIZ2 = C0C07.LLJJJ.LIZ();
            Intrinsics.checkNotNull(boolLIZ2);
            zBooleanValue = boolLIZ2.booleanValue();
        }
        if (!zBooleanValue) {
            ToastUtil.centerToast(R.string.__res_0x7f118e56);
            return;
        }
        if (C0BVB.LIZ()) {
            LIZ(context, C0Q6W.LJIILL().closePanelSchema, C0Q6W.LJIILL().closePanelUrl, map);
            if (map == null || (str = (String) map.get("request_page")) == null) {
                str = "";
            }
            LIZ = str;
            return;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (playModeService = iInteractService.getPlayModeService()) != null && (c307460BufLJIIJ = playModeService.LJIIJ(29, null)) != null && !c307460BufLJIIJ.LIZJ && c307460BufLJIIJ.LJ.length() > 0) {
            ToastUtil.centerToast(c307460BufLJIIJ.LJ);
            return;
        }
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LIVE_SHOWN_ADVENTURE_LEAD_PANEL;
        if (pluginProperty.LIZ().booleanValue()) {
            LIZ(context, C0Q6W.LJIILL().startPanelSchema, C0Q6W.LJIILL().startPanelUrl, map);
        } else {
            LIZ(context, C0Q6W.LJIILL().guidePanelSchema, C0Q6W.LJIILL().guidePanelUrl, map);
            C289910BHu.LJ(pluginProperty, Boolean.TRUE);
        }
    }

    public static void LIZ(Context context, String str, String str2, Map map) {
        IRoom value;
        String ownerUserIdString;
        String string;
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClick#openStartPanel.schema:");
        sb.append(str);
        sb.append(",url:");
        sb.append(str2);
        sb.append(",params:");
        sb.append(map);
        ALogger.i("Adventure#ToolbarAdventureBehavior", StringBuilderCache.release(sb));
        if (str.length() != 0 && str2.length() != 0) {
            C07Y1 c07y1 = new C07Y1(str);
            c07y1.LIZIZ("url", str2);
            C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    c07y1LIZLLL.LIZIZ((String) entry.getKey(), (String) entry.getValue());
                }
            }
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            Long lValueOf = null;
            if (room != null) {
                value = room.getValue();
            } else {
                value = null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (value != null) {
                lValueOf = Long.valueOf(value.getId());
            }
            linkedHashMap.put("room_id", String.valueOf(lValueOf));
            if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            linkedHashMap.put("anchor_id", ownerUserIdString);
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
            if (linkUserInfoCenter == null || (string = Integer.valueOf(linkUserInfoCenter.LIZJ()).toString()) == null) {
                string = "0";
            }
            linkedHashMap.put("user_cnt", string);
            linkedHashMap.put("action_from", "start");
            linkedHashMap.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
            if (value != null && value.isLiveTypeAudio()) {
                str3 = "voice_live";
            } else {
                str3 = "video_live";
            }
            linkedHashMap.put("live_type", str3);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                c07y1LIZLLL.LIZIZ((String) entry2.getKey(), (String) entry2.getValue());
            }
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, c07y1.LIZJ());
        }
    }
}
