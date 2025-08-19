package X;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788230UpG<T> extends WeakReference<T> {
    public final String LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C788230UpG(T t2, String key) {
        super(t2);
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
    }
}
