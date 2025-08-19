package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X4Y, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X4Y {
    public static final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        CrashlyticsWrapper.log(4, "ATheme_SwitchActivity", str);
    }

    public static final void LIZIZ(String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map, "com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivityKt", "com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivityKt", "mob", "(Ljava/lang/String;Ljava/util/Map;)V", ProfileManager.VERSION);
    }
}
