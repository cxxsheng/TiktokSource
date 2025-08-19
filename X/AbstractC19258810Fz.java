package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Fz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19258810Fz implements C14N3, Disposable {
    public final /* synthetic */ C1075160dyZ a;
    public final View b;
    public final C1AIX c;
    public final List<Pair<LiveData<?>, Observer<?>>> d;
    public final Context e;
    public final FeedScene f;
    public final Fragment g;
    public final C1327810kY4 h;
    public Aweme i;
    public int j;
    public boolean k;

    @Override // X.C14N3
    public final void LIZIZ() {
    }

    public abstract void LIZLLL();

    public void LJ() {
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isDisposed();
    }

    @Override // X.C14N3
    public final void detach() {
        LJ();
    }

    public void LJFF() {
        dispose();
        LIZJ();
    }

    @Override // X.C14N3
    public final void unbind() {
        LJFF();
        this.k = false;
    }

    public final void LIZJ() {
        for (Pair<LiveData<?>, Observer<?>> pair : this.d) {
            LiveData<?> first = pair.getFirst();
            Observer<?> second = pair.getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<kotlin.Any>");
            first.removeObserver(second);
        }
        ((ArrayList) this.d).clear();
    }

    public final void LIZ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        C1075160dyZ c1075160dyZ = this.a;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposable);
    }

    @Override // X.C14N3
    public final void bind(Aweme aweme, int i) {
        this.i = aweme;
        this.j = i;
        LIZJ();
        LIZLLL();
        this.k = true;
    }

    public AbstractC19258810Fz(View itemView, C1AIX vhContext) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.a = new C1075160dyZ();
        this.b = itemView;
        this.c = vhContext;
        this.d = new ArrayList();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.e = context;
        this.f = vhContext.getScene();
        this.g = vhContext.getFragment();
        vhContext.isDarkMode();
        this.h = vhContext.LIZ();
        this.j = -1;
    }
}
