package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("comment_image_edit_delete_text")
/* renamed from: X.00pi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C241100pi {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("comment_image_edit_delete_text", "确认删除选中的图片吗？");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
