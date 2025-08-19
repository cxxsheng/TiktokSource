package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HQv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC445140HQv {
    public static final /* synthetic */ int LJIIJ = 0;
    public final List<String> LIZ = new ArrayList();
    public final List<String> LIZIZ = new ArrayList();
    public final List<String> LIZJ = new ArrayList();
    public final List<String> LIZLLL = new ArrayList();
    public final List<String> LJ = new ArrayList();
    public final List<String> LJFF = new ArrayList();
    public long LJI;
    public long LJII;
    public int LJIIIIZZ;
    public long LJIIIZ;

    public abstract String LIZ(String str, List<C445110HQs> list);

    public abstract void LIZJ(JSONObject jSONObject);

    public final void LIZLLL(JSONObject jSONObject) {
        LJ("host_group", this.LIZ, jSONObject);
        LJ("equal_group", this.LIZIZ, jSONObject);
        LJ("prefixes_group", this.LIZJ, jSONObject);
        LJ("contain_group", this.LIZLLL, jSONObject);
        LJ("pattern_group", this.LJ, jSONObject);
        LJ("full_url_group", this.LJFF, jSONObject);
    }

    public final boolean LIZIZ(Uri uri) {
        if (!((ArrayList) this.LIZ).isEmpty()) {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String host = uri.getHost();
                Pattern pattern = C443350HJy.LIZ;
                if (host != null && str != null) {
                    int length = host.length();
                    int length2 = str.length();
                    int i = 0;
                    int i2 = 0;
                    int i3 = -1;
                    int i4 = -1;
                    while (true) {
                        if (i < length) {
                            if (i2 < length2 && (str.charAt(i2) == '?' || str.charAt(i2) == host.charAt(i))) {
                                i++;
                                i2++;
                            } else if (i2 < length2 && str.charAt(i2) == '*') {
                                i4 = i;
                                i3 = i2;
                                i2++;
                            } else if (i3 != -1) {
                                i2 = i3 + 1;
                                i4++;
                                i = i4;
                            }
                        } else {
                            while (i2 < length2) {
                                if (str.charAt(i2) == '*') {
                                    i2++;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        String path = uri.getPath();
        if (path != null) {
            if (!((ArrayList) this.LIZIZ).isEmpty()) {
                Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    if (path.equals(str2)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("path equal hit: ");
                        sb.append(str2);
                        StringBuilderCache.release(sb);
                        return true;
                    }
                }
            }
            if (!((ArrayList) this.LIZJ).isEmpty()) {
                Iterator it3 = ((ArrayList) this.LIZJ).iterator();
                while (it3.hasNext()) {
                    String str3 = (String) it3.next();
                    if (path.startsWith(str3)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("path prefix hit: ");
                        sb2.append(str3);
                        StringBuilderCache.release(sb2);
                        return true;
                    }
                }
            }
            if (!((ArrayList) this.LIZLLL).isEmpty()) {
                Iterator it4 = ((ArrayList) this.LIZLLL).iterator();
                while (it4.hasNext()) {
                    String str4 = (String) it4.next();
                    if (path.contains(str4)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("path contain hit: ");
                        sb3.append(str4);
                        StringBuilderCache.release(sb3);
                        return true;
                    }
                }
            }
            if (!((ArrayList) this.LJ).isEmpty()) {
                Iterator it5 = ((ArrayList) this.LJ).iterator();
                while (it5.hasNext()) {
                    String str5 = (String) it5.next();
                    if (path.matches(str5)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("path pattern hit: ");
                        sb4.append(str5);
                        StringBuilderCache.release(sb4);
                        return true;
                    }
                }
            }
        }
        if (!((ArrayList) this.LJFF).isEmpty()) {
            Iterator it6 = ((ArrayList) this.LJFF).iterator();
            while (it6.hasNext()) {
                String str6 = (String) it6.next();
                if (uri.toString().matches(str6)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("full url hit: ");
                    sb5.append(str6);
                    StringBuilderCache.release(sb5);
                    return true;
                }
            }
        }
        return false;
    }

    public static void LJ(String str, List list, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    ((ArrayList) list).add(strOptString);
                }
            }
        }
    }
}
