package X;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Umi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786650Umi {
    public final ConcurrentHashMap<String, Disposable> LIZ = new ConcurrentHashMap<>();

    public final void LIZ(Disposable disposable, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        Disposable disposableRemove = this.LIZ.remove(key);
        if (disposableRemove != null && !disposableRemove.isDisposed()) {
            disposableRemove.dispose();
        }
        this.LIZ.put(key, disposable);
    }
}
