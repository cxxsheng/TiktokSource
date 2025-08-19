package com.bytedance.android.gamecp.business.gamedetail.view.intro;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class GameIntroImageVH extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final View f;
    public final HSImageView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameIntroImageVH(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(14));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(13));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(15));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(16));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(12));
        this.f = itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jrr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
