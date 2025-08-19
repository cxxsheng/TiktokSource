package X;

import android.content.Context;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ixigua.create.publish.video.coverpick.other.VideoFrameCache;
import com.ixigua.create.publish.video.coverpick.view.CoverVideoFrameView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548650LWy extends RelativeLayout {
    public int a;
    public float b;
    public final LinearLayout c;
    public final RelativeLayout.LayoutParams d;
    public final CoverVideoFrameView e;
    public C1770200w3b f;

    private final void setDuration(long j) {
    }

    public final void setScrollHandler(C0LX0 c0lx0) {
    }

    public final int getIndex() {
        return this.a;
    }

    public final void setIndex(int i) {
        this.a = i;
    }

    public final void setCache(VideoFrameCache videoFrameCache) {
        CoverVideoFrameView coverVideoFrameView = this.e;
        if (coverVideoFrameView != null) {
            coverVideoFrameView.setCache(videoFrameCache);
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
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C548650LWy(Context context) {
        super(context, null, 0);
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d4509, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jkc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = linearLayout;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        this.d = (RelativeLayout.LayoutParams) layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l84);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        CoverVideoFrameView coverVideoFrameView = (CoverVideoFrameView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = coverVideoFrameView;
        coverVideoFrameView.setThumbWidth(C548610LWu.LIZ);
        coverVideoFrameView.setThumbHeight(C548610LWu.LIZIZ);
        coverVideoFrameView.setPxMs(C548610LWu.LIZ());
        coverVideoFrameView.setFrameDuration(1000);
        coverVideoFrameView.setInterceptDrawDivide(true);
    }

    public final void LIZ(C1770200w3b data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f = data;
        CoverVideoFrameView coverVideoFrameView = this.e;
        coverVideoFrameView.getClass();
        coverVideoFrameView.f8209m = data;
        coverVideoFrameView.p = data.LJIIJJI;
        coverVideoFrameView.o = null;
        long j = data.LJ;
        coverVideoFrameView.h = j;
        coverVideoFrameView.f = (int) (j * coverVideoFrameView.c);
        coverVideoFrameView.getLayoutParams().width = coverVideoFrameView.f;
        int i2 = coverVideoFrameView.g;
        coverVideoFrameView.i = i - i2;
        coverVideoFrameView.j = i + i2;
        coverVideoFrameView.requestLayout();
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            coverVideoFrameView.invalidate();
        } else {
            coverVideoFrameView.postInvalidate();
        }
        C1770200w3b c1770200w3b = this.f;
        if (c1770200w3b != null) {
            setDuration(c1770200w3b.LIZLLL);
            int i3 = C548610LWu.LIZ;
            this.b = c1770200w3b.LJFF * C548610LWu.LIZ();
            C548610LWu.LIZ();
        }
        if (this.f != null) {
            this.d.width = (int) (r0.LIZLLL * C548610LWu.LIZ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, this.d);
            this.c.getPaddingLeft();
            this.c.setPadding(-((int) this.b), 0, 0, 0);
        }
    }
}
