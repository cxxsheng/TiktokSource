package X;

import Y.ACListenerS74S0100000_37;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ixigua.utility.XGUIUtils;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0zVB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1902620zVB {
    public final View LIZ;
    public final TextView LIZIZ;
    public final View LIZJ;
    public final TextView LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final View LJI;
    public final View LJII;
    public int LJIIIIZZ;

    public AbstractC1902620zVB(View view) {
        TypedArray typedArrayObtainStyledAttributes;
        Drawable drawableMutate;
        this.LIZ = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ywl);
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ywp);
        this.LIZIZ = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ywg);
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ywm);
        this.LIZLLL = textView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS74S0100000_37(this, 19));
        this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ywn);
        this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ywj);
        this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ywh);
        Context context = view.getContext();
        if (context != null) {
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ProgressBar) && (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(android.R.style.Widget.Material.Light.ProgressBar.Large, new int[]{android.R.attr.indeterminateDrawable})) != null) {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
                if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060901));
                    ((ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setIndeterminateDrawable(drawableMutate);
                }
            }
            int iDip2Px = (int) UIUtils.dip2Px(context, 28.0f);
            UIUtils.updateLayout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iDip2Px, iDip2Px);
            UIUtils.setViewVisibility(textView, 8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                int iDip2Px2 = (int) UIUtils.dip2Px(context, 20.0f);
                XGUIUtils.updatePadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, -3, iDip2Px2, -3, iDip2Px2);
                UIUtils.updateLayout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, -3, iDip2Px + iDip2Px2 + iDip2Px2);
                XGUIUtils.updatePadding(textView, -3, 0, -3, 0);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060953));
                textView.setTextSize(13.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS74S0100000_37(this, 20));
            }
        }
    }
}
