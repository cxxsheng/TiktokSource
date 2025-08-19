package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("replace_following_list_top_text")
/* renamed from: X.00po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C241700po {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("replace_following_list_top_text", "“我”-“关注的人”中置顶");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
