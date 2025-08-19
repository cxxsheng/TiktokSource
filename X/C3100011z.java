package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("guide_clean_storage_aweme_ids")
/* renamed from: X.011z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3100011z {
    static {
        new C3100011z();
    }

    @JvmStatic
    public static final List<String> LIZ() {
        String stringValue;
        boolean z;
        try {
            stringValue = SettingsManager.getInstance().getStringValue("guide_clean_storage_aweme_ids", "");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.set1.gui8", "gawidsset1", "java/lang/Throwable", ProfileManager.VERSION);
            stringValue = null;
        }
        if (stringValue != null && stringValue.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        return StringsKt__StringsKt.split$default((CharSequence) stringValue, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
    }
}
