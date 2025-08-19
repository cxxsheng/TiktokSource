package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0IXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472390IXq {
    public static final SharedPreferences LIZ = C473210IaK.LIZ;
    public static final SharedPreferences.Editor LIZIZ = C473210IaK.LIZIZ;
    public static final Map<String, ArrayList<String>> LIZJ = new HashMap(256);
    public static final String LIZLLL;

    public static JSONObject LIZIZ() {
        String string = LIZ.getString("soft_links", null);
        if (string != null) {
            return new JSONObject(string);
        }
        return new JSONObject();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C481050Imy.LIZLLL());
        sb.append('/');
        LIZLLL = StringBuilderCache.release(sb);
    }

    public static ArrayList LIZ(String sourceFileMD5) {
        Intrinsics.checkNotNullParameter(sourceFileMD5, "sourceFileMD5");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Calling findLinks ");
        sb.append(sourceFileMD5);
        BdpLogger.i("StarkFileLinksDatabase", StringBuilderCache.release(sb));
        HashMap map = (HashMap) LIZJ;
        if (map.containsKey(sourceFileMD5)) {
            Object obj = map.get(sourceFileMD5);
            Intrinsics.checkNotNull(obj);
            return (ArrayList) obj;
        }
        String filesStr = LIZIZ().optString(sourceFileMD5, "");
        Intrinsics.checkNotNullExpressionValue(filesStr, "filesStr");
        ArrayList arrayListLIZJ = LIZJ(filesStr);
        if (arrayListLIZJ != null) {
            map.put(sourceFileMD5, arrayListLIZJ);
        }
        return arrayListLIZJ;
    }

    public static ArrayList LIZJ(String str) {
        if (str.length() == 0) {
            return null;
        }
        String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).toArray(new String[0]);
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str2 : strArr) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZLLL);
            sb.append(str2);
            arrayList.add(StringBuilderCache.release(sb));
        }
        return arrayList;
    }

    public static void LIZLLL(String str, ArrayList arrayList) {
        String string;
        JSONObject jSONObjectLIZIZ = LIZIZ();
        if (arrayList != null && !arrayList.isEmpty()) {
            if (arrayList.size() > 0) {
                Object obj = arrayList.get(0);
                Intrinsics.checkNotNullExpressionValue(obj, "list[0]");
                StringBuilder sb = new StringBuilder(StringsKt__StringsKt.substringAfter$default((String) obj, LIZLLL, (String) null, 2, (Object) null));
                int size = arrayList.size();
                for (int i = 1; i < size; i++) {
                    Object obj2 = arrayList.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj2, "list[i]");
                    String strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default((String) obj2, LIZLLL, (String) null, 2, (Object) null);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(strSubstringAfter$default);
                }
                string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            } else {
                string = "";
            }
            jSONObjectLIZIZ.put(str, string);
        } else {
            jSONObjectLIZIZ.remove(str);
        }
        LIZIZ.putString("soft_links", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ));
    }
}
