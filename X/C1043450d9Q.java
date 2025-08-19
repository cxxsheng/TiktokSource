package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Consumer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.list.event.CustomEventDispatcherKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d9Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043450d9Q extends AbstractC1041740d6f {
    public boolean LIZIZ = true;

    @Override // X.InterfaceC1042970d8e
    public final List<Integer> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(1000);
    }

    @Override // X.AbstractC1041740d6f, X.InterfaceC1043320d9D
    public final void LJ(InterfaceC1041790d6k context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CustomEventDispatcherKt.LIZ(context.zd(), C1043370d9I.class, new Consumer() { // from class: X.0d9S
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                this.LIZ.LIZIZ = true;
            }
        });
        C1059710dZe.LIZ(context.getAdapter(), C1040850d5E.class, new Consumer() { // from class: X.0d9R
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                RecyclerView.ViewHolder viewHolder = ((C1040850d5E) obj).LIZIZ;
                if ((viewHolder instanceof C1043480d9T) && this.LIZ.LIZIZ) {
                    C1043480d9T c1043480d9T = (C1043480d9T) viewHolder;
                    c1043480d9T.getClass();
                    C1048920dIF.LJFF(c1043480d9T.a, "show", 0);
                    this.LIZ.LIZIZ = false;
                }
            }
        });
    }

    @Override // X.AbstractC1041740d6f, X.InterfaceC1042970d8e
    /* renamed from: LIZ */
    public final boolean mo16LIZ(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LIZ(holder, i);
        return true;
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        C1043480d9T c1043480d9T;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C1043480d9T) && (c1043480d9T = (C1043480d9T) holder) != null) {
            c1043480d9T.a = LJFF().LIZ();
        }
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d048e, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1043480d9T(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
