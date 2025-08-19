package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10FA, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10FA extends C10F9<Aweme> implements C10KW {
    public final C1AIX c;
    public final Function0<Unit> d;
    public boolean e;

    @Override // X.C10KW
    public final void detach() {
        Intrinsics.checkNotNullParameter(this, "this");
    }

    @Override // X.C10KW
    public final void LIZIZ() {
        if (this.e) {
            C1AIX c1aix = this.c;
            if (c1aix != null) {
                C1AI0.LIZIZ.setLoading(c1aix);
            }
            Function0<Unit> function0 = this.d;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Override // X.C10F9
    public final void h2(C10FP c10fp) {
        super.h2(c10fp);
        this.e = c10fp instanceof C10FM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10FA(View view, C2180481AFf<Aweme, ?, ?> manager, C1AIX c1aix, Function0<Unit> function0) {
        super(view, manager);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.c = c1aix;
        this.d = function0;
    }
}
