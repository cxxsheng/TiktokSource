package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.interaction.api.clonex.CloneXKevaUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AVU, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AVU {
    public static void LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Lazy lazy = CloneXKevaUtils.LIZ;
        String key = LIZIZ(uid, "local_avatar_path");
        Intrinsics.checkNotNullParameter(key, "key");
        CloneXKevaUtils.LIZ().erase(key);
        String key2 = LIZIZ(uid, "local_avatar_version");
        Intrinsics.checkNotNullParameter(key2, "key");
        CloneXKevaUtils.LIZ().erase(key2);
        String key3 = LIZIZ(uid, "local_avatar_id");
        Intrinsics.checkNotNullParameter(key3, "key");
        CloneXKevaUtils.LIZ().erase(key3);
    }

    public static String LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_clonex_");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}
