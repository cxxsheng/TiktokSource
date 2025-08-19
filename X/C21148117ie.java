package X;

import Y.AObjectS521S0100000_43;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21148117ie {
    public static final void LIZ(Disposable disposable, CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        if (compositeDisposable != null) {
            compositeDisposable.add(Disposables.INSTANCE.fromAction(new AObjectS521S0100000_43(disposable, 122)));
        }
    }
}
