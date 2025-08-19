package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y9X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850760y9X extends C1851600yAt {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f3823t = 0;

    @Override // X.C1851600yAt
    public final void o2() {
        AppCompatTextView appCompatTextView = this.g;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(0);
        }
        AppCompatTextView appCompatTextView2 = this.g;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setIncludeFontPadding(false);
            appCompatTextView2.setLines(1);
            ViewGroup.LayoutParams layoutParams = appCompatTextView2.getLayoutParams();
            if (layoutParams != null) {
                int i = C1850170y8a.L;
                layoutParams.width = C1850170y8a.L;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView2, layoutParams);
            }
            appCompatTextView2.setText(C0FEA.LIZ(R.string.__res_0x7f1145cd));
            appCompatTextView2.setBackground(ContextCompat.getDrawable(appCompatTextView2.getContext(), R.drawable.im_bg_session_list_stealth_text));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1850760y9X(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.C1851600yAt
    public final void r2(AppCompatTextView appCompatTextView, String str) {
        if (appCompatTextView != null) {
            appCompatTextView.setText(C0FQE.LIZIZ().getNickname());
        }
    }
}
