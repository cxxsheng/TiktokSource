package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("learning_book_comment_rating_url_configs")
/* renamed from: X.02uY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C780702uY {
    @JvmStatic
    public static final String LIZ() {
        String strLIZ;
        C780602uX c780602uX = (C780602uX) SettingsManager.getInstance().getValueSafely("learning_book_comment_rating_url_configs", C780602uX.class, null);
        if (c780602uX == null || (strLIZ = c780602uX.LIZ()) == null) {
            return "";
        }
        return strLIZ;
    }
}
