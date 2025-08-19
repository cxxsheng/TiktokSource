package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570240qr5 {
    public static volatile boolean LIZ = true;

    @JvmStatic
    public static final void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(tag);
        sb.append(" ---- ");
        sb.append(msg);
        ALog.e("AutoTrackerLogger", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZIZ(View view, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append("ViewShowObserver");
            sb.append(" ---- view:");
            sb.append(view);
            sb.append(", msg:");
            sb.append(msg);
            ALog.d("AutoTrackerLogger", StringBuilderCache.release(sb));
        }
    }

    @JvmStatic
    public static final void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(tag);
        sb.append(" ---- ");
        sb.append(msg);
        ALog.d("AutoTrackerLogger", StringBuilderCache.release(sb));
    }
}
