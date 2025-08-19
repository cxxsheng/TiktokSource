package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0zGT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893500zGT {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{".jpg", ".jpeg", ".png", ".gif", ".wav", "pcx", "tga", "exif", "fpx", "svg", LiveAudienceAvatarConfig.V2, "heif", LiveAudienceAvatarConfig.V1});

    public static final boolean LIZIZ(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        if (file.isFile() && file.exists()) {
            return true;
        }
        return false;
    }

    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (!StringsKt__StringsJVMKt.endsWith$default(str, separator, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(separator);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static final boolean LIZJ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Iterator<T> it = LIZ.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsJVMKt.endsWith(str, (String) it.next(), true)) {
                return true;
            }
        }
        return false;
    }
}
