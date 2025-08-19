package X;

import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B56, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B56 implements InterfaceC23453090u {
    public final boolean LIZ;
    public final String LIZIZ;
    public final PullType LIZJ;

    public C1B56() {
        this(false, "slide", PullType.REFRESH);
    }

    public C1B56(boolean z, String method, PullType pullType) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        this.LIZ = z;
        this.LIZIZ = method;
        this.LIZJ = pullType;
    }
}
