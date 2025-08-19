package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.runtime.model.SettingValueType;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Y3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02Y3 {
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
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.ru.mo.set37", "gvabty", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return SettingValueType.UNSUPPORTED;
        }
    }
}
