package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgTextViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576980MdJ {
    public static OwnerMsgTextViewHolder LIZ(ViewGroup parent, RecyclerView recyclerView) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18b1, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new OwnerMsgTextViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, recyclerView);
    }
}
