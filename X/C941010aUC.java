package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* renamed from: X.0aUC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941010aUC extends AbstractC1816306xC<C941020aUD> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        String str;
        C941020aUD c941020aUD = (C941020aUD) obj;
        super.filter(map, c941020aUD);
        if (c941020aUD != null) {
            map.put("windows_type", String.valueOf(c941020aUD.LIZ));
            map.put("initial_page", c941020aUD.LIZIZ);
            map.put("trigger_scene", c941020aUD.LIZJ);
            if (MiPushMessage.KEY_CONTENT.equals(c941020aUD.LIZIZ)) {
                if (c941020aUD.LIZLLL) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("is_auto_play", str);
            }
        }
    }
}
