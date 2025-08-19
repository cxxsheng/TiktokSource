package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0rjS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1603950rjS extends C1604320rk3 {

    @SerializedName("portrait")
    public String LIZIZ;

    @SerializedName("landscape")
    public String LIZJ;

    public C1603950rjS(C1606720rnv c1606720rnv) {
        super(c1606720rnv);
    }

    public final String LIZ(Context context) {
        String str;
        if (context == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        if (context.getResources().getConfiguration().orientation == 1) {
            str = this.LIZIZ;
        } else {
            str = this.LIZJ;
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
