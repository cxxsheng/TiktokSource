package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05g9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1455805g9 implements InterfaceC21570519Nc {
    public final Context LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public View LIZLLL;
    public View LJ;
    public TextView LJFF;
    public final float LJI;
    public InterfaceC1455705g8 LJII;

    @Override // X.InterfaceC21570519Nc
    public final void onCanceled() {
        Context context = this.LIZ;
        DuxToast.showText(context, context.getString(R.string.__res_0x7f11255b));
        onRemove();
    }

    @Override // X.InterfaceC21570519Nc
    public final void onRemove() {
        Context context = this.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.widget.FrameLayout");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, android.R.id.content);
        View view = this.LIZLLL;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            this.LIZLLL = null;
        }
    }

    @Override // X.InterfaceC21570519Nc
    public final void LIZIZ(C19NY listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJII = listener;
    }

    public C1455805g9(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = R.drawable.__res_0x7f081492;
        this.LIZJ = R.drawable.__res_0x7f0815ee;
        this.LJI = UIUtils.dip2Px(context, 80.0f);
    }

    @Override // X.InterfaceC21570519Nc
    public final void setVisibility(boolean z) {
        View view = this.LIZLLL;
        if (view == null) {
            return;
        }
        if (z) {
            view.setVisibility(0);
            return;
        }
        Context context = this.LIZ;
        DuxToast.showText(context, context.getString(R.string.__res_0x7f11255d));
        view.setVisibility(8);
    }

    @Override // X.InterfaceC21570519Nc
    public final void LIZ(Integer num) {
        if (num == null) {
            return;
        }
        TextView textView = this.LJFF;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(num);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        UIUtils.updateLayout(this.LJ, (int) ((this.LJI * num.intValue()) / 100), -3);
    }

    @Override // X.InterfaceC21570519Nc
    public final void LIZLLL(Integer num) {
        if (num == null) {
            return;
        }
        TextView textView = this.LJFF;
        if (textView != null) {
            textView.setText(this.LIZ.getString(R.string.__res_0x7f112558));
        }
        UIUtils.updateLayout(this.LJ, (int) ((this.LJI * num.intValue()) / 100), -3);
    }

    @Override // X.InterfaceC21570519Nc
    public final void LIZJ(Integer num) throws Throwable {
        int iIntValue;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ImageView imageView;
        ImageView imageView2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (this.LIZLLL == null) {
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.widget.FrameLayout");
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, android.R.id.content);
            View view = this.LIZLLL;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d0bd3, viewGroup, false);
            this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setElevation(UIUtils.dip2Px(this.LIZ, 8.0f));
            }
            viewGroup.addView(this.LIZLLL);
            View view2 = this.LIZLLL;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._39x_res_0x7f0ac404);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View view3 = this.LIZLLL;
            if (view3 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._165_res_0x7f0ab6f4);
            } else {
                textView = null;
            }
            this.LJFF = textView;
            View view4 = this.LIZLLL;
            if (view4 != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.f_3_res_0x7f0a2c89)) != null) {
                imageView2.setImageResource(this.LIZIZ);
            }
            View view5 = this.LIZLLL;
            if (view5 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.f_4_res_0x7f0a2c8a)) != null) {
                imageView.setImageResource(this.LIZJ);
            }
            View view6 = this.LIZLLL;
            if (view6 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.esb);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            View view7 = this.LIZLLL;
            if (view7 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.iv_close);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 1900));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 1901));
            }
        }
        LIZ(Integer.valueOf(iIntValue));
    }
}
