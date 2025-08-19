package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0HWN, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HWN {
    public boolean LIZ;
    public C446690HWu LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public boolean LJII;
    public JSONObject LJIIIIZZ;
    public String LJIIIZ = "";
    public String LJIIJ = "";

    public static C0HWN LIZIZ(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        C0HWN c0hwn = new C0HWN();
        c0hwn.LIZ = z;
        c0hwn.LJIIIZ = str2;
        c0hwn.LJIIJ = str;
        c0hwn.LIZLLL = str3;
        c0hwn.LJ = str4;
        c0hwn.LJFF = str6;
        c0hwn.LJI = str5;
        return c0hwn;
    }

    public static C0HWN LIZJ(C446690HWu c446690HWu, int i, String str, String str2, String str3, boolean z, JSONObject jSONObject) {
        C0HWN c0hwn = new C0HWN();
        c0hwn.LIZ = true;
        c0hwn.LIZIZ = c446690HWu;
        c0hwn.LIZJ = i;
        if (jSONObject != null && jSONObject.optBoolean("is_use_uri", false)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uri_");
            sb.append(str);
            str = StringBuilderCache.release(sb);
        }
        c0hwn.LIZLLL = str;
        c0hwn.LJ = str2;
        c0hwn.LJI = str3;
        c0hwn.LJII = z;
        c0hwn.LJIIIIZZ = jSONObject;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("success wakeup ");
        sb2.append(c446690HWu.LIZLLL);
        sb2.append(" with method:");
        sb2.append(str);
        sb2.append(" component:");
        sb2.append(str2);
        C0HTH.LIZ("WakeUpResult", StringBuilderCache.release(sb2));
        return c0hwn;
    }

    public static C0HWN LIZ(C446690HWu c446690HWu, int i, String str, String str2, String str3, String str4, boolean z, JSONObject jSONObject) {
        C0HWN c0hwn = new C0HWN();
        c0hwn.LIZ = false;
        c0hwn.LIZIZ = c446690HWu;
        c0hwn.LIZJ = i;
        if (jSONObject != null && jSONObject.optBoolean("is_use_uri", false)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uri_");
            sb.append(str);
            str = StringBuilderCache.release(sb);
        }
        c0hwn.LIZLLL = str;
        c0hwn.LJ = str2;
        c0hwn.LJFF = str3;
        c0hwn.LJI = str4;
        c0hwn.LJII = z;
        c0hwn.LJIIIIZZ = jSONObject;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("failed wakeup ");
        sb2.append(c446690HWu.LIZLLL);
        sb2.append(" with method:");
        sb2.append(str);
        sb2.append(" component:");
        sb2.append(str2);
        sb2.append(" because: ");
        sb2.append(str3);
        C0HTH.LIZ("WakeUpResult", StringBuilderCache.release(sb2));
        return c0hwn;
    }
}
