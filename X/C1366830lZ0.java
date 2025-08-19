package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "info sticker panel has been refactored.")
/* renamed from: X.0lZ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366830lZ0 extends RecyclerView.ViewHolder {
    public final StyleTextView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1366830lZ0(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lu__res_0x7f0a5028);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (StyleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
