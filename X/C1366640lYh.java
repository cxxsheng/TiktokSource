package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautyListViewConfig;
import com.ss.android.ugc.aweme.tools.beauty.views.BeautyResourceImageTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366640lYh extends C1366600lYd {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f3272m = 0;
    public final BeautyResourceImageTextView j;
    public final View k;
    public Function2<? super ComposerBeauty, ? super Integer, Unit> l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1366640lYh(BeautyListViewConfig config, View view) {
        super(config, view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.j = (BeautyResourceImageTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mgb);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mm__res_0x7f0a5542);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mgd);
        Intrinsics.checkNotNullExpressionValue(view.getContext(), "getContext(...)");
    }
}
