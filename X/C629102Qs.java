package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Qs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C629102Qs {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(File file, String str, List list) {
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        File file2 = new File(StringsKt__StringsKt.removeSuffix(absolutePath, (CharSequence) str));
        if (file2.exists() && file2.isFile()) {
            ((ArrayList) list).add(file2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add group:");
            sb.append(file2.getAbsolutePath());
            StringBuilderCache.release(sb);
        }
    }
}
