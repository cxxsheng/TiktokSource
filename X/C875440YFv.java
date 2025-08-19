package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875440YFv implements C0Y11 {
    public final C0Y11 a;
    public Function0<Unit> b;

    @Override // X.C0Y11
    public final void jb() {
        this.a.jb();
    }

    public C875440YFv(C0Y11 playVideoObserver) {
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        this.a = playVideoObserver;
    }

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
        this.a.IU(aweme);
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
