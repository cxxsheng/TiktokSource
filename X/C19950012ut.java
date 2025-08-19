package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentLinkedDeque;

/* renamed from: X.12ut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19950012ut extends C0ISC {
    public static String LIZJ;
    public static final C19950012ut LIZIZ = new C19950012ut();
    public static final ConcurrentLinkedDeque<C19945612uB> LIZLLL = new ConcurrentLinkedDeque<>();

    public static String LJIIJ() {
        return LIZJ;
    }

    @Override // X.C0ISC
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalFeature(featureMap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static void LJIIIZ(String str) {
        if (str != null && str.length() != 0 && !TextUtils.equals(LIZJ, str)) {
            LIZJ = str;
            ConcurrentLinkedDeque<C19945612uB> concurrentLinkedDeque = LIZLLL;
            concurrentLinkedDeque.addFirst(new C19945612uB(str, System.currentTimeMillis()));
            if (concurrentLinkedDeque.size() > 32) {
                concurrentLinkedDeque.removeLast();
            }
        }
    }
}
