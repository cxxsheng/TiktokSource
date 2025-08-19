package X;

import android.net.Uri;
import com.bytedance.android.live.commonui.LIVE_VS_BANNER_HANDLE_SCHEMA;
import com.bytedance.android.live.commonui.LIVE_VS_HANDLE_SCHEMA;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07OP, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07OP {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Map<String, String> LIZJ() {
        String str;
        HashMap map = new HashMap();
        map.put("type", "popup");
        map.put("gravity", "bottom");
        if (!this.LIZ) {
            map.put("horizontal_width", "375");
            map.put("horizontal_width_percent", "0");
        }
        if (PadConfigUtils.LIZJ()) {
            map.put("pad_use_player_bottom_height", ProfileManager.VERSION);
        } else if (this.LIZIZ) {
            map.put("height", "494");
            map.put("height_percent", "0");
            map.put("use_player_bottom_height", "0");
        } else {
            map.put("use_player_bottom_height", ProfileManager.VERSION);
        }
        if (!this.LIZIZ && this.LIZ) {
            str = "0";
        } else {
            str = "8";
        }
        map.put("radius", str);
        if (FoldScreenUtils.LJFF() && FoldScreenUtils.LJ()) {
            map.put("use_player_bottom_height", "0");
            map.put("pad_use_player_bottom_height", "0");
        }
        return map;
    }

    public final String LIZIZ(String str) {
        String string;
        if (!LIVE_VS_BANNER_HANDLE_SCHEMA.INSTANCE.getValue().booleanValue()) {
            ALogger.d("VSSchemaHandler", "LIVE_VS_BANNER_HANDLE_SCHEMA false");
            return str;
        }
        Uri uriLIZ = LIZ(str);
        if (uriLIZ != null && (string = uriLIZ.toString()) != null) {
            return string;
        }
        return str;
    }

    public final Uri LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ALogger.d("VSSchemaHandler", "schema is null or empty");
            return null;
        }
        try {
            Uri uriLIZIZ = Uri.parse(str);
            ALogger.d("VSSchemaHandler", "previous: " + uriLIZIZ);
            if (!LIVE_VS_HANDLE_SCHEMA.INSTANCE.getValue().booleanValue()) {
                ALogger.d("VSSchemaHandler", "LIVE_VS_HANDLE_SCHEMA false");
                return uriLIZIZ;
            }
            for (Map.Entry entry : ((HashMap) LIZJ()).entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                Intrinsics.checkNotNull(uriLIZIZ);
                uriLIZIZ = C5790027l.LIZIZ(uriLIZIZ, str2, str3);
            }
            ALogger.d("VSSchemaHandler", "after: " + uriLIZIZ);
            return uriLIZIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_.vss2", "h", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("VSSchemaHandler", e);
            return null;
        }
    }

    public C07OP(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
