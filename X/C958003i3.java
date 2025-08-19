package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.03i3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C958003i3 {
    public static String LIZ(String btm, String cd) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(cd, "cd");
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(StringsKt__StringsKt.split$default((CharSequence) btm, new String[]{"."}, false, 0, 6, (Object) null).subList(0, 2), ".", null, null, 0, null, null, 62, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strJoinToString$default);
        sb.append('.');
        sb.append(cd);
        return StringBuilderCache.release(sb);
    }
}
