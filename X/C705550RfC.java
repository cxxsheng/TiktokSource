package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705550RfC {
    public static String LIZIZ(String key, String gender, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(gender, "gender");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append(gender);
        sb.append("_key_selected_album_for_beauty_mode_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(String key, String gender, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(gender, "gender");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append(gender);
        sb.append("_key_selected_album_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(String key, String gender, String resId, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(resId, "resId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append(gender);
        sb.append("_composer_beauty_manual_");
        sb.append(resId);
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
