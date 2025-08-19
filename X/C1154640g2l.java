package X;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0g2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154640g2l extends FrameLayout implements InterfaceC19287310Qy, ByteXGenericLifecycleObserver {
    public final BulletCardView a;
    public final String b;
    public final C1154660g2n c;

    @Override // X.InterfaceC19287310Qy
    public View getSelf() {
        return this;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        BulletCardView bulletCardView = this.a;
        if (bulletCardView != null) {
            bulletCardView.release();
        }
    }

    @Override // X.InterfaceC19287310Qy
    public final void LIZ(String str) {
        BulletCardView bulletCardView;
        if (str != null && str.length() != 0 && (bulletCardView = this.a) != null) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            bulletCardView.loadUri(uri, null, this.c);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon10.v.LvBannerWebView", "com_ss_android_ugc_aweme_longvideo_view_LvBannerWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0g2n] */
    public C1154640g2l(FragmentActivity context, BasePandaFragment lifecycleOwner, String str) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.c = new IBulletLifeCycle.Base() { // from class: X.0g2n
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onClose() {
                super.onClose();
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onOpen() {
                super.onOpen();
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                BulletCardView bulletCardView = this.a.a;
                if (bulletCardView != null) {
                    ViewExtensionsKt.LJIIIIZZ(bulletCardView);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                C540801wx.LIZ("lvideo_profile_banner_error_monitor", this.a.b, MapsKt__MapsKt.mapOf(TuplesKt.to("guide_url", uri.toString()), TuplesKt.to("error_desc", String.valueOf(e.getMessage()))));
                BulletCardView bulletCardView = this.a.a;
                if (bulletCardView != null) {
                    ViewExtensionsKt.LJII(bulletCardView);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2bda, this, true);
        BulletCardView bulletCardView = (BulletCardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.webview);
        this.a = bulletCardView;
        if (bulletCardView != null) {
            bulletCardView.setAutoReleasableWhenDetached(true);
        }
        this.b = str;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
