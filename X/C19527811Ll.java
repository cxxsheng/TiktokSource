package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19527811Ll {
    public static final HashMap<String, Boolean> LIZ = new HashMap<>();

    public static String LIZ(String adFrom, String creatorId) {
        Intrinsics.checkNotNullParameter(adFrom, "adFrom");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adFrom_");
        sb.append(adFrom);
        sb.append("_creatorId_");
        sb.append(creatorId);
        return StringBuilderCache.release(sb);
    }
}
