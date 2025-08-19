package X;

import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B38, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B38 implements InterfaceC2202121B0l {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final PullType LIZLLL;

    public C1B38() {
        this(PullType.REFRESH, "slide", false, false);
    }

    public C1B38(PullType pullType, String refreshMethod, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(refreshMethod, "refreshMethod");
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        this.LIZ = z;
        this.LIZIZ = refreshMethod;
        this.LIZJ = z2;
        this.LIZLLL = pullType;
    }
}
