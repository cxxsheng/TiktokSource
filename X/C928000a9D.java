package X;

import com.ss.android.ugc.aweme.feed.viewholder.StyleAB;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a9D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928000a9D {
    public static StyleAB LIZ;

    public static final void LIZ(Disposable disposable, CompositeDisposable cd) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        Intrinsics.checkNotNullParameter(cd, "cd");
        cd.add(disposable);
    }
}
