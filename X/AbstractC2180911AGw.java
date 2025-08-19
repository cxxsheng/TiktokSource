package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AGw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2180911AGw extends RecyclerView.ViewHolder implements InterfaceC2180351AEs<Aweme>, InterfaceC2180361AEt, Disposable {
    public final /* synthetic */ C1075160dyZ a;
    public final Context b;
    public Aweme c;
    public int d;
    public boolean e;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.dispose();
    }

    public abstract void h2();

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isDisposed();
    }

    public abstract void onUnbind();

    @Override // X.InterfaceC2180361AEt
    public final void LIZIZ() {
        ((LearningBaseCardHolder) ((AbstractC2180921AGx) this)).i.LIZIZ();
    }

    @Override // X.InterfaceC2180361AEt
    public final void detach() {
        ((LearningBaseCardHolder) ((AbstractC2180921AGx) this)).i.detach();
    }

    @Override // X.InterfaceC2180351AEs
    public final void unbind() {
        if (this.e) {
            onUnbind();
            this.e = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2180911AGw(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = new C1075160dyZ();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.b = context;
        this.d = -1;
    }

    @Override // X.InterfaceC2180351AEs
    public final void d(Aweme aweme, int i, C1078580e45 query, C2180391AEw<Aweme, ?, ?> manager) {
        Aweme data = aweme;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.c = data;
        this.d = i;
        h2();
        this.e = true;
    }
}
