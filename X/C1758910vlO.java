package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0vlO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758910vlO {
    public static String LIZ(int i, String recommendScene) {
        Intrinsics.checkNotNullParameter(recommendScene, "recommendScene");
        if (StringsKt__StringsKt.isBlank(recommendScene) || Intrinsics.areEqual(recommendScene, "unknown")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("type_");
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return recommendScene;
    }
}
