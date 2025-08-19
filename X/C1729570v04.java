package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.abtest.IMGreetEmojiFilterTimeSetting;
import java.util.List;

@SettingsKey("say_hello_emoji_filter")
/* renamed from: X.0v04, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729570v04 {

    @Group(isDefault = true, value = "默认打开")
    public static final C1729580v05 LIZ = new C1729580v05();

    public static C1729580v05 LIZIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1729580v05 c1729580v05 = LIZ;
        C1729580v05 c1729580v052 = (C1729580v05) settingsManager.getValueSafely("say_hello_emoji_filter", C1729580v05.class, c1729580v05);
        if (c1729580v052 != null) {
            return c1729580v052;
        }
        return c1729580v05;
    }

    public static List LIZJ(List list) {
        if (((Boolean) IMGreetEmojiFilterTimeSetting.LIZ.getValue()).booleanValue()) {
            return LIZ(list);
        }
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(java.util.List r12) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1729570v04.LIZ(java.util.List):java.util.List");
    }
}
