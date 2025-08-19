package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xgb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C859300Xgb extends FrameLayout {
    public int a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    private final ViewGroup getContainer() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    private final DuxButton getNotionButton() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxButton) value;
    }

    private final DuxImageView getNotionImg() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxImageView) value;
    }

    private final DuxTextView getNotionSubText() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final DuxTextView getNotionText() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public final void setImg(int i) {
        getNotionImg().setImageResource(i);
    }

    public final void setSubTitle(String subtitle) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        getNotionSubText().setText(subtitle);
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        getNotionText().setText(title);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.v.HotSearchFallbackView", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_view_HotSearchFallbackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setGray(boolean z) {
        int i;
        if (z) {
            int i2 = this.a;
            if (i2 != 1) {
                if (i2 != 2) {
                    i = R.color.BGPrimary;
                } else {
                    i = R.drawable.__res_0x7f08254b;
                }
            } else {
                i = R.drawable.__res_0x7f08254c;
            }
            getContainer().setBackground(AppCompatResources.getDrawable(getContext(), i));
        }
    }

    public final void setHeadBackground(int i) {
        int i2;
        this.a = i;
        if (i != 1) {
            if (i != 2) {
                i2 = R.color.BGPrimary;
            } else {
                i2 = R.drawable.__res_0x7f08254a;
            }
        } else {
            i2 = R.drawable.__res_0x7f08254d;
        }
        getContainer().setBackground(AppCompatResources.getDrawable(getContext(), i2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C859300Xgb(Context context) throws Throwable {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1614, this, true);
        ViewUtils.LJIILIIL(this, 8);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 476));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 478));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 480));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 479));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 477));
    }

    public final void LIZ(String text, View.OnClickListener buttonClickListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(buttonClickListener, "buttonClickListener");
        getNotionButton().setVisibility(0);
        getNotionButton().setText(text);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getNotionButton(), buttonClickListener);
    }
}
