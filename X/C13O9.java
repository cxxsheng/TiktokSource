package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.13O9, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13O9 {
    public static final String LIZ(String str, MetaInfo metaInfo) {
        JSONObject netInfo;
        JSONObject jSONObjectOptJSONObject;
        Object next;
        JSONObject jSONObjectOptJSONObject2;
        if (str != null && PlayerSettingCenter.getUrlAddParamsFromMetaInfo().booleanValue()) {
            if ((!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "aweme/v2/play", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "aweme/v1/play", false, 2, (Object) null)) && metaInfo != null && (netInfo = metaInfo.getNetInfo()) != null && netInfo.has("dns_list") && (jSONObjectOptJSONObject = netInfo.optJSONObject("dns_list")) != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                Intrinsics.checkNotNull(itKeys);
                Iterator it = SequencesKt__SequencesKt.asSequence(itKeys).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        String str2 = (String) next;
                        Intrinsics.checkNotNull(str2);
                        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                String str3 = (String) next;
                if (str3 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str3)) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    String str4 = "?";
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "?", false, 2, (Object) null)) {
                        str4 = "&";
                    }
                    sb.append(str4);
                    sb.append("dns_info=");
                    sb.append(jSONObjectOptJSONObject2);
                    return StringBuilderCache.release(sb);
                }
                return str;
            }
            return str;
        }
        return str;
    }
}
