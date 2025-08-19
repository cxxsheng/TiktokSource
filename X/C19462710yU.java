package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10yU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19462710yU extends AbstractC19460410y7<C19463010yX, InterfaceC19458910xs> {
    public final ImageView LJIIIZ;

    @Override // X.InterfaceC19460510y8
    public final String getTag() {
        return "self_item_right_icon_block";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19462710yU(View view) {
        super(view, (InterfaceC19458910xs) null, 6);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.tgh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIIZ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC19460410y7
    public final void LIZIZ(C19463010yX data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        this.LJIIIZ.setVisibility(8);
        if (TextUtils.equals(data.LIZ.getUid(), AccountProxyService.userService().getCurUserId())) {
            this.LJIIIZ.setVisibility(0);
        }
    }
}
