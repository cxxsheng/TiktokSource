package X;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0NH3, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NH3 {
    public static String LIZ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String str = "";
        String strOptString = params.optString("sku_ecom_scene_id", "");
        if (C1027390cjW.LIZ(strOptString)) {
            Intrinsics.checkNotNull(strOptString);
            for (String str2 : CollectionsKt___CollectionsKt.reversed(SequencesKt___SequencesKt.toList(StringsKt__StringsKt.splitToSequence$default((CharSequence) strOptString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)))) {
                if (StringsKt__StringsKt.contains$default((CharSequence) "1001|1005|1002|1006|1061|1003|1007|1004|1008", (CharSequence) str2, false, 2, (Object) null)) {
                    str = str2;
                }
            }
        }
        return str;
    }
}
