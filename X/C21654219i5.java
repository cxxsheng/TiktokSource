package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.DBHelper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.19i5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21654219i5 {
    public static volatile int LIZLLL = 2;
    public static volatile int LJ = 12;
    public final Context LIZ;
    public final C21654319i6 LIZIZ = new C21654319i6(this);
    public final C21654619i9 LIZJ = new C21654619i9();

    public C21654219i5(Context context) {
        this.LIZ = context;
    }

    public final boolean LIZIZ(String str) {
        C21654319i6 c21654319i6 = this.LIZIZ;
        synchronized (c21654319i6) {
            if (!StringUtils.isEmpty(str) && ((HashMap) c21654319i6.LIZIZ).containsKey(str)) {
                C21654419i7 c21654419i7 = (C21654419i7) ((HashMap) c21654319i6.LIZIZ).get(str);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = jCurrentTimeMillis - c21654419i7.LJ;
                long[] jArr = c21654319i6.LIZ[c21654419i7.LIZ];
                if (j >= jArr[0]) {
                    c21654419i7.LIZIZ = 1;
                    c21654419i7.LJ = jCurrentTimeMillis;
                } else {
                    int i = c21654419i7.LIZIZ;
                    if (i < jArr[2]) {
                        c21654419i7.LIZIZ = i + 1;
                    } else {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public final void LIZLLL(JSONObject jSONObject) {
        int i;
        C21654619i9 c21654619i9 = this.LIZJ;
        if (c21654619i9 != null) {
            int iOptInt = jSONObject.optInt("backoff_ratio", 0);
            c21654619i9.LIZIZ = iOptInt;
            if (iOptInt < 0 || iOptInt > 10000) {
                c21654619i9.LIZIZ = 0;
            }
            if (c21654619i9.LIZIZ > 0) {
                i = 1;
            } else {
                i = c21654619i9.LIZ;
            }
            int iOptInt2 = jSONObject.optInt("max_request_frequency", i);
            c21654619i9.LIZJ = iOptInt2;
            if (iOptInt2 < 1 || iOptInt2 > c21654619i9.LIZ) {
                c21654619i9.LIZJ = i;
            }
            int i2 = c21654619i9.LIZIZ;
            if (i2 > 0) {
                if (c21654619i9.LIZLLL == 0) {
                    c21654619i9.LIZLLL = System.currentTimeMillis();
                    c21654619i9.LJ = 1;
                    return;
                }
                return;
            }
            if (i2 != 0) {
                return;
            }
            c21654619i9.LIZLLL = 0L;
            c21654619i9.LJ = 0;
        }
    }

    public final boolean LIZJ(String str, JSONObject jSONObject) {
        int length;
        float f;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("event");
        if (jSONArrayOptJSONArray != null) {
            length = jSONArrayOptJSONArray.length();
        } else {
            length = 0;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("event_v3");
        if (jSONArrayOptJSONArray2 != null) {
            length += jSONArrayOptJSONArray2.length();
        }
        C21654319i6 c21654319i6 = this.LIZIZ;
        if (length <= 0) {
            length = DBHelper.MAX_EVENT_PER_REQUEST;
        }
        synchronized (c21654319i6) {
            if (!StringUtils.isEmpty(str) && ((HashMap) c21654319i6.LIZIZ).containsKey(str)) {
                C21654419i7 c21654419i7 = (C21654419i7) ((HashMap) c21654319i6.LIZIZ).get(str);
                if (length >= DBHelper.MAX_EVENT_PER_REQUEST) {
                    f = 1.0f;
                } else {
                    f = length / DBHelper.MAX_EVENT_PER_REQUEST;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - c21654419i7.LJ >= c21654319i6.LIZ[c21654419i7.LIZ][0]) {
                    c21654419i7.LIZJ = f;
                    c21654419i7.LJ = jCurrentTimeMillis;
                } else {
                    float f2 = c21654419i7.LIZJ;
                    if (f2 >= r4[2]) {
                        return false;
                    }
                    c21654419i7.LIZJ = f2 + f;
                }
            }
            return true;
        }
    }

    public final void LIZ(int i, String[] strArr) {
        C21654319i6 c21654319i6 = this.LIZIZ;
        synchronized (c21654319i6) {
            String str = strArr[i];
            if (!StringUtils.isEmpty(str) && ((HashMap) c21654319i6.LIZIZ).containsKey(str)) {
                C21654419i7 c21654419i7 = (C21654419i7) ((HashMap) c21654319i6.LIZIZ).get(str);
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i2 = c21654419i7.LIZLLL;
                long j = i2;
                long[][] jArr = c21654319i6.LIZ;
                int i3 = c21654419i7.LIZ;
                if (j < jArr[i3][1] && jCurrentTimeMillis - c21654419i7.LJFF <= 1800000) {
                    c21654419i7.LIZLLL = i2 + 1;
                } else if (i3 > 0) {
                    c21654419i7.LIZ = i3 - 1;
                    c21654419i7.LIZIZ = 1;
                    c21654419i7.LIZJ = 1.0f;
                    c21654419i7.LIZLLL = 1;
                    c21654419i7.LJ = jCurrentTimeMillis;
                    c21654419i7.LJFF = jCurrentTimeMillis;
                    SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(c21654319i6.LIZJ.LIZ, C0I8S.LIZ, 0).edit();
                    for (String str2 : strArr) {
                        if (!StringUtils.isEmpty(str2) && !str2.equals(str) && ((HashMap) c21654319i6.LIZIZ).containsKey(str2)) {
                            C21654419i7 c21654419i72 = (C21654419i7) ((HashMap) c21654319i6.LIZIZ).get(str2);
                            c21654419i72.getClass();
                            c21654419i72.LIZ = c21654419i7.LIZ;
                            c21654419i72.LIZIZ = c21654419i7.LIZIZ;
                            c21654419i72.LIZJ = c21654419i7.LIZJ;
                            c21654419i72.LIZLLL = c21654419i7.LIZLLL;
                            c21654419i72.LJ = c21654419i7.LJ;
                            c21654419i72.LJFF = c21654419i7.LJFF;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str2);
                            sb.append("_downgrade_time");
                            editorEdit.putLong(StringBuilderCache.release(sb), jCurrentTimeMillis);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str2);
                            sb2.append("_downgrade_index");
                            editorEdit.putInt(StringBuilderCache.release(sb2), c21654419i72.LIZ);
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str);
                    sb3.append("_downgrade_time");
                    editorEdit.putLong(StringBuilderCache.release(sb3), jCurrentTimeMillis);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str);
                    sb4.append("_downgrade_index");
                    editorEdit.putInt(StringBuilderCache.release(sb4), c21654419i7.LIZ);
                    editorEdit.commit();
                }
            }
        }
    }
}
