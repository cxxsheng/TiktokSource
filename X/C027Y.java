package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_web_transcoding_alasrc_white_list")
/* renamed from: X.027Y, reason: invalid class name */
/* loaded from: classes.dex */
public final class C027Y {

    @Group(isDefault = true, value = "默认")
    public static final String[] LIZ;
    public static final String[] LIZIZ;

    static {
        String[] strArr = {"chat_gpt", "ai_summary", "toutiao_web", "deepqa"};
        LIZ = strArr;
        LIZIZ = (String[]) SettingsManager.getInstance().getValueSafely("search_web_transcoding_alasrc_white_list", String[].class, strArr);
    }
}
