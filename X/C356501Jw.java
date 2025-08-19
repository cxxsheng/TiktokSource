package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("f2f_dialog_content")
/* renamed from: X.01Jw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C356501Jw {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("f2f_dialog_content", "当你使用抖一抖时会向你展示附近抖一抖的其他用户。");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (Intrinsics.areEqual(stringValue, "当你使用抖一抖时会向你展示附近抖一抖的其他用户。")) {
            stringValue = ApplicationHolder.getApplication().getString(R.string.__res_0x7f113396);
            Intrinsics.checkNotNullExpressionValue(stringValue, "getString(...)");
        }
        LIZ = stringValue;
    }
}
