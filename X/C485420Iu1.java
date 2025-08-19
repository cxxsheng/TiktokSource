package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.settings.data.MiniGameSettings;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Iu1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C485420Iu1 {
    public static JSONObject LIZ;

    public static JSONObject LJIIIIZZ() {
        JSONObject jSONObject = LIZ;
        if (jSONObject != null) {
            return jSONObject;
        }
        return MiniGameSettings.INSTANCE.mo1068getSettings();
    }

    public static JSONArray LIZJ(Enum... enumArr) {
        JSONObject jSONObjectLJ = LJ(enumArr);
        if (jSONObjectLJ != null && enumArr.length > 0) {
            return jSONObjectLJ.optJSONArray(enumArr[enumArr.length - 1].toString());
        }
        return new JSONArray();
    }

    public static JSONObject LJ(Enum... enumArr) {
        if (enumArr.length <= 1) {
            return MiniGameSettings.INSTANCE.mo1068getSettings();
        }
        JSONObject settings = MiniGameSettings.INSTANCE.getSettings(enumArr[0].toString());
        for (int i = 1; i < enumArr.length - 1; i++) {
            if (settings == null) {
                return null;
            }
            settings = settings.optJSONObject(enumArr[i].toString());
        }
        return settings;
    }

    public static List LJFF(Enum... enumArr) {
        int length;
        JSONObject jSONObjectLJ = LJ(enumArr);
        if (jSONObjectLJ != null && enumArr.length > 0) {
            JSONArray jSONArrayOptJSONArray = jSONObjectLJ.optJSONArray(enumArr[enumArr.length - 1].toString());
            if (jSONArrayOptJSONArray == null) {
                length = 0;
            } else {
                length = jSONArrayOptJSONArray.length();
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static Set LJII(Enum... enumArr) {
        int length;
        JSONObject jSONObjectLJ = LJ(enumArr);
        if (jSONObjectLJ != null && enumArr.length > 0) {
            JSONArray jSONArrayOptJSONArray = jSONObjectLJ.optJSONArray(enumArr[enumArr.length - 1].toString());
            if (jSONArrayOptJSONArray == null) {
                length = 0;
            } else {
                length = jSONArrayOptJSONArray.length();
            }
            HashSet hashSet = new HashSet();
            for (int i = 0; i < length; i++) {
                hashSet.add(jSONArrayOptJSONArray.optString(i));
            }
            return hashSet;
        }
        return new HashSet();
    }

    public static JSONObject LIZLLL(Enum... enumArr) {
        if (enumArr.length > 0) {
            JSONObject jSONObjectLJ = LJ(enumArr);
            if (jSONObjectLJ == null) {
                return new JSONObject();
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectLJ.optJSONObject(enumArr[enumArr.length - 1].toString());
            if (jSONObjectOptJSONObject != null) {
                return jSONObjectOptJSONObject;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getJSONObject is null, last enum = ");
            sb.append(enumArr[enumArr.length - 1].toString());
            BdpLogger.e("GameSettingsDAO", StringBuilderCache.release(sb));
            return jSONObjectOptJSONObject;
        }
        return MiniGameSettings.INSTANCE.mo1068getSettings();
    }

    public static boolean LIZ(boolean z, Enum... enumArr) {
        JSONObject jSONObjectLJ = LJ(enumArr);
        if (jSONObjectLJ != null && enumArr.length > 0) {
            return jSONObjectLJ.optBoolean(enumArr[enumArr.length - 1].toString(), z);
        }
        return z;
    }

    public static int LIZIZ(int i, Enum... enumArr) {
        JSONObject jSONObjectLJ = LJ(enumArr);
        if (jSONObjectLJ != null && enumArr.length > 0) {
            return jSONObjectLJ.optInt(enumArr[enumArr.length - 1].toString(), i);
        }
        return i;
    }

    public static long LJI(long j, Enum... enumArr) {
        JSONObject jSONObjectLJ = LJ(enumArr);
        if (jSONObjectLJ != null && enumArr.length > 0) {
            return jSONObjectLJ.optLong(enumArr[enumArr.length - 1].toString(), j);
        }
        return j;
    }

    public static String LJIIIZ(String str, Enum... enumArr) {
        JSONObject jSONObjectLJ = LJ(enumArr);
        if (jSONObjectLJ != null && enumArr.length > 0) {
            return jSONObjectLJ.optString(enumArr[enumArr.length - 1].toString(), str);
        }
        return str;
    }
}
