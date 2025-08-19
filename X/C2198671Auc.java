package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Auc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198671Auc extends AbstractC2198851Auu {
    public final C675070QTe a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2198671Auc(C675070QTe mPlaceholderView) {
        super(mPlaceholderView);
        Intrinsics.checkNotNullParameter(mPlaceholderView, "mPlaceholderView");
        this.a = mPlaceholderView;
    }

    @Override // X.AbstractC2198811Auq
    public final void h2(AbstractC2198871Auw holderData) {
        Intrinsics.checkNotNullParameter(holderData, "holderData");
        if (!(holderData instanceof C2198741Auj)) {
            return;
        }
        C675070QTe c675070QTe = this.a;
        C2198741Auj placeholderViewData = (C2198741Auj) holderData;
        c675070QTe.getClass();
        Intrinsics.checkNotNullParameter(placeholderViewData, "placeholderViewData");
        c675070QTe.b = placeholderViewData;
        ViewGroup.LayoutParams layoutParams = c675070QTe.getLayoutParams();
        layoutParams.height = placeholderViewData.LIZJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c675070QTe, layoutParams);
    }
}
