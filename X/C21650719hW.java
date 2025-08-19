package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.19hW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21650719hW {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final boolean LJFF;
    public final JSONObject LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppLogEventData{category='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", tag='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", ext_json=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C21650719hW(String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = z;
        this.LJI = jSONObject;
    }
}
