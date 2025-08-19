package X;

import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HPO, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HPO {
    public final AnchorTransData LIZ;
    public final AnchorChecker.OnCheckStateListener LIZIZ;
    public final Disposable LIZJ;

    public C1HPO(AnchorTransData value, AnchorChecker.OnCheckStateListener onCheckStateListener, Disposable disposable) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.LIZ = value;
        this.LIZIZ = onCheckStateListener;
        this.LIZJ = disposable;
    }
}
