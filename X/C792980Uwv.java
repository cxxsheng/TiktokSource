package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.views.RoundImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uwv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792980Uwv extends RecyclerView.ViewHolder {
    public final RoundImageView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C792980Uwv(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m29);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (RoundImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
