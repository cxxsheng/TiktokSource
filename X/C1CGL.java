package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.1CGL, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CGL extends C1CGB {
    public final String LJFF;

    @Override // X.C1CGB
    public final File LJ() {
        return new File(this.LJFF);
    }

    public C1CGL(Context context, String str, String str2, String str3) {
        super(context, str, str3, "DEEPCLEAN");
        this.LJFF = str2;
    }

    public static C1CGL LJII(Context context, String str, String str2, String str3) {
        if (context != null && str2 != null) {
            C1CGL c1cgl = new C1CGL(context, str, str2, str3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create general module:");
            sb.append(c1cgl);
            StringBuilderCache.release(sb);
            return c1cgl;
        }
        return null;
    }
}
