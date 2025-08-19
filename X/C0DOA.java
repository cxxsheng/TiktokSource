package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.searchsimilar.model.ProductFrame;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM;
import com.bytedance.android.shopping.widget.legacy.SquareImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DOA, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DOA extends FrameLayout {
    public final FrameLayout a;
    public final LinearLayout b;
    public final SquareImageView c;
    public final SquareImageView d;
    public boolean e;
    public ProductFrame f;
    public Integer g;
    public SimilarProductVM h;

    public final void LIZ(boolean z) {
        this.e = z;
        if (z) {
            LinearLayout linearLayout = this.b;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            SquareImageView squareImageView = this.c;
            if (squareImageView != null) {
                squareImageView.setVisibility(0);
            }
            SquareImageView squareImageView2 = this.d;
            if (squareImageView2 != null) {
                squareImageView2.setVisibility(8);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.b;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        SquareImageView squareImageView3 = this.c;
        if (squareImageView3 != null) {
            squareImageView3.setVisibility(8);
        }
        SquareImageView squareImageView4 = this.d;
        if (squareImageView4 == null) {
            return;
        }
        squareImageView4.setVisibility(0);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sea261.v.SimilarProductFrameView", "com_bytedance_android_shopping_searchsimilar_view_SimilarProductFrameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DOA(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0d8d, this, true);
        this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g8b);
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g7__res_0x7f0a325e);
        this.c = (SquareImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g7__res_0x7f0a325d);
        this.d = (SquareImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g8a);
    }
}
