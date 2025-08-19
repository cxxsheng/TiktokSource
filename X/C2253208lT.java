package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08lT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2253208lT {
    public static final void LIZ(RecyclerView recyclerView, Function1<? super RecyclerView.ViewHolder, Unit> block) {
        RecyclerView.ViewHolder childViewHolder;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (i < recyclerView.getChildCount() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i)) != null) {
                childViewHolder = recyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            } else {
                childViewHolder = null;
            }
            block.invoke(childViewHolder);
        }
    }
}
