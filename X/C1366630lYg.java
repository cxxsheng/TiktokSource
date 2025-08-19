package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautyListViewConfig;
import com.ss.android.ugc.aweme.tools.beauty.views.BeautyResourceImageTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366630lYg extends C1366600lYd {
    public static final /* synthetic */ int l = 0;
    public final BeautyResourceImageTextView j;
    public Function2<? super String, ? super Boolean, Unit> k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1366630lYg(BeautyListViewConfig config, View view) {
        super(config, view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.j = (BeautyResourceImageTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mgb);
        Intrinsics.checkNotNullExpressionValue(this.itemView.getContext(), "getContext(...)");
    }
}
