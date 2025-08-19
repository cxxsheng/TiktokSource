package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.abtest.experiment.DoubleColumnRSOptExperiment;
import com.ss.android.ugc.aweme.search.viewholder.SearchGridRelatedWordsViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YcW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882250YcW {
    public static SearchGridRelatedWordsViewHolder LIZ(ViewGroup parent) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (Intrinsics.areEqual(DoubleColumnRSOptExperiment.LIZIZ().LIZJ(), Boolean.TRUE)) {
            i = R.layout.__res_0x7f0d306d;
        } else {
            i = R.layout.__res_0x7f0d306c;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SearchGridRelatedWordsViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
