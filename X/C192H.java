package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.192H, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C192H {
    public static final Map<Long, HashMap<String, ArrayList<String>>> LIZ = new LinkedHashMap();

    /* JADX WARN: Removed duplicated region for block: B:144:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C192H.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):org.json.JSONObject");
    }

    public static void LIZIZ(Aweme aweme, String componentKey, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId;
        Intrinsics.checkNotNullParameter(componentKey, "componentKey");
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            LIZJ(Long.valueOf(creativeId.longValue()), componentKey, str);
        }
    }

    public static void LIZJ(Long l, String componentKey, String str) {
        String strReplace$default = str;
        Intrinsics.checkNotNullParameter(componentKey, "componentKey");
        if (l == null) {
            return;
        }
        Map<Long, HashMap<String, ArrayList<String>>> map = LIZ;
        HashMap<String, ArrayList<String>> map2 = (HashMap) ((LinkedHashMap) map).get(l);
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        ArrayList<String> arrayList = map2.get(componentKey);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (strReplace$default == null) {
            strReplace$default = "";
        } else if (StringsKt__StringsJVMKt.startsWith$default(strReplace$default, "aweme://lynxview/?channel=", false, 2, null)) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, "aweme://lynxview/?channel=", "", false, 4, (Object) null);
        }
        if (!arrayList.contains(strReplace$default)) {
            arrayList.add(strReplace$default);
        }
        map2.put(componentKey, arrayList);
        map.put(l, map2);
    }
}
