package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08lU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2253308lU {
    public static final List<RecyclerView.ViewHolder> LIZ(RecyclerView recyclerView) {
        RecyclerView.ViewHolder childViewHolder;
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        ArrayList arrayList = new ArrayList();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (childViewHolder = recyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null) {
                arrayList.add(childViewHolder);
            }
        }
        return arrayList;
    }
}
