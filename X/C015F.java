package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_web_search_transcoding_aladdin_white_list")
/* renamed from: X.015F, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015F {

    @Group(isDefault = true, value = "默认AI问答卡")
    public static final String[] LIZ;
    public static final String[] LIZIZ;

    static {
        String[] strArr = {"chat_gpt"};
        LIZ = strArr;
        LIZIZ = (String[]) SettingsManager.getInstance().getValueSafely("search_web_search_transcoding_aladdin_white_list", String[].class, strArr);
    }
}
