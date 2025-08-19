package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0fvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150060fvN {
    public static JSONObject LIZ;

    public static JSONObject LIZIZ() {
        Object settingsByKey;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDynamicInfoJson data=");
        ILuckyDogCommonSettingsService settingsService = LuckyDogSDK.getSettingsService();
        Object settingsByKey2 = null;
        if (settingsService != null) {
            settingsByKey = settingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.DYNAMIC, "data.common_info");
        } else {
            settingsByKey = null;
        }
        sb.append(settingsByKey);
        StringBuilderCache.release(sb);
        if (LIZ == null) {
            ILuckyDogCommonSettingsService settingsService2 = LuckyDogSDK.getSettingsService();
            if (settingsService2 != null) {
                settingsByKey2 = settingsService2.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.DYNAMIC, "data.common_info");
            }
            if (settingsByKey2 instanceof String) {
                LIZ = FormatExtensionKtKt.toJSONObject(settingsByKey2);
            } else if (settingsByKey2 instanceof JSONObject) {
                LIZ = (JSONObject) settingsByKey2;
            }
        }
        return LIZ;
    }

    public static JSONObject LIZ() {
        JSONArray jSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectLIZIZ = LIZIZ();
        if (jSONObjectLIZIZ == null || (jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject("pitaya24_build_group")) == null || (jSONArray = jSONObjectOptJSONObject.optJSONArray("push_info")) == null) {
            jSONArray = new JSONArray();
        }
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(JSONArrayProtectorUtils.getJSONObject(jSONArray, ((IntIterator) it).nextInt()));
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02BQ
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((JSONObject) t2).optLong("start_time")), Long.valueOf(((JSONObject) t3).optLong("start_time")));
            }
        });
        int size = listSortedWith.size();
        for (int i = 0; i < size; i++) {
            JSONObject jSONObject = (JSONObject) listSortedWith.get(i);
            long jOptLong = jSONObject.optLong("start_time");
            long jOptLong2 = jSONObject.optLong("end_time");
            if (jOptLong2 >= SpecActUtilImpl.LIZIZ().getServerTime()) {
                if (SpecActUtilImpl.LIZIZ().getServerTime() <= jOptLong) {
                    SpecActUtilImpl.LIZIZ().getServerTime();
                } else if (SpecActUtilImpl.LIZIZ().getServerTime() >= jOptLong && SpecActUtilImpl.LIZIZ().getServerTime() <= jOptLong2) {
                    jSONObject.optString("key");
                    jSONObject.optString("desc");
                    return jSONObject;
                }
            }
        }
        return null;
    }
}
