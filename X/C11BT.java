package X;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.bindmobile.legacy.LegacyBindServiceImpl;
import com.ss.android.ugc.aweme.account.service.ILegacyBindService;
import com.ss.android.ugc.aweme.discover.ui.NoticeView;

/* renamed from: X.11BT, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11BT {
    public static boolean LIZJ;
    public final NoticeView LIZ;
    public final Context LIZIZ;

    public C11BT(NoticeView noticeView, FragmentActivity fragmentActivity) {
        this.LIZ = noticeView;
        this.LIZIZ = fragmentActivity;
        ILegacyBindService iLegacyBindServiceLJIIJ = LegacyBindServiceImpl.LJIIJ();
        C1G9S c1g9sLIZIZ = iLegacyBindServiceLJIIJ.LIZIZ();
        if (iLegacyBindServiceLJIIJ.LIZJ(true) && c1g9sLIZIZ != null) {
            noticeView.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) c1g9sLIZIZ.LIZ());
            spannableStringBuilder.append((CharSequence) " ");
            SpannableString spannableString = new SpannableString(fragmentActivity.getString(R.string.__res_0x7f110dd2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f0600fd)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            noticeView.setTitleText(spannableStringBuilder);
            noticeView.setOnInternalClickListener(new InterfaceC1451305fQ() { // from class: X.11BU
                @Override // X.InterfaceC1451305fQ
                public final void onCloseClick() {
                    this.LIZ.LIZ.setVisibility(8);
                }

                @Override // X.InterfaceC1451305fQ
                public final void onItemClick() {
                    if (this.LIZ.LIZIZ == null) {
                        return;
                    }
                    C2263821DcP.LIZIZ.LIZLLL();
                    ((C0VMG) AccountProxyService.bindService()).LIZIZ((Activity) this.LIZ.LIZIZ, "personal_home", null, null);
                    this.LIZ.LIZ.setVisibility(8);
                }
            });
            return;
        }
        noticeView.setVisibility(8);
    }
}
