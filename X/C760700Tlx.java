package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tlx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760700Tlx {
    public static String LIZ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C427920GjT.LIZ(C2268221DjV.LIZ().LJLL().LJ(creationId).LIZ));
        sb.append(DraftResourceType.INFINI_PREVIEW.getNameSpace());
        sb.append(File.separator);
        sb.append("ai_erase");
        return StringBuilderCache.release(sb);
    }
}
