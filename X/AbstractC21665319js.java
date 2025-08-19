package X;

import android.content.ContentValues;
import android.database.Cursor;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19js, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21665319js implements Cloneable {
    public static final SimpleDateFormat v = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    public static final C21668019kJ w = new C0H2N<HashMap<String, AbstractC21665319js>>() { // from class: X.19kJ
        @Override // X.C0H2N
        public final HashMap<String, AbstractC21665319js> LIZ(Object[] objArr) {
            HashMap<String, AbstractC21665319js> map = new HashMap<>();
            map.put("page", new C21666419k3());
            map.put("launch", new C21665919jy());
            map.put("terminate", new C21666519k4());
            map.put("pack", new C21664619jl());
            AbstractC21665319js[] abstractC21665319jsArrLJFF = AbstractC21665319js.LJFF();
            int i = 0;
            do {
                AbstractC21665319js abstractC21665319js = abstractC21665319jsArrLJFF[i];
                map.put(abstractC21665319js.LJIILL(), abstractC21665319js);
                i++;
            } while (i < 3);
            return map;
        }
    };
    public long a;
    public long b;
    public long c;
    public String d;
    public long e;
    public long f;
    public String g;
    public String h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public String f4545m;
    public String n;
    public int o = -1;
    public int p;
    public long q;
    public long r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final List<String> f4546t;
    public C21674819lP u;

    public String LJIIIIZZ() {
        return null;
    }

    public abstract String LJIIJJI();

    public abstract String LJIILL();

    public abstract JSONObject LJJII();

    public AbstractC21665319js() {
        LJIJJLI(0L);
        long jLIZ = C20468414wJ.LIZ();
        this.q = jLIZ;
        this.r = jLIZ;
        this.f4546t = Collections.singletonList(LJIILL());
    }

    public String LJIIIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sid:");
        sb.append(this.d);
        return StringBuilderCache.release(sb);
    }

    public final InterfaceC21668419kN LJIILIIL() {
        InterfaceC21668419kN interfaceC21668419kN = (InterfaceC21668419kN) ((ConcurrentHashMap) AbstractC21675019lR.LIZJ).get(this.f4545m);
        if (interfaceC21668419kN != null) {
            return interfaceC21668419kN;
        }
        return C21668519kO.LJIJJ();
    }

    public static AbstractC21665319js[] LJFF() {
        return new AbstractC21665319js[]{new C21665819jx(), new C21665519ju(null, null, null), new C21666119k0(null, "", new JSONObject())};
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final AbstractC21665319js clone() {
        try {
            AbstractC21665319js abstractC21665319js = (AbstractC21665319js) super.clone();
            abstractC21665319js.getClass();
            long jLIZ = C20468414wJ.LIZ();
            abstractC21665319js.q = jLIZ;
            abstractC21665319js.r = jLIZ;
            return abstractC21665319js;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.sto.BaseData", "clo1", "java/lang/Throwable", ProfileManager.VERSION);
            LJIILIIL().LJIIIIZZ(4, this.f4546t, "Clone data failed", th, new Object[0]);
            return null;
        }
    }

    public final String LIZIZ() {
        List<String> listLJII = LJII();
        if (listLJII != null) {
            StringBuilder sb = new StringBuilder(128);
            sb.append("create table if not exists ");
            sb.append(LJIILL());
            sb.append("(");
            for (int i = 0; i < listLJII.size(); i += 2) {
                sb.append(listLJII.get(i));
                sb.append(" ");
                sb.append(listLJII.get(i + 1));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.delete(sb.length() - 1, sb.length());
            sb.append(")");
            return sb.toString();
        }
        return null;
    }

    public List<String> LJII() {
        return Arrays.asList("_id", "integer primary key autoincrement", "local_time_ms", "integer", "tea_event_index", "integer", "nt", "integer", "user_id", "integer", "uid", "integer", "session_id", "varchar", "user_unique_id", "varchar", "ab_sdk_version", "varchar", "user_type", "integer", "user_is_login", "integer", "user_is_auth", "integer", "_app_id", "varchar", "priority", "integer", "forward", "integer", "_local_event_id", "varchar", "monitor_id", "integer", "event_stained", "integer");
    }

    public final JSONObject LJIL() {
        JSONObject jSONObject = new JSONObject();
        try {
            this.n = v.format(new Date(this.b));
            jSONObject = LJJII();
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.sto.BaseData", "toPackJson", "java/lang/Throwable", ProfileManager.VERSION);
            C21664919jo c21664919joLIZ = C21663019jV.LIZ(this.f4545m);
            if (c21664919joLIZ != null) {
                c21664919joLIZ.LJJJJL.LJ(StatsCountKeys.PACK_ERROR_COUNT, 1);
                if (th instanceof JSONException) {
                    c21664919joLIZ.LJJJJL.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
                }
                C20469114wQ c20469114wQ = c21664919joLIZ.LJJJJL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LJIILL());
                sb.append(" to pack json failed");
                c20469114wQ.LJIIJJI(StringBuilderCache.release(sb), th, true);
            }
            LJIILIIL().LJIIIIZZ(4, this.f4546t, "toPackJson failed", th, new Object[0]);
            return jSONObject;
        }
    }

    public String toString() {
        String strLJIILL = LJIILL();
        if (!getClass().getSimpleName().equalsIgnoreCase(strLJIILL)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJIILL);
            sb.append(", ");
            sb.append(getClass().getSimpleName());
            strLJIILL = StringBuilderCache.release(sb);
        }
        String strSubstring = this.d;
        String str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        if (strSubstring != null) {
            int iIndexOf = strSubstring.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            if (iIndexOf >= 0) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            str = strSubstring;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("{");
        sb2.append(strLJIILL);
        sb2.append(", ");
        sb2.append(LJIIIZ());
        sb2.append(", ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(this.b);
        sb2.append(", id=");
        sb2.append(this.q);
        sb2.append("}");
        return StringBuilderCache.release(sb2);
    }

    public final void LJIJJLI(long j) {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        this.b = j;
    }

    public void LJJI(JSONObject jSONObject) throws JSONException {
        jSONObject.put("local_time_ms", this.b);
        jSONObject.put("_app_id", this.f4545m);
        jSONObject.put("priority", this.o);
        jSONObject.put("forward", this.p);
        jSONObject.put("_local_event_id", this.q);
        jSONObject.put("monitor_id", this.r);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(org.json.JSONObject r7) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r0 = r6.f4545m
            X.19jo r0 = X.C21663019jV.LIZ(r0)
            if (r0 == 0) goto L55
            boolean r0 = r0.LJJ
            if (r0 == 0) goto L55
            r5 = 1
        Ld:
            r3 = 0
            if (r5 != 0) goto L17
            long r1 = r6.e
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L20
        L17:
            java.lang.String r2 = "user_id"
            long r0 = r6.e
            r7.put(r2, r0)
            if (r5 != 0) goto L26
        L20:
            long r1 = r6.f
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L2f
        L26:
            java.lang.String r2 = "uid"
            long r0 = r6.f
            r7.put(r2, r0)
            if (r5 != 0) goto L33
        L2f:
            int r0 = r6.j
            if (r0 <= 0) goto L3c
        L33:
            java.lang.String r1 = "user_type"
            int r0 = r6.j
            r7.put(r1, r0)
            if (r5 != 0) goto L40
        L3c:
            int r0 = r6.k
            if (r0 <= 0) goto L49
        L40:
            java.lang.String r1 = "user_is_login"
            int r0 = r6.k
            r7.put(r1, r0)
            if (r5 != 0) goto L4d
        L49:
            int r0 = r6.l
            if (r0 <= 0) goto L54
        L4d:
            java.lang.String r1 = "user_is_auth"
            int r0 = r6.l
            r7.put(r1, r0)
        L54:
            return
        L55:
            r5 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC21665319js.LIZJ(org.json.JSONObject):void");
    }

    public AbstractC21665319js LJIJJ(JSONObject jSONObject) {
        this.b = jSONObject.optLong("local_time_ms", 0L);
        this.a = 0L;
        this.c = 0L;
        this.i = 0;
        this.e = 0L;
        this.f = 0L;
        this.d = null;
        this.g = null;
        this.h = null;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.f4545m = jSONObject.optString("_app_id");
        this.o = jSONObject.optInt("priority", -1);
        this.p = jSONObject.optInt("forward");
        this.q = jSONObject.optLong("_local_event_id", 0L);
        this.r = jSONObject.optLong("monitor_id", 0L);
        return this;
    }

    public void LJIIZILJ(Cursor cursor) {
        this.a = cursor.getLong(0);
        this.b = cursor.getLong(1);
        this.c = cursor.getLong(2);
        this.i = cursor.getInt(3);
        this.e = cursor.getLong(4);
        this.f = cursor.getLong(5);
        this.d = cursor.getString(6);
        this.g = cursor.getString(7);
        this.h = cursor.getString(8);
        this.j = cursor.getInt(9);
        this.k = cursor.getInt(10);
        this.l = cursor.getInt(11);
        this.f4545m = cursor.getString(12);
        this.o = cursor.getInt(13);
        this.p = cursor.getInt(14);
        String string = cursor.getString(15);
        if (C12ZC.LJIIIIZZ(string)) {
            try {
                this.q = Long.parseLong(string);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.sto.BaseData", "readDb", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        this.r = cursor.getLong(16);
        this.s = cursor.getInt(17);
    }

    public void LJJ(ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.b));
        contentValues.put("tea_event_index", Long.valueOf(this.c));
        contentValues.put("nt", Integer.valueOf(this.i));
        contentValues.put("user_id", Long.valueOf(this.e));
        contentValues.put("uid", Long.valueOf(this.f));
        contentValues.put("session_id", this.d);
        contentValues.put("user_unique_id", this.g);
        contentValues.put("ab_sdk_version", this.h);
        contentValues.put("user_type", Integer.valueOf(this.j));
        contentValues.put("user_is_login", Integer.valueOf(this.k));
        contentValues.put("user_is_auth", Integer.valueOf(this.l));
        contentValues.put("_app_id", this.f4545m);
        contentValues.put("priority", Integer.valueOf(this.o));
        contentValues.put("forward", Integer.valueOf(this.p));
        contentValues.put("_local_event_id", String.valueOf(this.q));
        contentValues.put("monitor_id", Long.valueOf(this.r));
        contentValues.put("event_stained", Integer.valueOf(this.s));
    }
}
