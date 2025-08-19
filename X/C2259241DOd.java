package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.uipack.view.MusicChooseCorrectTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259241DOd extends RecyclerView.ViewHolder {
    public final C1DPD a;
    public final MusicChooseCorrectTextView b;
    public final MusicChooseCorrectTextView c;
    public C1DMO d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2259241DOd(View itemView, C2259351DOo c2259351DOo) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c2259351DOo;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._11a_res_0x7f0ab60d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (MusicChooseCorrectTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._11b_res_0x7f0ab60e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (MusicChooseCorrectTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
