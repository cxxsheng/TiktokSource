package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.base.runtime.model.SettingValueType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Yb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C648202Yb {
    @JvmStatic
    public static SettingValueType LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String upperCase = type.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return SettingValueType.valueOf(upperCase);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.ba.ru.mo.set37", "gvabty", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return SettingValueType.UNSUPPORTED;
        }
    }
}
