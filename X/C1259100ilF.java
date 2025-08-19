package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import java.util.Arrays;

/* renamed from: X.0ilF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1259100ilF {
    public String[] LIZ;
    public String LIZIZ;
    public String LIZJ;
    public JsonElement LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfItem{stackFeatures=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", protectorType='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", returnType='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", returnValue='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
