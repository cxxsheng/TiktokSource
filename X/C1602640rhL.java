package X;

import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessResourceConfigure;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rhL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1602640rhL {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Long l) {
        if (l != null) {
            if (l.longValue() != 1 && l.longValue() != 2) {
                if (l.longValue() == 3) {
                    return "pic";
                }
                return "";
            }
            return "logo";
        }
        return "";
    }

    public static boolean LIZLLL(BusinessConfigure businessConfigure) {
        long jCurrentTimeMillis = System.currentTimeMillis() - businessConfigure.expectedShowTS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldDiscard expected show time ");
        sb.append(Long.valueOf(businessConfigure.expectedShowTS));
        sb.append(", current time ");
        sb.append(System.currentTimeMillis());
        sb.append(", waiting time ");
        sb.append(jCurrentTimeMillis);
        sb.append(" discard duration ");
        sb.append(VSSettingKeys.LIVE_BUSINESS_INFORMATION_CONFIG.getValue().getBusinessDiscardDuration());
        ALogger.i("BusinessConfigure", StringBuilderCache.release(sb));
        if (jCurrentTimeMillis > r2.getValue().getBusinessDiscardDuration() * 1000) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(BusinessConfigure businessConfigure, String str) {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        BusinessResourceConfigure businessResourceConfigure = businessConfigure.resourceConfig;
        if (businessResourceConfigure != null) {
            lValueOf = Long.valueOf(businessResourceConfigure.resourceId);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        String strRelease = StringBuilderCache.release(sb);
        if (businessConfigure.deliveryType != 1 || str == null || str.length() == 0 || LivePluginProperties.BUSINESS_CONFIGURE_SHOW_TIME.LIZ().get(strRelease) == null) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("business resource already show, userid_resourceId is ");
        sb2.append(strRelease);
        ALogger.i("BusinessConfigure", StringBuilderCache.release(sb2));
        return false;
    }

    public static void LIZJ(String eventName, String pagePosition, BusinessConfigure businessConfigure, Map map) {
        String string;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(pagePosition, "pagePosition");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("position", "live");
        linkedHashMap.put("position_page", pagePosition);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (businessConfigure != null) {
            linkedHashMap.put("business_id", String.valueOf(businessConfigure.businessId));
            BusinessResourceConfigure businessResourceConfigure = businessConfigure.resourceConfig;
            if (businessResourceConfigure == null || (string = Long.valueOf(businessResourceConfigure.resourceId).toString()) == null) {
                string = "";
            }
            linkedHashMap.put("resource_id", string);
            linkedHashMap.put("resource_scene", LIZIZ(Long.valueOf(businessConfigure.businessType)));
        }
        AnonymousClass0701.LJIIJJI().LJIILL(eventName, "", "", "", linkedHashMap);
    }
}
