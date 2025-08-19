package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XMW, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XMW extends RecyclerView.ViewHolder {
    public final DuxTextView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XMW(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2m0_res_0x7f0aba17);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = duxTextView;
        ProfileLargeFontModeUtil.LIZ.getClass();
        duxTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
    }
}
