package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardUIOpt2;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688260tvR extends AbstractC2204171B8i {
    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        C2335241GMl c2335241GMlLIZJ;
        C2335201GMh c2335201GMhLJII;
        Integer numLIZJ;
        ViewGroup.LayoutParams layoutParams;
        Integer numLIZLLL;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        C2335241GMl c2335241GMlLIZJ2 = JXHomePageC2UIExp.LIZJ();
        if (c2335241GMlLIZJ2 != null && (numLIZLLL = c2335241GMlLIZJ2.LIZLLL()) != null) {
            AnonymousClass0976.LJFF(numLIZLLL.intValue(), itemView);
        } else if (CardUIOpt2.LIZ()) {
            AnonymousClass0976.LJFF(4, itemView);
        } else {
            AnonymousClass0976.LJFF(8, itemView);
        }
        if (JXHomePageC2UIExp.LIZ() && (c2335241GMlLIZJ = JXHomePageC2UIExp.LIZJ()) != null && (c2335201GMhLJII = c2335241GMlLIZJ.LJII()) != null && (numLIZJ = c2335201GMhLJII.LIZJ()) != null) {
            int iIntValue = numLIZJ.intValue();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fa1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams.height = UtilityKotlinExtentionsKt.getDpInt(iIntValue);
            }
        }
    }
}
