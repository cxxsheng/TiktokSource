package com.bytedance.android.livesdk.common;

import X.C0XNL;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CoHostAnchorPauseTipsView extends FrameLayout {
    public Map<Integer, View> a;
    public boolean b;

    public final boolean isFullState() {
        return this.b;
    }

    public final AnchorPauseTipsView getPauseView() {
        return (AnchorPauseTipsView) LIZ(R.id.s5t);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoHostAnchorPauseTipsView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d421a, this);
    }

    public final View LIZ(int i) {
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.com.CoHostAnchorPauseTipsView", "com_bytedance_android_livesdk_common_CoHostAnchorPauseTipsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setGameMode(boolean z, IImageModel iImageModel) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        if (z) {
            UtilityKotlinExtentionsKt.LJJIFFI(LIZ(R.id.iz1), true);
            UtilityKotlinExtentionsKt.LJJIFFI(LIZ(R.id.s5t), false);
            ImageLoader.LJIIIZ((HSImageView) LIZ(R.id.jqu), iImageModel, new LiveBlurProcessor(5, 1.0f, null));
            ImageUtil.LJIIL((ImageView) LIZ(R.id.jq1), iImageModel);
            return;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(LIZ(R.id.iz1), false);
        UtilityKotlinExtentionsKt.LJJIFFI(LIZ(R.id.s5t), true);
    }
}
