package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Z1, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05Z1 {
    public static final boolean LIZ(Context context, int[] iArr, String str) {
        int i = iArr[0];
        if (i >= 0 && i <= ScreenUtils.getScreenWidth(context)) {
            int i2 = iArr[1];
            if (i2 >= 0 && i2 <= ScreenUtils.getScreenHeight(context)) {
                return true;
            }
            OlderGuideManager olderGuideManager = OlderGuideManager.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" -- checkLoc");
            String msg = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("1: ");
            sb2.append(iArr[1]);
            new RuntimeException(StringBuilderCache.release(sb2));
            olderGuideManager.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            return false;
        }
        OlderGuideManager olderGuideManager2 = OlderGuideManager.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append(" -- checkLoc");
        String msg2 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("0: ");
        sb4.append(iArr[0]);
        new RuntimeException(StringBuilderCache.release(sb4));
        olderGuideManager2.getClass();
        Intrinsics.checkNotNullParameter(msg2, "msg");
        return false;
    }

    public static final boolean LIZIZ(View view, View view2, int i, int i2, double d) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return false;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kb8);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(21, 0);
        layoutParams2.addRule(11, 0);
        layoutParams2.topMargin = 0;
        layoutParams2.addRule(21, -1);
        layoutParams2.addRule(11, -1);
        int[] iArr = {0, 0};
        int[] iArr2 = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, iArr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view2, iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (!LIZ(context, iArr, "rightViewHandler")) {
            return false;
        }
        layoutParams2.topMargin = iArr[1] - UnitUtils.dp2px(24.0d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.i2r);
        ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.addRule(16, 0);
        layoutParams4.addRule(0, 0);
        layoutParams4.addRule(8, 0);
        layoutParams4.bottomMargin = 0;
        layoutParams4.rightMargin = 0;
        layoutParams4.setMarginEnd(0);
        layoutParams4.addRule(16, R.id.kb8);
        layoutParams4.addRule(0, R.id.kb8);
        layoutParams4.addRule(8, R.id.kb8);
        layoutParams4.bottomMargin = UnitUtils.dp2px(d);
        int iDp2px = UnitUtils.dp2px(12.0d);
        layoutParams4.rightMargin = iDp2px;
        layoutParams4.setMarginEnd(iDp2px);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, layoutParams4);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.hm4);
        ViewGroup.LayoutParams layoutParams5 = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        int[] iArr3 = {0, 0};
        int[] iArr4 = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view2, iArr4);
        iArr3[0] = iArr3[0] - iArr4[0];
        iArr3[1] = iArr3[1] - iArr4[1];
        Context context2 = view2.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (!LIZ(context2, iArr3, "adaptIcon")) {
            return false;
        }
        layoutParams6.topMargin = iArr3[1];
        int i3 = iArr3[0];
        layoutParams6.leftMargin = i3;
        layoutParams6.setMarginStart(i3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams6);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight() != 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredWidth() != 0) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.draw(canvas);
            canvas.save();
            imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            return true;
        }
        OlderGuideManager olderGuideManager = OlderGuideManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight());
        sb.append(", ");
        sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredWidth());
        new RuntimeException(StringBuilderCache.release(sb));
        olderGuideManager.getClass();
        return false;
    }
}
