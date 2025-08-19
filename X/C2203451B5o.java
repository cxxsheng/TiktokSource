package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203451B5o implements InterfaceC23453090u {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final CardContextState.TriggerReason LIZLLL;
    public final Fragment LJ;

    public C2203451B5o(Aweme aweme, String enterFrom, int i, String str, CardContextState.TriggerReason reason, Fragment fragment) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = reason;
        this.LJ = fragment;
    }
}
