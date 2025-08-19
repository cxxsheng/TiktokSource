package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05yu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1572105yu {
    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("ttlive_descriptor_load_new", msg);
    }

    @JvmStatic
    public static final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name: FragmentAction; msg: ");
        sb.append(msg);
        LIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name: LiveWidgetLoadTaskInOrder; msg: ");
        sb.append(msg);
        LIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name: LiveWidgetLoadTaskTogether; msg: ");
        sb.append(msg);
        LIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name: LiveWidgetLoadTaskTrigger; msg: ");
        sb.append(msg);
        LIZ(StringBuilderCache.release(sb));
    }
}
