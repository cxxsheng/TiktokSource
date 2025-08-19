package X;

import com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D42, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D42 {
    public final Pair<IFTDRegistry, C1D4L> LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1D42(Pair<? extends IFTDRegistry, C1D4L> registryToResult, String enterFrom, String source) {
        Intrinsics.checkNotNullParameter(registryToResult, "registryToResult");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = registryToResult;
        this.LIZIZ = enterFrom;
        this.LIZJ = source;
    }
}
