package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mbZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406860mbZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (FileUtils.LIZJ(dir)) {
            FileUtils.LJIIZILJ(new File(dir));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove dir: ");
            sb.append(dir);
            C1771850w6G.LJI("Moment_File_", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dir: ");
        sb2.append(dir);
        sb2.append(" is not exist");
        C1771850w6G.LJI("Moment_File_", StringBuilderCache.release(sb2));
    }
}
