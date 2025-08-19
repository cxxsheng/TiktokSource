package X;

import androidx.lifecycle.viewmodel.CreationExtras;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F8o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389430F8o extends CreationExtras {
    public /* synthetic */ C389430F8o(int i) {
        this(C389440F8p.LIZIZ);
    }

    public C389430F8o(CreationExtras initialExtras) {
        Intrinsics.checkNotNullParameter(initialExtras, "initialExtras");
        this.LIZ.putAll(initialExtras.LIZ);
    }

    @Override // androidx.lifecycle.viewmodel.CreationExtras
    public final <T> T LIZ(C0F7N<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) ((LinkedHashMap) this.LIZ).get(key);
    }

    public final <T> void LIZIZ(C0F7N<T> key, T t2) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, t2);
    }
}
