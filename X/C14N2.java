package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14N2, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14N2 implements C14N3 {
    public final ArrayList<C14N3> a = new ArrayList<>();

    @Override // X.C14N3
    public final void LIZIZ() {
        Iterator<C14N3> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // X.C14N3
    public final void detach() {
        Iterator<C14N3> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().detach();
        }
    }

    @Override // X.C14N3
    public final void unbind() {
        Iterator<C14N3> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().unbind();
        }
    }

    public final void LIZ(C14N3 presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a.add(presenter);
    }

    @Override // X.C14N3
    public final void bind(Aweme aweme, int i) {
        Iterator<C14N3> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().bind(aweme, i);
        }
    }
}
