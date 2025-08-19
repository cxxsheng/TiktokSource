package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.GiftTabTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648230sss extends RecyclerView.ViewHolder {
    public final GiftTabTextView a;
    public final /* synthetic */ ViewOnClickListenerC1648200ssp b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1648230sss(ViewOnClickListenerC1648200ssp viewOnClickListenerC1648200ssp, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = viewOnClickListenerC1648200ssp;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j19);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (GiftTabTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
