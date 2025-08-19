package X;

import android.content.Context;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BTr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293000BTr {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String source) {
        Map<String, String> map;
        Map<String, String> map2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Intrinsics.checkNotNullParameter(source, "source");
        if (context == null) {
            C1484260ocP.LIZLLL("InteractActingUtils", "context is null", false);
            return;
        }
        C293080BTz.e.getClass();
        C293080BTz c293080BTzLIZ = C293060BTx.LIZ();
        if (c293080BTzLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c293080BTzLIZ.c.LIZ(c293080BTzLIZ, C293080BTz.f[1])) != null) {
            interfaceC1162304Zu.setValue(source);
        }
        C279860ArF value = C279870ArG.LIZ.getValue();
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LJIIJ;
        if (pluginProperty.LIZ().booleanValue()) {
            if (value != null && (map2 = value.LIZLLL) != null) {
                String str = map2.get("url");
                String str2 = map2.get("schema");
                if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append("&url=");
                    sb.append(str);
                    String strRelease = StringBuilderCache.release(sb);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("type", "3");
                    String strLIZIZ = C1472005il.LIZIZ(strRelease, linkedHashMap);
                    IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
                    if (iBaseLiveActionHandler != null) {
                        iBaseLiveActionHandler.handle(context, strLIZIZ);
                    }
                    C289910BHu.LJ(pluginProperty, Boolean.FALSE);
                    return;
                }
            }
            C1484260ocP.LIZLLL("InteractActingUtils", "互动演绎玩法开启引导面板url或schema为空", false);
            return;
        }
        if (value != null && (map = value.LIZIZ) != null) {
            String str3 = map.get("url");
            String str4 = map.get("schema");
            if (str3 != null && str3.length() != 0 && str4 != null && str4.length() != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str4);
                sb2.append("&url=");
                sb2.append(str3);
                String strRelease2 = StringBuilderCache.release(sb2);
                IBaseLiveActionHandler iBaseLiveActionHandler2 = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
                if (iBaseLiveActionHandler2 != null) {
                    iBaseLiveActionHandler2.handle(context, strRelease2);
                    return;
                }
                return;
            }
        }
        C1484260ocP.LIZLLL("InteractActingUtils", "互动演绎玩法开启面板url或schema为空", false);
    }
}
