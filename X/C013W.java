package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("login_show_half_page_black_list")
/* renamed from: X.013W, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013W {
    public static final C013W LIZ = new C013W();

    @Group(isDefault = true, value = "default")
    public static final String[] LIZIZ;
    public static final String[] LIZJ;

    static {
        String[] strArr = new String[0];
        LIZIZ = strArr;
        String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("login_show_half_page_black_list", String[].class, strArr);
        if (strArr2 != null) {
            strArr = strArr2;
        }
        LIZJ = strArr;
    }
}
