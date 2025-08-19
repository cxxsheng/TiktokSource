package X;

import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0HNE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HNE {
    public final String LIZ;
    public final int LIZIZ;
    public final List<Pair<String, String>> LIZJ;
    public final String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeviceResponse{\n body=");
        sb.append(this.LIZLLL);
        sb.append("\n headers=");
        sb.append(this.LIZJ);
        sb.append("\n code=");
        sb.append(this.LIZIZ);
        sb.append("\n url='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0HNE(int i, String str, String str2, List list) {
        this.LIZ = str;
        this.LIZIZ = i;
        if (list == null) {
            this.LIZJ = new ArrayList();
        } else {
            this.LIZJ = Collections.unmodifiableList(new ArrayList(list));
        }
        this.LIZLLL = str2;
    }
}
