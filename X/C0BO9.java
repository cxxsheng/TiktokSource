package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BO9, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BO9 extends AppCompatTextView {
    public int a;
    public int b;

    public final int getCheckPos() {
        return this.b;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.gallery2.op.GalleryTitleItemView", "com_bytedance_android_ec_core_gallery2_opt_GalleryTitleItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCheckPos(int i) {
        this.b = i;
        int i2 = this.a;
        if (i == i2) {
            ExtensionsKt.visible(this);
            setTextColor(-1);
            return;
        }
        if (i > 0 && i2 > 0) {
            ExtensionsKt.visible(this);
        } else {
            setVisibility(4);
        }
        ECColorUtils.INSTANCE.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ("#9B9DA9");
        if (numLIZIZ == null) {
            return;
        }
        setTextColor(numLIZIZ.intValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BO9(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        setTextSize(14.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-2, -2));
        setGravity(19);
        setMaxWidth(DimensUtilKt.getDp(180));
        ECColorUtils.INSTANCE.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ("#9B9DA9");
        if (numLIZIZ != null) {
            setTextColor(numLIZIZ.intValue());
        }
        setLineSpacing(DimensUtilKt.getDp(3), 1.0f);
    }
}
