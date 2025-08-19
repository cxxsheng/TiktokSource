package X;

import android.view.View;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Frh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2324261Frh<T> extends AbstractC2324271Fri<T> {
    public final C2324891Fsi c;

    @Override // X.AbstractC2294591Ekw
    public void onDetached() {
        this.c.LIZIZ = false;
        boolean z = this.b instanceof AbstractC2324251Frg;
    }

    @Override // X.AbstractC2294591Ekw
    public void LLJILJIL() {
        AbstractC2324251Frg abstractC2324251Frg;
        C2324891Fsi c2324891Fsi = this.c;
        c2324891Fsi.LIZIZ = true;
        T t2 = this.b;
        if (t2 instanceof AbstractC2324251Frg) {
            abstractC2324251Frg = (AbstractC2324251Frg) t2;
        } else {
            abstractC2324251Frg = null;
        }
        this.itemView.getContext();
        c2324891Fsi.LIZ(abstractC2324251Frg);
        boolean z = this.b instanceof AbstractC2324251Frg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2324271Fri, X.AbstractC2294591Ekw
    public void onBind(T t2) {
        AbstractC2324251Frg abstractC2324251Frg;
        super.onBind(t2);
        if ((t2 instanceof AbstractC2324251Frg) && (abstractC2324251Frg = (AbstractC2324251Frg) t2) != null) {
            C2324891Fsi c2324891Fsi = this.c;
            this.itemView.getContext();
            c2324891Fsi.LIZ(abstractC2324251Frg);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2324261Frh(View itemView, ShoppingGuideViewModel shoppingGuideViewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = new C2324891Fsi(shoppingGuideViewModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2324271Fri, X.AbstractC2294591Ekw
    public void h2(T t2, List<Object> payloads) {
        AbstractC2324251Frg abstractC2324251Frg;
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.h2(t2, payloads);
        if ((t2 instanceof AbstractC2324251Frg) && (abstractC2324251Frg = (AbstractC2324251Frg) t2) != null) {
            C2324891Fsi c2324891Fsi = this.c;
            this.itemView.getContext();
            c2324891Fsi.LIZ(abstractC2324251Frg);
        }
    }
}
