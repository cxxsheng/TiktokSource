package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203461B5p implements InterfaceC534800KrT {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final CardContextState.TriggerReason LIZLLL;

    public C2203461B5p(Aweme aweme, int i, String str, CardContextState.TriggerReason reason) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = reason;
    }
}
