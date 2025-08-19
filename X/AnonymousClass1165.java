package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("privacy_panel_item_titles")
/* renamed from: X.1165, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1165 {

    @Group(isDefault = true, value = "默认值")
    public static final Map<String, String> LIZ;
    public static final Map<String, String> LIZIZ;

    static {
        Map<String, String> mapEmptyMap = MapsKt__MapsKt.emptyMap();
        LIZ = mapEmptyMap;
        Map<String, String> map = (Map) SettingsManager.getInstance().getValueSafely("privacy_panel_item_titles", Map.class, mapEmptyMap);
        if (map != null) {
            mapEmptyMap = map;
        }
        LIZIZ = mapEmptyMap;
    }

    @JvmStatic
    public static final String LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (Intrinsics.areEqual(id, "mate") && AnonymousClass1164.LIZIZ.LJIJJ() && C2252381Cz3.LIZIZ.LIZIZ().LJIIJ()) {
            return LIZ("mate_new_style_title");
        }
        String str = LIZIZ.get(id);
        if (str != null) {
            Map<String, String> defaultMapForMoment = null;
            boolean zContains$default = StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "时刻", false, 2, (Object) null);
            AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "时刻", "{social_brand}", false, 4, (Object) null), "日常", "{social_brand}", false, 4, (Object) null);
            if (zContains$default) {
                defaultMapForMoment = anonymousClass1164.getDefaultMapForMoment();
            }
            return anonymousClass1164.replaceBrand(strReplace$default, defaultMapForMoment);
        }
        return str;
    }
}
