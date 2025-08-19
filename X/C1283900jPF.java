package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: X.0jPF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283900jPF extends WeakReference<Object> {
    public final String LIZ;

    public static void LIZ(Object obj, String str) {
        if (obj != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" must not be null");
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1283900jPF(Object obj, String str, ReferenceQueue referenceQueue) {
        super(obj, referenceQueue);
        LIZ(obj, "referent");
        LIZ(referenceQueue, "referenceQueue");
        LIZ(str, "key");
        this.LIZ = str;
    }
}
