package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0Wxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844350Wxa extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    private final SmartImageView getLeftIconView() {
        return (SmartImageView) this.a.getValue();
    }

    private final TextView getNumberView() {
        return (TextView) this.c.getValue();
    }

    private final TextView getTitleView() {
        return (TextView) this.b.getValue();
    }

    public final void setLeftIcon(int i) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i);
        lightenImageRequestBuilderLoad.into(getLeftIconView());
        lightenImageRequestBuilderLoad.display();
    }

    public final void setRightIcon(Drawable drawable) {
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_right_icon)).setImageDrawable(drawable);
    }

    public final void setServiceTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        getTitleView().setText(title);
    }

    public final void setLeftIcon(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
        lightenImageRequestBuilderLoad.into(getLeftIconView());
        lightenImageRequestBuilderLoad.display();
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ui.v.CourseServiceEntranceView", "com_bytedance_ies_ugc_aweme_classroom_ui_view_CourseServiceEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setNumberText(Integer num) {
        String string;
        if (num != null && !new IntRange(Integer.MIN_VALUE, 0).contains(num.intValue())) {
            if (new IntRange(1, 999).contains(num.intValue())) {
                string = num.toString();
            } else {
                string = "999+";
            }
        } else {
            string = null;
        }
        getNumberView().setText(string);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C844350Wxa(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0692, this, true);
        setOrientation(0);
        setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080fe0));
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 188));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, BuildConfig.VERSION_CODE));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 189));
    }
}
