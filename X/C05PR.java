package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.awemepushapi.dynamic.PushDynamicActionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05PR, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05PR {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(PushDynamicActionInfo action) {
        Intrinsics.checkNotNullParameter(action, "action");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(action.getKey());
        sb.append('_');
        sb.append(action.getValue());
        return StringBuilderCache.release(sb);
    }
}
