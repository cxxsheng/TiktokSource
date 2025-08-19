package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GHL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GHL {
    public static final String LIZ(String creationId, String effectMD5) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(effectMD5, "effectMD5");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJJIJL().LIZIZ(creationId, DraftResourceType.ROOT));
        sb.append(effectMD5);
        sb.append("/effect_cache/download/");
        return StringBuilderCache.release(sb);
    }

    public static final String LIZIZ(String creationId, String effectMD5) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(effectMD5, "effectMD5");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJJIJL().LIZIZ(creationId, DraftResourceType.ROOT));
        sb.append(effectMD5);
        sb.append("/effect_cache/");
        return StringBuilderCache.release(sb);
    }
}
