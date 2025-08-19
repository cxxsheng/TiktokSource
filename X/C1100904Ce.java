package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1100904Ce extends FrameLayout implements InterfaceC1136210fZ2 {
    public final TextView a;
    public final ImageView b;

    @Override // X.InterfaceC1136210fZ2
    public final void LIZIZ() {
    }

    public View getView() {
        return this;
    }

    @Override // X.InterfaceC1136210fZ2
    public final void LJJIZ(boolean z) {
        if (z) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setText("松手即可删除");
                return;
            }
            return;
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setBackgroundResource(R.drawable.__res_0x7f081082);
        }
        TextView textView2 = this.a;
        if (textView2 == null) {
            return;
        }
        textView2.setText("拖到这里删除");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1100904Ce(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06e7, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bx1);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fl3);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fvg);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.pen1.co.v.mat.el.CloseMaskViewV2", "com_ss_android_ugc_luckybird_pendant_core_view_material_element_CloseMaskViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1136210fZ2
    public final void LIZJ(View view, boolean z) {
        String str;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
        if (z) {
            view.setAlpha(0.5f);
            String str2 = "";
            if ("".length() != 0) {
                str = "";
            } else {
                str = "暂不删除";
            }
            if ("".length() == 0) {
                str2 = "删除";
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.title("确认删除金币挂件吗");
            duxAlertDialogBuilder.message("删除挂件后，看视频将无法获得金币");
            duxAlertDialogBuilder.positiveButton(str, new ALambdaS938S0100000_1(view, 29));
            duxAlertDialogBuilder.negativeButton(str2, new ALambdaS962S0100000_25(view, 23));
            duxAlertDialogBuilder.forceHideCloseIcon(true);
            DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            duxAlertDialogBuild.setCanceledOnTouchOutside(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
        }
    }

    @Override // X.InterfaceC1136210fZ2
    public final boolean LIZ(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (getBottom() > i2 - view.getHeight()) {
            return true;
        }
        return false;
    }
}
