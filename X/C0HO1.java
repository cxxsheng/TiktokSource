package X;

import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0HO1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HO1 {
    public final String LIZ;
    public final int LIZIZ;
    public final Map<String, String> LIZJ;
    public final String LIZLLL;
    public final Exception LJ;
    public String LJFF;

    public static C0HO1 LIZ() {
        Pair<Integer, String> pair = C0HO2.LIZ;
        return new C0HO1(((Integer) pair.first).intValue(), "", (String) pair.second, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeviceResponse{\n body=");
        sb.append(this.LIZLLL);
        sb.append("\n headers=");
        sb.append(this.LIZJ);
        sb.append("\n code=");
        sb.append(this.LIZIZ);
        sb.append("\n logId=");
        sb.append(this.LJFF);
        sb.append("\n url='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static C0HO1 LIZIZ(Exception exc) {
        return new C0HO1(((Integer) C0HO2.LIZ.first).intValue(), exc.getMessage(), exc);
    }

    public C0HO1(int i, String str, Exception exc) {
        this.LIZ = "";
        this.LIZIZ = i;
        this.LIZJ = new HashMap();
        this.LIZLLL = str;
        this.LJ = exc;
    }

    public C0HO1(int i, String str, String str2, Map map) {
        this.LIZ = str;
        this.LIZIZ = i;
        if (map == null) {
            this.LIZJ = new HashMap();
        } else {
            this.LIZJ = Collections.unmodifiableMap(new HashMap(map));
        }
        this.LIZLLL = str2;
    }
}
