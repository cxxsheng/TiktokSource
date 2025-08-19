package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0yVW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864390yVW extends BasePopWindow {
    public final int LJIIIZ;

    @Override // com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow
    public final int LJ() {
        return R.layout.__res_0x7f0d1a7e;
    }

    @Override // com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow
    public final void LJFF() {
        TextView textView;
        String str;
        super.LJFF();
        View view = this.LIZLLL;
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_0_res_0x7f0a2066)) != null) {
            int i = this.LJIIIZ;
            if (i != 1 && i != 3) {
                str = "一键标记为待跟进用户";
            } else if (C1754270vdu.LJI().LJIIIIZZ()) {
                str = "点击此处可切回个人版";
            } else {
                str = "点击此处可切回企业版";
            }
            textView.setText(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow
    public final C1864460yVd LIZLLL() {
        int iRoundToInt;
        int iRoundToInt2;
        int i = this.LJIIIZ;
        if (i != 1 && i != 3) {
            C1864460yVd c1864460yVd = new C1864460yVd();
            c1864460yVd.LIZ = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(C1740710vI2.LIZIZ(), 20.0f));
            c1864460yVd.LIZIZ = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(C1740710vI2.LIZIZ(), 134.0f));
            c1864460yVd.LIZJ = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(C1740710vI2.LIZIZ(), 8.0f));
            if (IMMessageTabBigFontOpt.LIZ()) {
                AhaUtil.Companion.getClass();
                iRoundToInt2 = C1865690yXc.LJFF(180.0f, this.LIZ);
            } else {
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(C1740710vI2.LIZIZ(), 180.0f));
            }
            c1864460yVd.LIZLLL = iRoundToInt2;
            return c1864460yVd;
        }
        C1864460yVd c1864460yVd2 = new C1864460yVd();
        c1864460yVd2.LIZ = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(C1740710vI2.LIZIZ(), 20.0f));
        c1864460yVd2.LIZIZ = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(C1740710vI2.LIZIZ(), 67.0f));
        c1864460yVd2.LIZJ = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(C1740710vI2.LIZIZ(), 8.0f));
        if (IMMessageTabBigFontOpt.LIZ()) {
            AhaUtil.Companion.getClass();
            iRoundToInt = C1865690yXc.LJFF(170.0f, this.LIZ);
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(C1740710vI2.LIZIZ(), 170.0f));
        }
        c1864460yVd2.LIZLLL = iRoundToInt;
        return c1864460yVd2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1864390yVW(int i, Context context) {
        super(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIIIZ = i;
    }
}
