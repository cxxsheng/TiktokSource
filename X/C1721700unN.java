package X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0unN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721700unN extends C1721690unM {
    public static final /* synthetic */ int h = 0;

    @Override // X.C1721690unM
    public final int m2() {
        int i;
        WindowManager windowManager = (WindowManager) this.b.getContext().getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            i = displayMetrics.widthPixels;
        } else {
            i = 0;
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLJI = ZoomUtils.LJI(context, 3);
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return ((i - (iLJI * 8)) - (ZoomUtils.LJI(context2, 5) * 2)) / 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1721700unN(ViewGroup parentView, View view) {
        super(parentView, view, 0);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.BaseActionbarViewHolder
    public final void h2(C1721670unK data, String barShowType) {
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(barShowType, "barShowType");
        super.h2(data, barShowType);
        ((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.ob2)).setFontType("regular");
        ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.ob2)).setTextSize(1, 14.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.ob2);
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        IMViewExtKt.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ZoomUtils.LJI(context, 6));
        C1435805cv.LIZJ(this.b, data.LJI);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.icon);
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        IMViewExtKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, ZoomUtils.LJI(context2, 15));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.icon);
        Context context3 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        IMViewExtKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, ZoomUtils.LJI(context3, 15));
        C1719980ukb.LJ(data);
        View view = this.b;
        C1719980ukb.LJ(data);
        if (C1720520ulT.LIZIZ) {
            i = R.drawable.im_bg_action_bar_younger;
        } else {
            i = R.drawable.im_bg_action_bar_fill;
        }
        view.setBackgroundResource(i);
        C1720800ulv.LIZIZ(this.b);
    }
}
