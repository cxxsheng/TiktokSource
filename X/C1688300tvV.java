package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688300tvV extends AbstractC2204171B8i {
    public final InterfaceC1688340tvZ a;

    public C1688300tvV(InterfaceC1688340tvZ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        TextView textView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        View rootView = getRootView();
        if (rootView != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bnm)) != null) {
            textView.setText(this.a.LIZ(aweme));
            this.a.LIZLLL(aweme, textView);
            Float fLJIIIZ = this.a.LJIIIZ();
            if (fLJIIIZ != null) {
                textView.setTextSize(fLJIIIZ.floatValue());
            }
            if (JXHomePageC2UIExp.LIZ()) {
                textView.setPadding(UtilityKotlinExtentionsKt.getDpInt(8), UtilityKotlinExtentionsKt.getDpInt(10), UtilityKotlinExtentionsKt.getDpInt(8), UtilityKotlinExtentionsKt.getDpInt(8));
            }
        }
    }
}
