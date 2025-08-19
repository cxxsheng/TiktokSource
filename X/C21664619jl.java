package X;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.applog.isolate.DataIsolateKey;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19jl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21664619jl extends AbstractC21665319js {
    public static final SimpleDateFormat V0;
    public long A;
    public JSONArray B;
    public long C;
    public C21665919jy D;
    public JSONArray E;
    public C21666519k4 F;
    public JSONArray G;
    public JSONObject H;
    public int H0;
    public JSONArray I;

    /* renamed from: J, reason: collision with root package name */
    public long f4539J;
    public JSONArray K;
    public String L;
    public int L0;
    public String M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public int f4540O;
    public String P;
    public int P0;
    public C21670419kh Q;
    public String R;
    public String S;
    public String T;
    public String U;
    public JSONObject V;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public int f4541X;

    /* renamed from: Y, reason: collision with root package name */
    public int f4542Y;
    public int Z;
    public byte[] x;
    public int y;
    public JSONArray z;

    @Override // X.AbstractC21665319js
    public final String LJIIJJI() {
        return "";
    }

    @Override // X.AbstractC21665319js
    public final String LJIILL() {
        return "pack";
    }

    @Override // X.AbstractC21665319js
    public final String LJIIIZ() {
        return String.valueOf(this.a);
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC+8"));
        V0 = simpleDateFormat;
    }

    public final void LJJIJIL() {
        C21664919jo c21664919joLIZ = C21663019jV.LIZ(this.f4545m);
        if (c21664919joLIZ == null) {
            return;
        }
        int i = this.W;
        if (i > 0) {
            c21664919joLIZ.LJJJJL.LJ(StatsCountKeys.CLEAN_UP_LAUNCH_COUNT, i);
        }
        int i2 = this.f4541X;
        if (i2 > 0) {
            c21664919joLIZ.LJJJJL.LJ(StatsCountKeys.CLEAN_UP_TERMINATE_COUNT, i2);
        }
        int i3 = this.f4542Y + this.Z + this.H0;
        if (i3 > 0) {
            c21664919joLIZ.LJJJJL.LJ(StatsCountKeys.CLEAN_UP_EVENT_COUNT, i3);
        }
    }

    public final byte[] LJJIL() {
        try {
            return LJJIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJIL()));
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.b.app1.sto.Pack", "toBytes", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            C21664919jo c21664919joLIZ = C21663019jV.LIZ(this.f4545m);
            if (c21664919joLIZ != null) {
                c21664919joLIZ.LJJJJL.LJ(StatsCountKeys.MEM_ERROR_COUNT, 1);
            }
            LJJIJIL();
            return null;
        }
    }

    @Override // X.AbstractC21665319js
    public final List<String> LJII() {
        return Arrays.asList("_id", "integer primary key autoincrement", "local_time_ms", "integer", "_data", "blob", "session_id", "varchar", "_fail", "integer", "event_count", "varchar", "key", "varchar", "iv", "varchar", "data_json", "text", "_app_id", "varchar", "encode_type", "integer", "encode_headers", "varchar", "priority", "integer", "forward", "integer", "e_ids", "varchar", "isolate_key", "varchar", "isolate_key_value", "varchar", "_launch_count", "integer", "_terminate_count", "integer", "_event_v1_count", "integer", "_event_v3_count", "integer", "_event_misc_count", "integer", "_impression_count", "integer", "sentry_stained_ids", "varchar");
    }

    public final C21664619jl LJJIIZ() {
        C21664619jl c21664619jl = new C21664619jl();
        c21664619jl.LJJIJL(this.f4545m, this.H, null, null, null, new JSONArray[]{new JSONArray(), null, null}, new long[]{this.A, this.C, this.f4539J}, null, this.Q, this.P0);
        c21664619jl.d = this.d;
        c21664619jl.T = this.T;
        c21664619jl.U = this.U;
        return c21664619jl;
    }

    public final Set<Long> LJJIIZI() {
        String str = this.R;
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            try {
                int iIndexOf = str.indexOf(Constants.COLON_SEPARATOR);
                if (iIndexOf < 0) {
                    hashSet.add(Long.valueOf(Long.parseLong(str)));
                    return hashSet;
                }
                long j = Long.parseLong(str.substring(0, iIndexOf));
                hashSet.add(Long.valueOf(j));
                for (String str2 : str.substring(iIndexOf + 1).split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    j += Long.parseLong(str2);
                    hashSet.add(Long.valueOf(j));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.sto.Pack", "parseIdsFromSetString", "java/lang/Throwable", ProfileManager.VERSION);
                LJIILIIL().LIZ("Cannot parse set ids:{}!", str, th);
            }
        }
        return hashSet;
    }

    public final List<C20468714wM> LJJIJIIJIL() {
        String str = this.S;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    arrayList.add(new C20468714wM(jSONObjectOptJSONObject.optString("priority_name"), jSONObjectOptJSONObject.optInt("group_id", -1), jSONObjectOptJSONObject.optString("event_name"), jSONObjectOptJSONObject.optString("monitor_id"), jSONObjectOptJSONObject.optLong("local_time_ms"), StageEventType.parse(jSONObjectOptJSONObject.optString("type"))));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.sto.Pack", "parseStageEventListFromString", "java/lang/Throwable", ProfileManager.VERSION);
                LJIILIIL().LIZ("Cannot parse stage events:{}!", str, th);
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC21665319js
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pack:{id=");
        sb.append(this.a);
        sb.append(", ts=");
        sb.append(this.b);
        sb.append(", sid:");
        sb.append(this.d);
        sb.append(", e3_cnt:");
        sb.append(this.Z);
        sb.append(", e1_cnt:");
        sb.append(this.f4542Y);
        sb.append(", l_cnt:");
        sb.append(this.W);
        sb.append(", t_cnt:");
        sb.append(this.f4541X);
        sb.append(", ipr_cnt:");
        sb.append(this.L0);
        sb.append(", isolate:");
        sb.append(this.T);
        sb.append("->");
        sb.append(this.U);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC21665319js
    public final JSONObject LJJII() throws JSONException {
        int i;
        int i2;
        int length;
        int length2;
        int length3;
        int length4;
        int i3;
        C21663419jZ c21663419jZ;
        C21663419jZ c21663419jZ2;
        int i4;
        C21667219kB c21667219kB;
        C21667219kB c21667219kB2;
        JSONObject jSONObjectLIZLLL;
        int length5;
        int i5;
        Object obj;
        JSONObject jSONObject = this.V;
        if (jSONObject != null) {
            this.L = jSONObject.optString("key");
            this.M = this.V.optString("iv");
            return this.V;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        C21664919jo c21664919joLIZ = C21663019jV.LIZ(this.f4545m);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("magic_tag", "ss_app_log");
        jSONObject2.put("header", this.H);
        if (c21664919joLIZ != null && (obj = c21664919joLIZ.LJ.LIZ) != null) {
            jSONObject2.put("time_sync", obj);
        }
        jSONObject2.put("_gen_time", System.currentTimeMillis());
        C21665919jy c21665919jy = this.D;
        if (c21665919jy != null) {
            i = 1;
        } else {
            i = 0;
        }
        this.W = i;
        if (c21665919jy != null) {
            long j = c21665919jy.q;
            if (j > 0) {
                hashSet.add(Long.valueOf(j));
            }
            C21665919jy c21665919jy2 = this.D;
            if (c21665919jy2.s > 0) {
                arrayList.add(new C20468714wM(this.D.b, StageEventType.LAUNCH, "launch", String.valueOf(c21665919jy2.r)));
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(this.D.LJIL());
            jSONObject2.put("launch", jSONArray);
        }
        C21666519k4 c21666519k4 = this.F;
        if (c21666519k4 != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        this.f4541X = i2;
        String string = "";
        if (c21666519k4 != null) {
            long j2 = c21666519k4.q;
            if (j2 > 0) {
                hashSet.add(Long.valueOf(j2));
            }
            C21666519k4 c21666519k42 = this.F;
            if (c21666519k42.s > 0) {
                arrayList.add(new C20468714wM(this.F.b, StageEventType.TERMINATE, "terminate", String.valueOf(c21666519k42.r)));
            }
            JSONObject jSONObjectLJIL = this.F.LJIL();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("terminate", jSONObjectLJIL);
            this.N = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
            JSONArray jSONArray2 = this.E;
            if (jSONArray2 != null) {
                length5 = jSONArray2.length();
            } else {
                length5 = 0;
            }
            JSONArray jSONArray3 = new JSONArray();
            for (int i6 = 0; i6 < length5; i6++) {
                JSONArray jSONArray4 = new JSONArray();
                JSONObject jSONObject4 = new JSONObject(new JSONObject(this.E.optString(i6)).optString("params"));
                jSONArray4.put(0, jSONObject4.optString("page_key", ""));
                jSONArray4.put(1, (jSONObject4.optInt("duration", 0) + 999) / 1000);
                jSONArray3.put(jSONArray4);
            }
            if (length5 > 0) {
                jSONObjectLJIL.put("activites", jSONArray3);
            }
            if (c21664919joLIZ != null && (i5 = c21664919joLIZ.LJII) > 0) {
                jSONObjectLJIL.put("launch_from", i5);
                c21664919joLIZ.LJII = 0;
            }
            JSONArray jSONArray5 = new JSONArray();
            jSONArray5.put(jSONObjectLJIL);
            jSONObject2.put("terminate", jSONArray5);
        }
        JSONArray jSONArray6 = this.G;
        if (jSONArray6 != null && jSONArray6.length() > 0) {
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("terminate");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            for (int i7 = 0; i7 < this.G.length(); i7++) {
                jSONArrayOptJSONArray.put(this.G.get(i7));
            }
            this.f4541X += this.G.length();
            jSONObject2.put("terminate", jSONArrayOptJSONArray);
        }
        JSONArray jSONArray7 = this.z;
        if (jSONArray7 != null) {
            length = jSONArray7.length();
        } else {
            length = 0;
        }
        this.f4542Y = length;
        if (length > 0) {
            JSONArray jSONArray8 = new JSONArray();
            for (int i8 = 0; i8 < this.z.length(); i8++) {
                JSONObject jSONObject5 = JSONArrayProtectorUtils.getJSONObject(this.z, i8);
                long jOptLong = jSONObject5.optLong("event_id", 0L);
                if (jOptLong > 0) {
                    hashSet.add(Long.valueOf(jOptLong));
                }
                if (jSONObject5.optInt("event_stained", 0) > 0) {
                    arrayList.add(new C20468714wM(jSONObject5.optLong("local_time_ms", 0L), StageEventType.V1_EVENT, jSONObject5.optString("tag", ""), String.valueOf(jSONObject5.optLong("monitor_id", 0L))));
                }
                jSONArray8.put(jSONObject5);
            }
            jSONObject2.put("event", jSONArray8);
        }
        JSONArray jSONArray9 = this.B;
        if (jSONArray9 != null) {
            length2 = jSONArray9.length();
        } else {
            length2 = 0;
        }
        this.Z = length2;
        if (length2 > 0) {
            JSONArray jSONArray10 = new JSONArray();
            for (int i9 = 0; i9 < this.B.length(); i9++) {
                JSONObject jSONObject6 = JSONArrayProtectorUtils.getJSONObject(this.B, i9);
                long jOptLong2 = jSONObject6.optLong("event_id", 0L);
                if (jOptLong2 > 0) {
                    hashSet.add(Long.valueOf(jOptLong2));
                }
                if (jSONObject6.optInt("event_stained", 0) > 0) {
                    arrayList.add(new C20468714wM(jSONObject6.optLong("local_time_ms", 0L), StageEventType.V3_EVENT, jSONObject6.optString("event", ""), String.valueOf(jSONObject6.optLong("monitor_id", 0L))));
                }
                jSONArray10.put(jSONObject6);
            }
            jSONObject2.put("event_v3", jSONArray10);
        }
        JSONArray jSONArray11 = this.I;
        if (jSONArray11 != null) {
            length3 = jSONArray11.length();
        } else {
            length3 = 0;
        }
        this.H0 = length3;
        if (length3 > 0) {
            JSONArray jSONArray12 = new JSONArray();
            for (int i10 = 0; i10 < this.I.length(); i10++) {
                JSONObject jSONObject7 = JSONArrayProtectorUtils.getJSONObject(this.I, i10);
                long jOptLong3 = jSONObject7.optLong("event_id", 0L);
                if (jOptLong3 > 0) {
                    hashSet.add(Long.valueOf(jOptLong3));
                }
                if (jSONObject7.optInt("event_stained", 0) > 0) {
                    arrayList.add(new C20468714wM(jSONObject7.optLong("local_time_ms", 0L), StageEventType.LOG_DATA, jSONObject7.optString("log_type", ""), String.valueOf(jSONObject7.optLong("monitor_id", 0L))));
                }
                jSONArray12.put(jSONObject7);
            }
            jSONObject2.put("log_data", jSONArray12);
        }
        JSONArray jSONArray13 = this.K;
        if (jSONArray13 != null) {
            length4 = jSONArray13.length();
        } else {
            length4 = 0;
        }
        this.L0 = length4;
        if (length4 > 0) {
            jSONObject2.put("item_impression", this.K);
        }
        if (!hashSet.isEmpty()) {
            Long[] lArr = (Long[]) hashSet.toArray(new Long[0]);
            Arrays.sort(lArr);
            StringBuilder sb = new StringBuilder();
            sb.append(lArr[0]);
            if (lArr.length > 1) {
                sb.append(Constants.COLON_SEPARATOR);
                for (int i11 = 1; i11 < lArr.length; i11++) {
                    sb.append(lArr[i11].longValue() - lArr[i11 - 1].longValue());
                    if (i11 != lArr.length - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
            }
            string = sb.toString();
        }
        this.R = string;
        JSONArray jSONArray14 = new JSONArray();
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C20468714wM c20468714wM = (C20468714wM) it.next();
                c20468714wM.getClass();
                JSONObject jSONObject8 = new JSONObject();
                try {
                    jSONObject8.put("event_name", c20468714wM.LIZ);
                    jSONObject8.put("monitor_id", c20468714wM.LIZIZ);
                    StageEventType stageEventType = c20468714wM.LIZLLL;
                    if (stageEventType != null) {
                        jSONObject8.put("type", stageEventType.name());
                    }
                    long j3 = c20468714wM.LIZJ;
                    if (j3 > 0) {
                        try {
                            jSONObject8.put("local_time_ms", j3);
                        } catch (Throwable th) {
                            th = th;
                            CatcherTrace.reportThrowable(th, "c.b.app1.mon.v3.StageEventBasic", "tj", "java/lang/Throwable", ProfileManager.VERSION);
                            jSONArray14.put(jSONObject8);
                        }
                    }
                    String str = c20468714wM.LJ;
                    if (str != null && !str.isEmpty()) {
                        jSONObject8.put("priority_name", c20468714wM.LJ);
                    }
                    int i12 = c20468714wM.LJFF;
                    if (i12 >= 0) {
                        jSONObject8.put("group_id", i12);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                jSONArray14.put(jSONObject8);
            }
        }
        this.S = jSONArray14.toString();
        if (c21664919joLIZ != null) {
            c21664919joLIZ.LJ.LIZIZ(jSONObject2, true);
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("request_from", this.P0);
            if (c21664919joLIZ.LLJILJILJ() > 0) {
                JSONObject jSONObject10 = new JSONObject();
                jSONObject10.put("capability", c21664919joLIZ.LLJILJILJ());
                C21661919jK c21661919jKLJZ = c21664919joLIZ.LJZ();
                if (c21661919jKLJZ != null && c21661919jKLJZ.LIZ != null) {
                    int iLLJILJILJ = c21664919joLIZ.LLJILJILJ();
                    C21654119i4 c21654119i4 = c21661919jKLJZ.LIZ;
                    if (iLLJILJILJ == c21654119i4.LIZIZ) {
                        jSONObject10.put("version", c21654119i4.LIZ);
                    }
                    jSONObject10.put("config_ids", c21661919jKLJZ.LIZ.LIZLLL);
                }
                jSONObject9.put("event_sampling", jSONObject10);
            }
            try {
                JSONObject jSONObject11 = c21664919joLIZ.LJJJZ;
                if (jSONObject11 != null) {
                    jSONObject9.put("expected_batch_interval", jSONObject11);
                }
                i3 = 0;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.app1.sto.Pack", "writePack", "java/lang/Throwable", ProfileManager.VERSION);
                i3 = 0;
                c21664919joLIZ.LJJLIL.LJIILLIIL(null, "build expected batch interval to pack failed", th3, new Object[0]);
            }
            try {
                if (c21664919joLIZ.LJIIJ == null) {
                    c21664919joLIZ.LJJLIL.LJIILIIL("call getLogback after init plz.", new Object[i3]);
                    jSONObjectLIZLLL = null;
                } else {
                    jSONObjectLIZLLL = c21664919joLIZ.LJIIJ.LIZLLL();
                }
                if (jSONObjectLIZLLL != null) {
                    jSONObject9.put("log_back", jSONObjectLIZLLL);
                }
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.b.app1.sto.Pack", "writePack", "java/lang/Throwable", ProfileManager.VERSION);
                c21664919joLIZ.LJJLIL.LJIILLIIL(null, "build logback to pack failed", th4, new Object[0]);
            }
            if (c21664919joLIZ.LJJIIJ) {
                JSONObject jSONObject12 = new JSONObject();
                jSONObject12.put("enable", 1);
                if (c21664919joLIZ.LJIIJ != null) {
                    c21667219kB = c21664919joLIZ.LJIIJ.LJIIJJI;
                } else {
                    c21667219kB = null;
                }
                if (c21667219kB != null) {
                    if (c21664919joLIZ.LJIIJ != null) {
                        c21667219kB2 = c21664919joLIZ.LJIIJ.LJIIJJI;
                    } else {
                        c21667219kB2 = null;
                    }
                    jSONObject12.put("version", c21667219kB2.LIZ);
                }
                jSONObject12.put("value", this.o);
                jSONObject9.put("applog_priority", jSONObject12);
            }
            if (c21664919joLIZ.LJJLIIIIJ) {
                try {
                    JSONObject jSONObject13 = new JSONObject();
                    jSONObject13.put("enable", 1);
                    if (c21664919joLIZ.LJIIJ != null) {
                        c21663419jZ = c21664919joLIZ.LJIIJ.LJIILJJIL;
                    } else {
                        c21663419jZ = null;
                    }
                    if (c21663419jZ != null) {
                        if (c21664919joLIZ.LJIIJ != null) {
                            c21663419jZ2 = c21664919joLIZ.LJIIJ.LJIILJJIL;
                        } else {
                            c21663419jZ2 = null;
                        }
                        jSONObject13.put("version", c21663419jZ2.LIZ);
                    }
                    jSONObject9.put("applog_forward", jSONObject13);
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.b.app1.sto.Pack", "writePack", "java/lang/Throwable", ProfileManager.VERSION);
                    c21664919joLIZ.LJJLIL.LJIILLIIL(null, "build forward to pack failed", th5, new Object[0]);
                }
            }
            C20469114wQ c20469114wQ = c21664919joLIZ.LJJJJL;
            if (c20469114wQ.LJIIIIZZ() && c20469114wQ.c.LJ()) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            if (c21664919joLIZ.LJJJJL.a.LJIILIIL) {
                i4 |= 2;
            }
            if (i4 > 0) {
                jSONObject9.put("sentry_stained", i4);
            }
            if (c21664919joLIZ.LLJILLL() != null) {
                c21664919joLIZ.LLJILLL().LIZIZ(jSONObject9);
            }
            jSONObject2.put("options", jSONObject9);
        }
        this.L = jSONObject2.optString("key");
        this.M = jSONObject2.optString("iv");
        LJIILIIL().LIZIZ(4, "pack -> ts:{}, launch:{}, terminate:{}, v1:{}, v3:{}, misc:{}, impression:{}", Long.valueOf(this.b), this.D, this.F, Integer.valueOf(this.f4542Y), Integer.valueOf(this.Z), Integer.valueOf(this.H0), Integer.valueOf(this.L0));
        return jSONObject2;
    }

    @Override // X.AbstractC21665319js
    public final void LJJI(JSONObject jSONObject) {
        LJIILIIL().LJII(4, this.f4546t, "write ipc not implemented", new Object[0]);
    }

    @Override // X.AbstractC21665319js
    public final AbstractC21665319js LJIJJ(JSONObject jSONObject) {
        LJIILIIL().LJII(4, this.f4546t, "read ipc not implemented", new Object[0]);
        return null;
    }

    @Override // X.AbstractC21665319js
    public final void LJIIZILJ(Cursor cursor) {
        this.a = cursor.getLong(0);
        this.b = cursor.getLong(1);
        this.x = cursor.getBlob(2);
        this.d = cursor.getString(3);
        this.y = cursor.getInt(4);
        cursor.getString(5);
        this.L = cursor.getString(6);
        this.M = cursor.getString(7);
        this.N = cursor.getString(8);
        this.f4545m = cursor.getString(9);
        this.f4540O = cursor.getInt(10);
        this.P = cursor.getString(11);
        this.o = cursor.getInt(12);
        this.p = cursor.getInt(13);
        this.R = cursor.getString(14);
        this.T = cursor.getString(15);
        this.U = cursor.getString(16);
        this.W = cursor.getInt(17);
        this.f4541X = cursor.getInt(18);
        this.f4542Y = cursor.getInt(19);
        this.Z = cursor.getInt(20);
        this.H0 = cursor.getInt(21);
        this.L0 = cursor.getInt(22);
        this.S = cursor.getString(23);
        this.H = null;
        this.D = null;
        this.F = null;
        this.E = null;
        this.z = null;
        this.B = null;
        this.I = null;
        this.K = null;
    }

    @Override // X.AbstractC21665319js
    public final void LJJ(ContentValues contentValues) {
        try {
            contentValues.put("local_time_ms", Long.valueOf(this.b));
            contentValues.put("_data", LJJIL());
            contentValues.put("session_id", this.d);
            contentValues.put("key", this.L);
            contentValues.put("iv", this.M);
            contentValues.put("encode_type", Integer.valueOf(this.f4540O));
            contentValues.put("encode_headers", this.P);
            contentValues.put("data_json", this.N);
            contentValues.put("_app_id", this.f4545m);
            contentValues.put("priority", Integer.valueOf(this.o));
            contentValues.put("forward", Integer.valueOf(this.p));
            contentValues.put("e_ids", this.R);
            contentValues.put("isolate_key", this.T);
            contentValues.put("isolate_key_value", this.U);
            contentValues.put("_launch_count", Integer.valueOf(this.W));
            contentValues.put("_terminate_count", Integer.valueOf(this.f4541X));
            contentValues.put("_event_v1_count", Integer.valueOf(this.f4542Y));
            contentValues.put("_event_v3_count", Integer.valueOf(this.Z));
            contentValues.put("_event_misc_count", Integer.valueOf(this.H0));
            contentValues.put("_impression_count", Integer.valueOf(this.L0));
            contentValues.put("sentry_stained_ids", this.S);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.sto.Pack", "writeDb", "java/lang/Throwable", ProfileManager.VERSION);
            LJIILIIL().LJI(5, "write pack to db failed", th, new Object[0]);
        }
    }

    public final byte[] LJJIZ(String str) {
        C21664919jo c21664919joLIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        this.x = null;
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str) && C21663019jV.LIZJ(this.f4545m) && (c21664919joLIZ = C21663019jV.LIZ(this.f4545m)) != null) {
            try {
                byte[] bytes = str.getBytes("UTF-8");
                this.x = bytes;
                if (bytes != null && bytes.length > 0) {
                    if (c21664919joLIZ.LJJJJZ != null) {
                        try {
                            C21660019j1 c21660019j1LIZ = c21664919joLIZ.LJJJJZ.LIZ(this.x);
                            this.x = c21660019j1LIZ.LIZ;
                            this.f4540O = c21660019j1LIZ.LIZIZ;
                            map.putAll(c21660019j1LIZ.LIZJ);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.app1.sto.Pack", "toBytes", "java/lang/Throwable", ProfileManager.VERSION);
                            LJIILIIL().LJIIIIZZ(4, this.f4546t, "log compress toBytes failed", th, new Object[0]);
                            c21664919joLIZ.LJJJJL.LJ(StatsCountKeys.COMPRESS_ERROR_COUNT, 1);
                        }
                    }
                    if (c21664919joLIZ.LJIJJ) {
                        this.x = c21664919joLIZ.LJ.LIZJ.LIZJ(this.x);
                        map.remove("Content-Encoding");
                        map.put("Content-Type", "application/octet-stream;tt-data=a");
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.app1.sto.Pack", "toBytes", "java/lang/Throwable", ProfileManager.VERSION);
                LJIILIIL().LJIIIIZZ(4, this.f4546t, "toBytes failed", th2, new Object[0]);
                c21664919joLIZ.LJJJJL.LJ(StatsCountKeys.PACK_ERROR_COUNT, 1);
            }
        }
        if (!map.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.app1.uti.Utils", "map2JsonString", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        this.P = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        return this.x;
    }

    public final C21664619jl LJJIIJ(DataIsolateKey dataIsolateKey, String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        C21664619jl c21664619jl = new C21664619jl();
        String str2 = this.f4545m;
        JSONObject jSONObject = this.H;
        JSONArray jSONArray4 = null;
        if (C0WNT.LIZ(this.E)) {
            jSONArray = null;
        } else {
            jSONArray = new JSONArray();
        }
        JSONArray[] jSONArrayArr = new JSONArray[3];
        if (C0WNT.LIZ(this.z)) {
            jSONArray2 = null;
        } else {
            jSONArray2 = new JSONArray();
        }
        jSONArrayArr[0] = jSONArray2;
        if (C0WNT.LIZ(this.B)) {
            jSONArray3 = null;
        } else {
            jSONArray3 = new JSONArray();
        }
        jSONArrayArr[1] = jSONArray3;
        if (!C0WNT.LIZ(this.I)) {
            jSONArray4 = new JSONArray();
        }
        jSONArrayArr[2] = jSONArray4;
        c21664619jl.LJJIJL(str2, jSONObject, null, null, jSONArray, jSONArrayArr, new long[]{this.A, this.C, this.f4539J}, this.K, this.Q, this.P0);
        c21664619jl.d = this.d;
        c21664619jl.T = dataIsolateKey.getKey();
        c21664619jl.U = str;
        return c21664619jl;
    }

    public final void LJJIJL(String str, JSONObject jSONObject, C21665919jy c21665919jy, C21666519k4 c21666519k4, JSONArray jSONArray, JSONArray[] jSONArrayArr, long[] jArr, JSONArray jSONArray2, C21670419kh c21670419kh, int i) {
        int i2;
        int length;
        int length2;
        int length3;
        LJIJJLI(0L);
        this.H = jSONObject;
        this.D = c21665919jy;
        this.F = c21666519k4;
        this.E = jSONArray;
        int length4 = 0;
        JSONArray jSONArray3 = jSONArrayArr[0];
        this.z = jSONArray3;
        this.A = jArr[0];
        int i3 = 1;
        this.B = jSONArrayArr[1];
        this.C = jArr[1];
        this.I = jSONArrayArr[2];
        this.f4539J = jArr[2];
        this.K = jSONArray2;
        this.Q = c21670419kh;
        if (c21670419kh != null) {
            this.o = c21670419kh.LIZ;
        } else {
            this.o = -1;
        }
        this.P0 = i;
        this.f4545m = str;
        this.N = null;
        this.f4540O = 0;
        this.P = null;
        this.L = null;
        this.M = null;
        this.R = null;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.y = 0;
        this.x = null;
        if (c21665919jy != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        this.W = i2;
        if (c21666519k4 == null) {
            i3 = 0;
        }
        this.f4541X = i3;
        if (jSONArray3 != null) {
            length = jSONArray3.length();
        } else {
            length = 0;
        }
        this.f4542Y = length;
        JSONArray jSONArray4 = this.B;
        if (jSONArray4 != null) {
            length2 = jSONArray4.length();
        } else {
            length2 = 0;
        }
        this.Z = length2;
        JSONArray jSONArray5 = this.I;
        if (jSONArray5 != null) {
            length3 = jSONArray5.length();
        } else {
            length3 = 0;
        }
        this.H0 = length3;
        JSONArray jSONArray6 = this.K;
        if (jSONArray6 != null) {
            length4 = jSONArray6.length();
        }
        this.L0 = length4;
    }
}
