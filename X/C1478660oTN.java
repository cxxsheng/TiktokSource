package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oTN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478660oTN implements InterfaceC1901807Qf, Disposable {
    public final CompositeDisposable a;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.dispose();
    }

    public C1478660oTN(int i) {
        CompositeDisposable disposable;
        if ((i & 2) != 0) {
            new SSettingKey<Long>() { // from class: X.0oTP
            }.getValue().longValue();
        }
        if ((i & 4) != 0) {
            disposable = new CompositeDisposable();
        } else {
            disposable = null;
        }
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a = disposable;
        new LinkedHashMap();
    }
}
