package X;

import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0qe8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562210qe8 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(TaskConfig taskConfig) {
        String bundle;
        if (StringsKt__StringsJVMKt.startsWith$default(taskConfig.getBundle(), "/", false, 2, null)) {
            String bundle2 = taskConfig.getBundle();
            if (bundle2 != null) {
                bundle = bundle2.substring(1);
                Intrinsics.checkExpressionValueIsNotNull(bundle, "(this as java.lang.String).substring(startIndex)");
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        } else {
            bundle = taskConfig.getBundle();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(taskConfig.getAccessKey());
        sb.append('_');
        sb.append(taskConfig.getChannel());
        sb.append('_');
        sb.append(bundle);
        return StringBuilderCache.release(sb);
    }
}
