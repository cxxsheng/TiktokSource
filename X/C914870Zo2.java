package X;

import com.bytedance.android.gamecp.common.setting.LiveInfraSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zo2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914870Zo2 {
    public static List<C319790CYs> LIZ = new ArrayList();

    public static List LIZ() {
        Boolean bool = Boolean.TRUE;
        return CollectionsKt__CollectionsKt.mutableListOf(new C319790CYs("live_offline_patterns", bool), new C319790CYs("live_gurd_patterns", bool));
    }

    public static List LIZIZ() {
        try {
            if (!LIZ.isEmpty()) {
                return LIZ;
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.kev.liv393", "grem1con", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            C1EWE.LIZLLL("LiveKevaKeyList", null, e);
        }
        List<C319790CYs> spValue = LiveInfraSettingKeys.KEVA_REMOTE_CONFIG_SETTING_KEY.getSpValue();
        Intrinsics.checkNotNullExpressionValue(spValue, "getSpValue(...)");
        return spValue;
    }
}
