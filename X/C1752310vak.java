package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752310vak {
    public static final HashMap<String, C1752320val> LIZ = new HashMap<>();

    public static void LIZJ(String str) {
        C1752320val c1752320val;
        if (str != null) {
            HashMap<String, C1752320val> map = LIZ;
            if (map.containsKey(str) && (c1752320val = map.get(str)) != null) {
                c1752320val.LIZJ = SystemClock.elapsedRealtime();
            }
        }
    }

    public static void LIZLLL(String str) {
        C1752320val c1752320val;
        if (str != null) {
            HashMap<String, C1752320val> map = LIZ;
            if (map.containsKey(str) && (c1752320val = map.get(str)) != null) {
                c1752320val.LIZIZ = SystemClock.elapsedRealtime();
            }
        }
    }

    public static void LJ(String str) {
        if (str != null) {
            HashMap<String, C1752320val> map = LIZ;
            if (map.containsKey(str)) {
                C1752320val c1752320val = map.get(str);
                if (c1752320val != null) {
                    c1752320val.LIZ = 0L;
                    c1752320val.LIZIZ = 0L;
                    c1752320val.LIZJ = 0L;
                    c1752320val.LIZLLL = 0L;
                    c1752320val.LJ = 0L;
                    c1752320val.LJFF = null;
                    c1752320val.LJI = null;
                    c1752320val.LJII = false;
                    c1752320val.LIZ = SystemClock.elapsedRealtime();
                    return;
                }
                return;
            }
            C1752320val c1752320val2 = new C1752320val();
            c1752320val2.LIZ = SystemClock.elapsedRealtime();
            map.put(str, c1752320val2);
        }
    }

    public static void LIZ(String str, boolean z) {
        C1752320val c1752320val;
        if (str != null) {
            HashMap<String, C1752320val> map = LIZ;
            if (map.containsKey(str) && (c1752320val = map.get(str)) != null) {
                c1752320val.LJII = z;
            }
        }
    }

    public static void LIZIZ(String str, C558620Lon c558620Lon) {
        C1752320val c1752320val;
        if (str != null) {
            HashMap<String, C1752320val> map = LIZ;
            if (map.containsKey(str) && (c1752320val = map.get(str)) != null) {
                c1752320val.LJI = c558620Lon;
            }
        }
    }

    public static void LJFF(String str, String fileType, boolean z) throws JSONException {
        C1752320val c1752320val;
        Object obj;
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        if (str != null) {
            HashMap<String, C1752320val> map = LIZ;
            if (map.containsKey(str) && (c1752320val = map.get(str)) != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", fileType);
                jSONObject.put("is_success", z ? 1 : 0);
                jSONObject.put("is_down", c1752320val.LJII ? 1 : 0);
                jSONObject.put("status_code", c1752320val.LJFF);
                C558620Lon c558620Lon = c1752320val.LJI;
                if (c558620Lon != null) {
                    jSONObject.put("error_stage", c558620Lon.LIZ);
                    jSONObject.put("error_code", c558620Lon.LIZIZ);
                    jSONObject.put("error_msg", c558620Lon.LIZJ);
                    jSONObject.put("error_source", c558620Lon.LIZLLL);
                }
                JSONObject jSONObject2 = new JSONObject();
                long j = c1752320val.LIZIZ;
                if (j != 0) {
                    long j2 = c1752320val.LIZJ;
                    if (j2 > j) {
                        jSONObject2.put("play_duration", j2 - j);
                    }
                }
                long j3 = c1752320val.LIZ;
                if (j3 != 0) {
                    long j4 = c1752320val.LIZJ;
                    if (j4 > j3) {
                        jSONObject2.put("render_duration", j4 - j3);
                    }
                }
                long j5 = c1752320val.LIZLLL;
                if (j5 != 0) {
                    long j6 = c1752320val.LJ;
                    if (j6 != 0 && j6 > j5) {
                        jSONObject2.put("prepare_duration", j6 - j5);
                    }
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("start_ts", c1752320val.LIZ);
                jSONObject3.put("play_ts", c1752320val.LIZIZ);
                jSONObject3.put("prepare_ts", c1752320val.LIZLLL);
                jSONObject3.put("prepare_end_ts", c1752320val.LJ);
                jSONObject3.put("render_start_ts", c1752320val.LIZJ);
                C558620Lon c558620Lon2 = c1752320val.LJI;
                if (c558620Lon2 != null) {
                    obj = c558620Lon2.LIZJ;
                } else {
                    obj = null;
                }
                jSONObject3.put("local_error_msg", obj);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("stackTrace", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                PlatformAbility.LIZIZ.getMobEvent().LIZIZ("im_media_render", jSONObject, jSONObject2, jSONObject4, 0, true);
                if (!z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("category=");
                    sb.append(jSONObject);
                    sb.append(" metric=");
                    sb.append(jSONObject2);
                    sb.append(" extraLog=");
                    sb.append(jSONObject4);
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                }
                map.remove(str);
            }
        }
    }
}
