package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchTextCopyViewHolder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Si, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2162108Si {
    public static SearchTextCopyViewHolder LIZ(List textIdList, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(textIdList, "textIdList");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3132, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SearchTextCopyViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, textIdList);
    }
}
