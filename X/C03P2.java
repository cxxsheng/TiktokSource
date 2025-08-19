package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03P2, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C03P2 extends AbstractC886003Rn<Object> {
    public final C03QH b;

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return this.b;
    }

    public C03P2(C03QH selector) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        this.b = selector;
    }

    public void LJIIIZ(Aweme aweme, Object value, String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(value, "value");
        this.b.LIZJ = aweme.getAid();
        this.b.LIZIZ = tab;
        this.a.LIZ(value);
    }
}
