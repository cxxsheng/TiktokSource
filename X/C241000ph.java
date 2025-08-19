package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("comment_input_default_text")
/* renamed from: X.00ph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C241000ph {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("comment_input_default_text", "有爱评论，说点儿好听的~");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
