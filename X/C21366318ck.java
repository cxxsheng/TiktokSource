package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21366318ck extends C21367518cw {
    public final FrameLayout g;
    public final float h;
    public C21366318ck i;
    public final Rect j;
    public int k;
    public ImageView l;

    @Override // X.C21367518cw
    public float getInset() {
        return 0.0f;
    }

    @Override // X.C21367518cw
    public View getOutWindowView() {
        return this.i;
    }

    @Override // X.C21367518cw
    public float getRadius() {
        return this.h;
    }

    public final ImageView getStoreImageView$style_aweme_release() {
        return this.l;
    }

    public final void setStoreImageView$style_aweme_release(ImageView imageView) {
        this.l = imageView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.goo.but.sto.StoreButtonView", "com_ss_android_ad_splash_goods_button_store_StoreButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C21366318ck(Context context, C21366518cm rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        new LinkedHashMap();
        super(context);
        this.g = rootView;
        this.h = C0X7D.LIZLLL(16, this);
        this.j = new Rect();
    }

    public final void LIZJ(C21342218Xh c21342218Xh, FrameLayout.LayoutParams layoutParams, C2312151FVq c2312151FVq, Function1<? super ImageView, Unit> function1) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ImageView imageViewLIZJ = C21367018cr.LIZJ(context, c21342218Xh, layoutParams, c2312151FVq);
        C2198208cb.LIZ(imageViewLIZJ, this.g);
        function1.invoke(imageViewLIZJ);
    }
}
