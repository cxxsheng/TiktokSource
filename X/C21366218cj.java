package X;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21366218cj extends C21367518cw {
    public final boolean g;
    public final FrameLayout h;
    public final float i;
    public View j;
    public final Rect k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f4469m;
    public InterfaceC21355618b1 n;
    public InterfaceC21372118dg o;
    public ImageView p;

    @Override // X.C21367518cw
    public float getInset() {
        return 0.0f;
    }

    @Override // X.C21367518cw
    public View getOutWindowView() {
        return this.j;
    }

    @Override // X.C21367518cw
    public float getRadius() {
        return this.i;
    }

    public final ImageView getShopImageView$style_aweme_release() {
        return this.p;
    }

    public final void setShopImageView$style_aweme_release(ImageView imageView) {
        this.p = imageView;
    }

    @Override // X.C21367518cw, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.goo.but.goo.GoodsButtonView", "com_ss_android_ad_splash_goods_button_goods_GoodsButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C21366218cj(Context context, C21366118ci rootView, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        new LinkedHashMap();
        super(context);
        this.g = z;
        this.h = rootView;
        this.i = C0X7D.LIZLLL(16, this);
        this.k = new Rect();
    }

    public final void LIZLLL(C21342218Xh c21342218Xh, FrameLayout.LayoutParams layoutParams, C2312151FVq c2312151FVq, Function1<? super ImageView, Unit> function1) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ImageView imageViewLIZJ = C21367018cr.LIZJ(context, c21342218Xh, layoutParams, c2312151FVq);
        C2198208cb.LIZ(imageViewLIZJ, this.h);
        function1.invoke(imageViewLIZJ);
    }

    public final ImageView LIZJ(C21342218Xh c21342218Xh, FrameLayout.LayoutParams layoutParams, int i, boolean z, C21370318dO c21370318dO, int i2) {
        if (c21342218Xh == null) {
            return null;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C21348218Zp c21348218Zp = new C21348218Zp(context);
        ImageView imageViewLIZ = c21348218Zp.LIZ(null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, layoutParams);
        AdImageParams adImageParams = new AdImageParams();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(C21342318Xi.LJIILLIIL(c21342218Xh));
        adImageParams.LIZIZ = Uri.parse(StringBuilderCache.release(sb));
        adImageParams.LJI = i;
        adImageParams.LJII = z;
        adImageParams.LJIIIIZZ = i2;
        c21348218Zp.LIZIZ(c21370318dO, adImageParams);
        C2198208cb.LIZ(imageViewLIZ, this.h);
        return imageViewLIZ;
    }
}
