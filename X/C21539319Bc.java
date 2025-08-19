package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Bc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21539319Bc extends RecyclerView.ViewHolder {
    public final RecyclerView a;
    public List<AdFeedbackTag> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21539319Bc(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kht);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
