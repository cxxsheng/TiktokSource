package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.widget.BadgeTextView;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yWp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865200yWp {
    public final View LIZ;
    public final DmtTextView LIZIZ;
    public final ImageView LIZJ;
    public final BadgeTextView LIZLLL;
    public WorkBenchCellModel LJ;
    public Integer LJFF;
    public boolean LJI;

    public final void LIZJ() {
        this.LIZIZ.setTypeface(Typeface.defaultFromStyle(0));
        DmtTextView dmtTextView = this.LIZIZ;
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f060198));
        LIZ(false, this.LJI);
    }

    public final void LIZIZ() {
        Integer num = this.LJFF;
        if (num != null && num.intValue() == 1) {
            this.LIZJ.setVisibility(8);
            this.LIZLLL.setVisibility(8);
            this.LJI = false;
        }
        DmtTextView dmtTextView = this.LIZIZ;
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextPrimary));
        this.LIZIZ.setTypeface(Typeface.defaultFromStyle(1));
        LIZ(true, this.LJI);
    }

    public C1865200yWp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1d14, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LIZ = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zv4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zvj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zv6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZLLL = (BadgeTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public final void LIZ(boolean z, boolean z2) {
        String str;
        String str2;
        DmtTextView dmtTextView = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            str = "已选中";
        } else {
            str = "未选中";
        }
        sb.append(str);
        sb.append(", ");
        sb.append((Object) this.LIZIZ.getText());
        if (z2) {
            str2 = ", 有未读消息";
        } else {
            str2 = "";
        }
        sb.append(str2);
        C1435805cv.LIZJ(dmtTextView, StringBuilderCache.release(sb));
    }
}
