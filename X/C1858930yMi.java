package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0yMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858930yMi {
    @JvmStatic
    public static final void LIZIZ(String str) {
        if (str == null) {
            return;
        }
        IMLog.i("ForLongClick", str);
    }

    @JvmStatic
    public static final void LIZ(Context context, int i, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("context:");
        sb.append(context);
        sb.append(" sessionId:");
        sb.append(str);
        sb.append(" position:");
        sb.append(i);
        sb.append(' ');
        sb.append(str2);
        IMLog.i("ForLongClick", StringBuilderCache.release(sb));
    }
}
