package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.util.ReaderLog;

/* renamed from: X.1BiI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2216511BiI {
    public final void LIZ(Exception exc) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("未处理的异常");
        sb.append("error:");
        sb.append(Log.getStackTraceString(exc));
        ReaderLog.LIZ(6, "ReaderLog-阅读器异常", StringBuilderCache.release(sb), new Object[0]);
    }
}
