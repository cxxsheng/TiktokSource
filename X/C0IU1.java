package X;

import android.view.View;
import androidx.transition.Transition;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0IU1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IU1 {
    public View LIZIZ;
    public final Map<String, Object> LIZ = new HashMap();
    public final ArrayList<Transition> LIZJ = new ArrayList<>();

    public final int hashCode() {
        return (this.LIZIZ.hashCode() * 31) + this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransitionValues@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(":\n");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("    view = ");
        sb2.append(this.LIZIZ);
        sb2.append("\n");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append("    values:");
        String strRelease3 = StringBuilderCache.release(sb3);
        for (String str : ((HashMap) this.LIZ).keySet()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease3);
            sb4.append("    ");
            sb4.append(str);
            sb4.append(": ");
            sb4.append(((HashMap) this.LIZ).get(str));
            sb4.append("\n");
            strRelease3 = StringBuilderCache.release(sb4);
        }
        return strRelease3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0IU1) {
            C0IU1 c0iu1 = (C0IU1) obj;
            if (this.LIZIZ == c0iu1.LIZIZ && this.LIZ.equals(c0iu1.LIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
