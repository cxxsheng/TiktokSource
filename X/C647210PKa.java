package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647210PKa implements C07VH, InterfaceC647230PKc {
    public final AtomicInteger a = new AtomicInteger(1);
    public final ConcurrentHashMap<String, WeakReference<Object>> b = new ConcurrentHashMap<>();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.clear();
    }

    @Override // X.InterfaceC647230PKc
    public final <T> C647220PKb<T> LJIL(T obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        int andIncrement = this.a.getAndIncrement();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.getClass().getSimpleName());
        sb.append('@');
        sb.append(andIncrement);
        String strRelease = StringBuilderCache.release(sb);
        this.b.put(strRelease, new WeakReference<>(obj));
        return new C647220PKb<>(strRelease);
    }

    @Override // X.InterfaceC647230PKc
    public final <T> T LJJJ(C647220PKb<T> token) {
        Intrinsics.checkNotNullParameter(token, "token");
        String str = token.LIZ;
        WeakReference<Object> weakReference = this.b.get(str);
        if (weakReference != null) {
            T t2 = (T) weakReference.get();
            if (t2 != null) {
                return t2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("object ID '");
            sb.append(str);
            sb.append("' is recycled");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("object ID '");
        sb2.append(str);
        sb2.append("' is invalid");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
