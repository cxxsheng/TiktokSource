package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("quick_switch_schema_disabled_appid")
/* renamed from: X.0IS8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IS8 {

    @Group(isDefault = true, value = "默认黑名单")
    public static final ArrayList<String> LIZ;
    public static final ArrayList<String> LIZIZ;

    static {
        ArrayList<String> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("2329", "568863", "561124");
        LIZ = arrayListArrayListOf;
        ArrayList<String> arrayList = (ArrayList) SettingsManager.getInstance().getValueSafely("quick_switch_schema_disabled_appid", ArrayList.class, arrayListArrayListOf);
        if (arrayList != null) {
            arrayListArrayListOf = arrayList;
        }
        LIZIZ = arrayListArrayListOf;
    }
}
