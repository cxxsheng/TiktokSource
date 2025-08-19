package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0571, reason: invalid class name */
/* loaded from: classes23.dex */
public final class AnonymousClass0571 extends FrameLayout implements InterfaceC19287310Qy {
    public final BulletCardView a;
    public String b;
    public final LifecycleOwner c;

    @Override // X.InterfaceC19287310Qy
    public View getSelf() {
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BulletCardView bulletCardView = this.a;
        if (bulletCardView != null) {
            bulletCardView.release();
        }
        this.b = "";
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context context = getContext();
        if ((context instanceof Activity) && context != null && this.c != null) {
            setVisibility(0);
            BulletCardView bulletCardView = this.a;
            if (bulletCardView != null) {
                Uri uri = Uri.parse(this.b);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                IBulletContainer.DefaultImpls.loadUri$default(bulletCardView, uri, null, null, 6, null);
                return;
            }
            return;
        }
        setVisibility(8);
    }

    @Override // X.InterfaceC19287310Qy
    public final void LIZ(String str) {
        if (!ViewCompat.isAttachedToWindow(this) || str == null || TextUtils.equals(str, this.b)) {
            return;
        }
        this.b = str;
        BulletCardView bulletCardView = this.a;
        if (bulletCardView != null) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            IBulletContainer.DefaultImpls.loadUri$default(bulletCardView, uri, null, null, 6, null);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vs.v.VsBannerWebView", "com_ss_android_ugc_aweme_vs_view_VsBannerWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass0571(FragmentActivity context, BasePandaFragment lifecycleOwner, String str) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.b = "";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2bea, this, true);
        this.a = (BulletCardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.webview);
        this.c = lifecycleOwner;
        if (str != null) {
            this.b = str;
        }
    }
}
