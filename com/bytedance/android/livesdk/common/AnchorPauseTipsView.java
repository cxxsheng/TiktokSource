package com.bytedance.android.livesdk.common;

import X.C0C67;
import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AnchorPauseTipsView extends ConstraintLayout {
    public Map<Integer, View> a;
    public HSImageView b;
    public boolean c;
    public int d;

    public int getLayoutResource() {
        return R.layout.__res_0x7f0d37b1;
    }

    public final HSImageView getWebpAnimView() {
        return this.b;
    }

    private final int getLeaveViewRadiusPx() {
        int i = this.d;
        if (i <= 0) {
            return getMeasuredWidth() / 2;
        }
        return i;
    }

    public final void E1() {
        D1(R.id.vz6).setVisibility(8);
        D1(R.id.d_0_res_0x7f0a2066).setVisibility(8);
    }

    public final void setWebpAnimView(HSImageView hSImageView) {
        Intrinsics.checkNotNullParameter(hSImageView, "<set-?>");
        this.b = hSImageView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorPauseTipsView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.com.AnchorPauseTipsView", "com_bytedance_android_livesdk_common_AnchorPauseTipsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void showTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        D1(R.id.vz6).setVisibility(0);
        D1(R.id.d_0_res_0x7f0a2066).setVisibility(8);
        ((TextView) D1(R.id.vz6)).setText(title);
    }

    public final void showTitleAndContent(boolean z) {
        String strLJJIII;
        D1(R.id.vz6).setVisibility(0);
        D1(R.id.d_0_res_0x7f0a2066).setVisibility(0);
        if (z) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1ba);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1f8);
        }
        ((TextView) D1(R.id.vz6)).setText(strLJJIII);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        StackTraceElement[] stackTrace;
        super.setVisibility(i);
        if (i != 0 || (stackTrace = ThreadMethodProxy.currentThread().getStackTrace()) == null) {
            return;
        }
        int length = stackTrace.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                if (Intrinsics.areEqual(stackTrace[i2].getMethodName(), "setVisibility")) {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = 0;
                break;
            }
        }
        int i3 = i2 + 8;
        while (i3 >= stackTrace.length) {
            i3--;
        }
        if (i3 >= 0 && i3 < stackTrace.length && i2 >= 0 && i2 < stackTrace.length) {
            StringBuilder sb = new StringBuilder("anchor pause: ");
            if (i2 <= i3) {
                while (i3 >= 0 && i3 < stackTrace.length) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(stackTrace[i3].getFileName());
                    sb2.append('.');
                    sb2.append(stackTrace[i3].getMethodName());
                    sb.append(StringBuilderCache.release(sb2));
                    if (i3 != i2) {
                        sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    }
                    if (i3 != i2) {
                        i3--;
                    }
                }
                return;
            }
            String string = sb.toString();
            if (string != null) {
                ALogger.d("AnchorPauseTipsView", string);
            }
        }
    }

    public final void updateIconSize(int i, int i2) {
        UIUtils.updateLayout(this.b, i, i2);
    }

    public final void updateNeedRadiusAdjust(boolean z, int i) {
        this.c = z;
        this.d = i;
        requestLayout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorPauseTipsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        super.onMeasure(i, i2);
        if (this.c) {
            final float leaveViewRadiusPx = getLeaveViewRadiusPx();
            setOutlineProvider(new ViewOutlineProvider(leaveViewRadiusPx) { // from class: X.07Y8
                public final float LIZ;

                {
                    this.LIZ = leaveViewRadiusPx;
                }

                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(new Rect(view.getPaddingLeft(), view.getPaddingTop(), view.getWidth() - view.getPaddingRight(), view.getHeight() - view.getPaddingBottom()), this.LIZ);
                }
            });
            setClipToOutline(true);
        }
    }

    public void H1(float f, int i, boolean z) {
        this.b.setActualImageResource(i);
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), f);
        this.b.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        if (z) {
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7F000000"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorPauseTipsView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayoutResource(), this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.amq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(new SettingKey<C0C67>() { // from class: X.0Q6h
            {
                new C0C67();
                new C0C67();
            }
        }.getValue().LIZIZ);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        this.b.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        setClipToPadding(false);
    }

    public static /* synthetic */ void updateNeedRadiusAdjust$default(AnchorPauseTipsView anchorPauseTipsView, boolean z, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            anchorPauseTipsView.updateNeedRadiusAdjust(z, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateNeedRadiusAdjust");
    }
}
