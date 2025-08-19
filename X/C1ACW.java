package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.local_test.LocalTest;

/* renamed from: X.1ACW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ACW {
    public static String LIZ() {
        String strLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        C1ACU c1acu = (C1ACU) SettingsManager.getInstance().getValueSafely("music_luna_host_config", C1ACU.class, C1ACV.LIZ);
        if (c1acu == null) {
            c1acu = new C1ACU("api.qishui.com", "luna-api-boe.bytedance.net");
        }
        if (LocalTest.get().enableBoe()) {
            strLIZIZ = c1acu.LIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "luna-api-boe.bytedance.net";
            }
        } else {
            strLIZIZ = c1acu.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "api.qishui.com";
            }
        }
        sb.append(strLIZIZ);
        return StringBuilderCache.release(sb);
    }
}
