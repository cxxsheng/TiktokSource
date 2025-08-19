package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0Hta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459670Hta {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tencent");
        String str = File.separator;
        sb.append(str);
        sb.append("mobileqq");
        sb.append(str);
        sb.append("opensdk");
        LIZ = StringBuilderCache.release(sb);
        LIZIZ = "tmp";
        LIZJ = "key_restore_landscape";
        LIZLLL = "key_pass_report_via_param";
        LJ = "key_pass_report_via_timely";
    }
}
