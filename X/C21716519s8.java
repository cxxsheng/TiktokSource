package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* renamed from: X.19s8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21716519s8 implements InterfaceC21716819sB {
    public final WeakReference<C21716319s6> LIZ;
    public final /* synthetic */ C21716319s6 LIZIZ;

    public C21716519s8(C21716319s6 c21716319s6, C21716319s6 c21716319s62) {
        this.LIZIZ = c21716319s6;
        this.LIZ = new WeakReference<>(c21716319s62);
    }

    public final void LIZ(String str, String str2, int i, JSONObject jSONObject, String str3) {
        C21716319s6 c21716319s6 = this.LIZ.get();
        if (c21716319s6 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh settings: code ");
        sb.append(i);
        sb.append(", message = ");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (i != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refresh data fail. code = ");
            sb2.append(i);
            StringBuilderCache.release(sb2);
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("general_settings");
        if (jSONObjectOptJSONObject != null) {
            long jOptLong = jSONObjectOptJSONObject.optLong("config_version");
            C21717219sF c21717219sF = c21716319s6.LIZLLL;
            if (jOptLong < 1) {
                c21717219sF.getClass();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("set config version fail. version = ");
                sb3.append(jOptLong);
                StringBuilderCache.release(sb3);
            } else {
                c21717219sF.LIZJ = jOptLong;
            }
            C21716219s5 c21716219s5 = this.LIZIZ.LJ.get("common");
            c21716219s5.LJ("config_version", jOptLong);
            int iOptInt = jSONObjectOptJSONObject.optInt("fetch_interval");
            if (iOptInt > 0 && iOptInt != c21716219s5.LIZ("fetch_interval", -1)) {
                c21716219s5.LIZLLL("fetch_interval", iOptInt);
                c21716319s6.LIZLLL.getClass();
                this.LIZIZ.LIZJ(iOptInt);
            }
            long jOptLong2 = jSONObjectOptJSONObject.optLong("local_cache_expire");
            if (jOptLong2 > 0) {
                c21716219s5.LJ("local_cache_expire", System.currentTimeMillis() + (jOptLong2 * 1000));
            }
            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("use_local_cache");
            c21716219s5.LIZLLL("use_local_cache", zOptBoolean ? 1 : 0);
            if (!zOptBoolean) {
                this.LIZIZ.LJ.get("vod").LJFF();
                this.LIZIZ.LJ.get("mdl").LJFF();
                this.LIZIZ.LJ.get("upload").LJFF();
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("custom_settings");
        if (jSONObjectOptJSONObject2 != null) {
            if (str2 != null && !str2.equals("all")) {
                this.LIZIZ.LIZLLL(str2, str3, jSONObjectOptJSONObject2.optJSONObject(str2));
                return;
            }
            this.LIZIZ.LIZLLL("vod", str3, jSONObjectOptJSONObject2.optJSONObject("vod"));
            this.LIZIZ.LIZLLL("mdl", str3, jSONObjectOptJSONObject2.optJSONObject("mdl"));
            this.LIZIZ.LIZLLL("upload", str3, jSONObjectOptJSONObject2.optJSONObject("upload"));
        }
    }
}
