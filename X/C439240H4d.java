package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.text.Regex;

/* renamed from: X.0H4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439240H4d implements InterfaceC1269410j1s {
    public static final Regex LIZ = new Regex("\n");

    @Override // X.InterfaceC1269410j1s
    public final void d(String str) {
        if (str.length() >= 4000) {
            Iterator<T> it = LIZ.split(str, 0).iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    @Override // X.InterfaceC1269410j1s
    public final void LIZ(String str, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('\n');
        sb.append(Log.getStackTraceString(th));
        d(StringBuilderCache.release(sb));
    }
}
