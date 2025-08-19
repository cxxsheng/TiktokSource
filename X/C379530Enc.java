package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexView;
import com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexViewModule$observeSource$1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* renamed from: X.0Enc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379530Enc {
    public final SlideIndexView LIZ;
    public final TextView LIZIZ;
    public Job LIZJ;
    public View LIZLLL;

    public C379530Enc(Context context, ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1343, parentView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yj__res_0x7f0aa068);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SlideIndexView slideIndexView = (SlideIndexView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZ = slideIndexView;
        this.LIZIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yjg);
        slideIndexView.setOnTouchStateChange(new ALambdaS892S0100000_8(this, 335));
        BuildersKt__Builders_commonKt.launch$default(slideIndexView.a, null, null, new SlideIndexViewModule$observeSource$1(this, null), 3, null);
    }
}
