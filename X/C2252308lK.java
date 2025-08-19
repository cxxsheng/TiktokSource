package X;

import Y.AObjectS144S0100000_4;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08lK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2252308lK extends RecyclerView.ViewHolder {
    public final NextLiveData<Integer> a;
    public int b;
    public final TextView c;
    public final SmartImageView d;
    public final AObjectS144S0100000_4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2252308lK(View itemView, NextLiveData<Integer> curPlayingItem) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(curPlayingItem, "curPlayingItem");
        this.a = curPlayingItem;
        this.b = -1;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p__res_0x7f0a02f4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p__res_0x7f0a02f3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = new AObjectS144S0100000_4(this, 27);
    }
}
