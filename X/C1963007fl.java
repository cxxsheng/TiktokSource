package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.util.ArrayList;

/* renamed from: X.07fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1963007fl {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ() {
        Context contextLJI = C1621630sBy.LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("record");
        sb.append(System.currentTimeMillis());
        sb.append(".mp4");
        return C1952607e5.LIZJ(contextLJI, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(ArrayList arrayList) {
        if (arrayList != null && arrayList.size() > 0) {
            AsyncTaskHook.execute(new C0HR2(), arrayList.toArray(new String[0]));
        }
    }
}
