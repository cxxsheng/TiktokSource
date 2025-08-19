package X;

import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BnR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302980BnR {
    public static PreviewDataContext LIZ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.bytedance.android.live.broadcast.preview.base");
        sb.append(clazz.getName());
        PreviewDataContext previewDataContext = (PreviewDataContext) C183P.LJ(clazz, StringBuilderCache.release(sb));
        if (previewDataContext == null) {
            return (PreviewDataContext) C183P.LJ(clazz, clazz);
        }
        return previewDataContext;
    }
}
