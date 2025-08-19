package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautyListViewConfig;
import com.ss.android.ugc.aweme.tools.beauty.views.BeautyResourceImageTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366620lYf extends C1366600lYd {
    public static final /* synthetic */ int l = 0;
    public final BeautyResourceImageTextView j;
    public Function1<? super Boolean, Unit> k;

    @Override // X.C1366600lYd
    public final void j2(boolean z) {
        float f;
        View view = this.itemView;
        if (z) {
            f = 0.34f;
        } else {
            f = 1.0f;
        }
        view.setAlpha(f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1366620lYf(BeautyListViewConfig config, View itemView) {
        super(config, itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(config, "config");
        this.j = (BeautyResourceImageTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mgb);
        Intrinsics.checkNotNullExpressionValue(itemView.getContext(), "getContext(...)");
    }
}
