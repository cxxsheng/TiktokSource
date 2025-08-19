package X;

import android.text.TextUtils;
import android.util.Pair;
import java.util.HashMap;

/* renamed from: X.01sR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C512801sR {
    public static Pair<String, HashMap<String, Boolean>> LIZ;

    public static void LIZIZ(String str, String str2) {
        Pair<String, HashMap<String, Boolean>> pair;
        Object obj;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (pair = LIZ) != null && !TextUtils.isEmpty((CharSequence) pair.first) && TextUtils.equals(str, (CharSequence) LIZ.first) && (obj = LIZ.second) != null && ((HashMap) obj).containsKey(str2)) {
            ((HashMap) LIZ.second).put(str2, Boolean.FALSE);
        }
    }

    public static boolean LIZ(String str, String str2) {
        Pair<String, HashMap<String, Boolean>> pair;
        Object obj;
        Boolean bool;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (pair = LIZ) != null && !TextUtils.isEmpty((CharSequence) pair.first) && TextUtils.equals(str, (CharSequence) LIZ.first) && (obj = LIZ.second) != null && ((HashMap) obj).containsKey(str2) && (bool = (Boolean) ((HashMap) LIZ.second).get(str2)) != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }
}
