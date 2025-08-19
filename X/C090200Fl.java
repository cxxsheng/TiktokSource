package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("video_from_preference_new_schema")
/* renamed from: X.00Fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C090200Fl {
    public static final String LIZ;

    static {
        String str = "sslocal://webcast_redirect?entry=content_preference&url_query=enter_from%3Dhomepage_hot%26enter_method%3Dclick_preference_label";
        String stringValue = ABManager.getInstance().getStringValue(true, "video_from_preference_new_schema", 31744, "sslocal://webcast_redirect?entry=content_preference&url_query=enter_from%3Dhomepage_hot%26enter_method%3Dclick_preference_label");
        if (stringValue != null) {
            str = stringValue;
        }
        LIZ = str;
    }
}
