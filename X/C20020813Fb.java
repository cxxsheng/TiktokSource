package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Fb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20020813Fb {
    public final Aweme LIZ;
    public Aweme LIZIZ;
    public final List<Aweme> LIZJ;

    public C20020813Fb(Aweme originLeadingAweme, Aweme aweme, List<Aweme> candidateAweme) {
        Intrinsics.checkNotNullParameter(originLeadingAweme, "originLeadingAweme");
        Intrinsics.checkNotNullParameter(candidateAweme, "candidateAweme");
        this.LIZ = originLeadingAweme;
        this.LIZIZ = aweme;
        this.LIZJ = candidateAweme;
    }
}
