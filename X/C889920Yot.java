package X;

import androidx.core.view.ViewCompat;
import com.bytedance.ies.abmock.SettingsManager;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Yot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889920Yot {
    public final Map<String, Integer> LIZ = new LinkedHashMap();
    public int LIZIZ;
    public int LIZJ;

    public static boolean LIZJ(int i) {
        return 16777217 <= i ? i < 33554432 : i == 973;
    }

    public static boolean LJ(int i) {
        return i > 33554432 || i == 972;
    }

    public static boolean LIZLLL(String str) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C367801Of c367801Of = C367901Og.LIZ;
        C367801Of c367801Of2 = (C367801Of) settingsManager.getValueSafely("search_commodity_reload_schema_settings", C367801Of.class, c367801Of);
        if (c367801Of2 != null) {
            c367801Of = c367801Of2;
        }
        Set<String> setLIZ = c367801Of.LIZ();
        if (setLIZ != null) {
            if (CollectionsKt___CollectionsKt.contains(setLIZ, str)) {
                return false;
            }
            for (String str2 : setLIZ) {
                if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int LIZIZ(String schema, boolean z) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        SearchTabIndexRollbackSwitchSettings.LIZ.getClass();
        if (SearchTabIndexRollbackSwitchSettings.LIZ().getOpenReloadOnGoodsTab() && LIZLLL(schema)) {
            if (((LinkedHashMap) this.LIZ).get(schema) == null) {
                if (z) {
                    Map<String, Integer> map = this.LIZ;
                    int i = this.LIZIZ + 1;
                    this.LIZIZ = i;
                    map.put(schema, Integer.valueOf(i + ViewCompat.MEASURED_STATE_TOO_SMALL));
                } else {
                    Map<String, Integer> map2 = this.LIZ;
                    int i2 = this.LIZJ + 1;
                    this.LIZJ = i2;
                    map2.put(schema, Integer.valueOf(i2 + a.PARSE_IS_REMOVABLE_PREINSTALLED_APK));
                }
            }
            Integer num = (Integer) ((LinkedHashMap) this.LIZ).get(schema);
            if (num == null) {
                return 973;
            }
            return num.intValue();
        }
        if (z) {
            return 973;
        }
        return 972;
    }

    public final int LIZ(SearchAggregateCommodity struct, boolean z) {
        SearchCommodityDynamicPatch dynamicPatch;
        String waterfallLayoutSchemaSingle;
        String schema;
        SearchCommodityDynamicPatch dynamicPatch2;
        Intrinsics.checkNotNullParameter(struct, "struct");
        String str = "";
        if (!z ? (dynamicPatch = struct.getDynamicPatch()) == null || (waterfallLayoutSchemaSingle = dynamicPatch.getWaterfallLayoutSchemaSingle()) == null : (dynamicPatch2 = struct.getDynamicPatch()) == null || (waterfallLayoutSchemaSingle = dynamicPatch2.getWaterfallLayoutSchema()) == null) {
            waterfallLayoutSchemaSingle = "";
        }
        if (waterfallLayoutSchemaSingle.length() == 0) {
            SearchCommodityDynamicPatch dynamicPatch3 = struct.getDynamicPatch();
            if (dynamicPatch3 != null && (schema = dynamicPatch3.getSchema()) != null) {
                str = schema;
            }
            waterfallLayoutSchemaSingle = str;
        }
        SearchTabIndexRollbackSwitchSettings.LIZ.getClass();
        if (SearchTabIndexRollbackSwitchSettings.LIZ().getOpenReloadOnGoodsTab() && LIZLLL(waterfallLayoutSchemaSingle)) {
            if (((LinkedHashMap) this.LIZ).get(waterfallLayoutSchemaSingle) == null) {
                Integer showFormat = struct.getShowFormat();
                if (showFormat != null && showFormat.intValue() == 1) {
                    Map<String, Integer> map = this.LIZ;
                    int i = this.LIZJ + 1;
                    this.LIZJ = i;
                    map.put(waterfallLayoutSchemaSingle, Integer.valueOf(i + a.PARSE_IS_REMOVABLE_PREINSTALLED_APK));
                } else {
                    Integer showFormat2 = struct.getShowFormat();
                    if (showFormat2 != null && showFormat2.intValue() == 2) {
                        if (z) {
                            Map<String, Integer> map2 = this.LIZ;
                            int i2 = this.LIZIZ + 1;
                            this.LIZIZ = i2;
                            map2.put(waterfallLayoutSchemaSingle, Integer.valueOf(i2 + ViewCompat.MEASURED_STATE_TOO_SMALL));
                        } else {
                            Map<String, Integer> map3 = this.LIZ;
                            int i3 = this.LIZJ + 1;
                            this.LIZJ = i3;
                            map3.put(waterfallLayoutSchemaSingle, Integer.valueOf(i3 + a.PARSE_IS_REMOVABLE_PREINSTALLED_APK));
                        }
                    }
                }
            }
            Integer num = (Integer) ((LinkedHashMap) this.LIZ).get(waterfallLayoutSchemaSingle);
            if (num == null) {
                return 973;
            }
            return num.intValue();
        }
        Integer showFormat3 = struct.getShowFormat();
        if (showFormat3 != null) {
            if (showFormat3.intValue() != 1) {
                if (showFormat3.intValue() == 2 && !z) {
                    return 972;
                }
            } else {
                return 972;
            }
        }
        return 973;
    }
}
