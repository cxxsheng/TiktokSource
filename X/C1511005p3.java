package X;

import Y.ACListenerS1S0301000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import defpackage.t2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05p3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1511005p3 extends PopupWindow {
    public final LinearLayout LIZ;
    public final ScrollView LIZIZ;
    public final ImageView LIZJ;
    public final int LIZLLL;

    public final void LIZ(View anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchor, iArr);
        getContentView().measure(0, 0);
        int width = ((iArr[0] + anchor.getWidth()) - getContentView().getMeasuredWidth()) + ((int) C938603ev.LIZ(8));
        if (width < 0) {
            ImageView imageView = this.LIZJ;
            imageView.setX(imageView.getX() + width);
        }
        int iLIZ = (int) C938603ev.LIZ(15);
        int measuredHeight = getContentView().getMeasuredHeight();
        int measuredHeight2 = (iArr[1] - measuredHeight) + iLIZ;
        if (measuredHeight2 < C938603ev.LIZ(30) + iLIZ) {
            this.LIZIZ.getLayoutParams().height = measuredHeight - (this.LIZLLL * (((int) Math.ceil((measuredHeight - iArr[1]) / this.LIZLLL)) + 1));
            getContentView().measure(0, 0);
            measuredHeight2 = (iArr[1] - getContentView().getMeasuredHeight()) + iLIZ;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, anchor, 0, width, measuredHeight2);
    }

    public C1511005p3(Context context, C1203220hJ7 requirement, Function2<? super Integer, ? super t2, Unit> function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requirement, "requirement");
        this.LIZLLL = context.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0709de);
        setContentView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2eea, null, true));
        setHeight(-2);
        setWidth(-2);
        setOutsideTouchable(true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.pb6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.v4l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZIZ = (ScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.a35);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZJ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        List<t2> listLIZ = requirement.LIZ();
        if (listLIZ != null) {
            int i = 0;
            for (Object obj : listLIZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                t2 t2Var = (t2) obj;
                LinearLayout linearLayout = this.LIZ;
                TextView textView = new TextView(context);
                textView.setPadding((int) C938603ev.LIZ(8), 0, (int) C938603ev.LIZ(8), 0);
                textView.setText(t2Var.LIZ());
                textView.setTextSize(1, 15.0f);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextPrimary));
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setWidth((int) C938603ev.LIZ(110));
                textView.setHeight(this.LIZLLL);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity(17);
                textView.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06012a)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS1S0301000_2(i, t2Var, function2, this, 12));
                linearLayout.addView(textView);
                i = i2;
            }
        }
    }
}
