package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.LearningStaggeredAppendViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AGM, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AGM extends C1AGL<Aweme, C1AGN<Aweme>> implements InterfaceC2180211AEe<Aweme, C1AGN<Aweme>> {
    public final PageContext LJIIIIZZ;
    public final Function1<View, Unit> LJIIIZ;
    public final Function1<View, Unit> LJIIJ;
    public final Function1<View, Unit> LJIIJJI;
    public final Function0<Unit> LJIIL;

    @Override // X.InterfaceC2180191AEc
    public final void LJI(RecyclerView.ViewHolder viewHolder) {
        C2180341AEr.LIZ(this, viewHolder);
    }

    @Override // X.InterfaceC2180191AEc
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C2180341AEr.LIZIZ(this, viewHolder);
    }

    @Override // X.InterfaceC2180191AEc
    public final boolean LJII(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(holder, "holder");
        return false;
    }

    @Override // X.InterfaceC2180191AEc
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
        Object holder = (C1AGN) viewHolder;
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof InterfaceC2180361AEt) {
            ((InterfaceC2180361AEt) holder).LIZIZ();
        }
    }

    public C1AGM(PageContext pageContext) {
        super(R.layout.__res_0x7f0d216d);
        this.LJIIIIZZ = pageContext;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJ = new C784070UiY<>(R.id.ek7, 0, new ALambdaS982S0100000_46(this, 1));
        this.LIZLLL = new C784070UiY<>(R.id.pwe, 1, new ALambdaS982S0100000_46(this, 2));
        this.LIZJ = new C784070UiY<>(R.id.pwf, 3, new ALambdaS939S0100000_2(this, 16));
    }

    @Override // X.C1AGL
    public final C1AGN<Aweme> LJIIIZ(View view, C2180391AEw<Aweme, ?, ?> manager) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (this.LJIIIIZZ != null) {
            return new LearningStaggeredAppendViewHolder(view, manager, new C1AIX(this.LJIIIIZZ), this.LJIIL);
        }
        return new LearningStaggeredAppendViewHolder(view, manager, null, this.LJIIL);
    }

    @Override // X.InterfaceC2180211AEe
    public final void LIZ(RecyclerView.ViewHolder viewHolder, C1ADX c1adx, C2180391AEw<Aweme, ?, ?> manager) {
        C1AGN holder = (C1AGN) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(manager, "manager");
        holder.h2(c1adx);
        if (c1adx instanceof C1ADG) {
            Function1<? super VH, Unit> function1 = this.LJI;
            if (function1 != 0) {
                function1.invoke(holder);
                return;
            }
            return;
        }
        if (c1adx instanceof C1ADJ) {
            Function2<? super VH, ? super Throwable, Unit> function2 = this.LJFF;
            if (function2 == 0) {
                return;
            }
            function2.invoke(holder, ((C1ADJ) c1adx).LIZIZ);
            return;
        }
        if (c1adx instanceof C1ADF) {
            return;
        }
        if (c1adx instanceof C1ADH) {
            Function1<? super VH, Unit> function12 = this.LJII;
            if (function12 == 0) {
                return;
            }
            function12.invoke(holder);
            return;
        }
        if (c1adx == null) {
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }
}
