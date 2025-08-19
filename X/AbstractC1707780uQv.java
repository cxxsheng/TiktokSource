package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1707780uQv {
    public final String LIZ;

    public AbstractC1707780uQv(String str) {
        this.LIZ = str;
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Format");
        sb.append(this.LIZ);
        IMLog.i(StringBuilderCache.release(sb), msg);
    }
}
