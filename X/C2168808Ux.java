package X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.ui.button.wave.SplashAdCommonWaveButtonView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2168808Ux extends RelativeLayout {
    public int a;
    public SplashAdCommonWaveButtonView b;
    public ImageView c;
    public C21367318cu d;
    public Function1<? super HashMap<String, Object>, Unit> e;

    public final List<RectF> getClickArea() {
        Rect rect;
        ArrayList arrayList = new ArrayList();
        ImageView imageView = this.c;
        if (imageView != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(imageView, iArr);
            int i = iArr[0];
            arrayList.add(new RectF(i, iArr[1], i + imageView.getWidth(), iArr[1] + imageView.getHeight()));
        }
        SplashAdCommonWaveButtonView splashAdCommonWaveButtonView = this.b;
        if (splashAdCommonWaveButtonView != null) {
            C21367318cu c21367318cu = this.d;
            if (c21367318cu != null) {
                rect = c21367318cu.LJIIL;
            } else {
                rect = null;
            }
            int[] iArr2 = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(splashAdCommonWaveButtonView, iArr2);
            if (rect == null) {
                int i2 = iArr2[0];
                arrayList.add(new RectF(i2, iArr2[1], i2 + splashAdCommonWaveButtonView.getWidth(), iArr2[1] + splashAdCommonWaveButtonView.getHeight()));
            } else {
                arrayList.add(new RectF(iArr2[0] - C0X7D.LIZLLL(rect.left, this), iArr2[1] - C0X7D.LIZLLL(rect.top, this), iArr2[0] + splashAdCommonWaveButtonView.getWidth() + C0X7D.LIZLLL(rect.right, this), iArr2[1] + splashAdCommonWaveButtonView.getHeight() + C0X7D.LIZLLL(rect.bottom, this)));
                return arrayList;
            }
        }
        return arrayList;
    }

    public C2168808Ux(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        setClipChildren(false);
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.but.variant.VariantButton", "com_ss_android_ad_splash_button_variant_VariantButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
