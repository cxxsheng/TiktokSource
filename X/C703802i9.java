package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("search_web_loading_white_list")
/* renamed from: X.02i9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C703802i9 {

    @Group(isDefault = true, value = "默认")
    public static final String[] LIZ;
    public static final String[] LIZIZ;

    static {
        String[] strArr = {".*.baike.*.com.*"};
        LIZ = strArr;
        LIZIZ = (String[]) SettingsManager.getInstance().getValueSafely("search_web_loading_white_list", String[].class, strArr);
    }

    public static boolean LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String[] strArr = LIZIZ;
        if (strArr == null) {
            strArr = LIZ;
        }
        for (String str : strArr) {
            if (Pattern.matches(str, url)) {
                return true;
            }
        }
        return false;
    }
}
