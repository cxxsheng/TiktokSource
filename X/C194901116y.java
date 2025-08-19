package X;

import android.text.SpannableString;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.116y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194901116y implements C117R {
    public final CloseFriendsInviteDialogConfig LIZ;
    public final C0WUU LIZIZ;

    @Override // X.C117R
    public final void LIZ() {
        Button button = this.LIZIZ.LIZJ;
        if (button != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("  ");
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            sb.append(brandService.getString(R.string.__res_0x7f113369, BrandService.LIZIZ));
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C2187408ar(button.getContext(), R.drawable.__res_0x7f08213f), 0, 1, 33);
            button.setText(spannableString);
        }
    }

    @Override // X.C117R
    public final void initView() {
        if (AnonymousClass1173.LIZIZ(this.LIZ)) {
            CharSequence text = AppContextManager.INSTANCE.getApplicationContext().getText(R.string.__res_0x7f113368);
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            TextView textView = this.LIZIZ.LIZ;
            if (textView != null) {
                C382980EtB c382980EtB = C382980EtB.LIZ;
                String originText = text.toString();
                c382980EtB.getClass();
                Intrinsics.checkNotNullParameter(originText, "originText");
                if (CloseFriendsRelationService.LIZIZ.LIZLLL()) {
                    originText = StringsKt__StringsJVMKt.replace$default(originText, "添加", "标记", false, 4, (Object) null);
                }
                textView.setText(originText);
            }
            TextView textView2 = this.LIZIZ.LIZIZ;
            if (textView2 != null) {
                BrandService brandService = BrandService.INSTANCE;
                brandService.getClass();
                textView2.setText(brandService.getString(R.string.__res_0x7f11336a, BrandService.LIZIZ));
            }
            C0WUT.LIZ(this.LIZIZ, new ALambdaS869S0100000_38(this, 149));
        }
    }

    public C194901116y(CloseFriendsInviteDialogConfig config, C0WUU onboardingUI) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onboardingUI, "onboardingUI");
        this.LIZ = config;
        this.LIZIZ = onboardingUI;
    }
}
