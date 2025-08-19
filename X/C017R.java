package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("ecom_search_custom_srp_btm_set")
/* renamed from: X.017R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017R {

    @Group(isDefault = true, value = "默认空")
    public static final ArrayList<String> LIZ = new ArrayList<>();

    public static boolean LIZ(String str) {
        if (StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        ArrayList arrayList = (ArrayList) SettingsManager.getInstance().getValueSafely("ecom_search_custom_srp_btm_set", ArrayList.class, LIZ);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        return arrayList.contains(str);
    }
}
