package X;

import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.ProfileFansClub;
import com.bytedance.android.live.core.utils.LiveCountDisplayUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0akq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951330akq {
    public final ViewGroup LIZ;
    public final View LIZIZ;
    public final TextView LIZJ;
    public final TextView LIZLLL;
    public final TextView LJ;
    public final View LJFF;
    public final TextView LJI;
    public final TextView LJII;

    public C951330akq(ViewGroup container) throws Throwable {
        TextView textView;
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d42af, container, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.u0__res_0x7f0a89cb);
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.u0__res_0x7f0a89ce);
        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.u1a);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.u0_);
        } else {
            textView = null;
        }
        this.LIZJ = textView;
        this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.uxn);
        this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.uxm);
        this.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.uxo);
    }

    public final void LIZ(ProfileFansClub profileFansClub) {
        TextView textView;
        Pair<String, String> pairLIZIZ;
        View view = this.LJFF;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        C953670aoc.LIZ(this.LJI);
        if (profileFansClub == null) {
            pairLIZIZ = LiveCountDisplayUtil.LIZIZ(0L);
            Intrinsics.checkNotNullExpressionValue(pairLIZIZ, "getNumberWithSuffix(...)");
        } else {
            String str = profileFansClub.fansCountStr;
            if (str == null) {
                if (profileFansClub.fansCountSubStr == null) {
                    pairLIZIZ = LiveCountDisplayUtil.LIZIZ(profileFansClub.totalFansCount);
                    Intrinsics.checkNotNullExpressionValue(pairLIZIZ, "getNumberWithSuffix(...)");
                }
            } else {
                TextView textView2 = this.LJI;
                if (textView2 != null) {
                    textView2.setText(str);
                }
            }
            String str2 = profileFansClub.fansCountSubStr;
            if (str2 != null && (textView = this.LJII) != null) {
                textView.setText(str2);
                return;
            }
            return;
        }
        TextView textView3 = this.LJI;
        if (textView3 != null) {
            String str3 = (String) pairLIZIZ.first;
            str3.toString();
            textView3.setText(str3);
        }
        TextView textView4 = this.LJII;
        if (textView4 != null) {
            Object[] objArr = new Object[1];
            Object obj = pairLIZIZ.second;
            if (obj == null) {
                obj = "";
            }
            objArr[0] = obj;
            textView4.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a796, objArr));
        }
    }
}
