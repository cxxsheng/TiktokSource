package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverSelectorUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MFB, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MFB extends FrameLayout {
    public View a;
    public DuxImageView b;
    public View c;

    public final void setImageDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        DuxImageView duxImageView = this.b;
        if (duxImageView != null) {
            duxImageView.setImageDrawable(drawable);
        }
    }

    public final void setCoverPath(String path) {
        DuxImageView duxImageView;
        Intrinsics.checkNotNullParameter(path, "path");
        Bitmap bitmapLIZIZ = CoverSelectorUtils.LIZIZ(path);
        if (bitmapLIZIZ != null && (duxImageView = this.b) != null) {
            duxImageView.setImageBitmap(bitmapLIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MFB(Context context) {
        DuxImageView duxImageView;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2e85, this);
        this.a = viewInflate;
        if (viewInflate != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ne8);
        } else {
            duxImageView = null;
        }
        this.b = duxImageView;
        View view = this.a;
        this.c = view != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._234_res_0x7f0abcc8) : null;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.sel.vie3.CoverRecommendFrameView", "com_ss_android_ugc_aweme_tools_infini_cover_selector_views_CoverRecommendFrameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
