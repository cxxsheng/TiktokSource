package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("at_notice_invisible_text")
/* renamed from: X.010e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3053010e {
    public static final String LIZ;

    static {
        String str = "此内容不可见";
        String stringValue = SettingsManager.getInstance().getStringValue("at_notice_invisible_text", "此内容不可见");
        Intrinsics.checkNotNull(stringValue);
        if ((!StringsKt__StringsKt.isBlank(stringValue)) && stringValue != null) {
            str = stringValue;
        }
        LIZ = str;
    }
}
