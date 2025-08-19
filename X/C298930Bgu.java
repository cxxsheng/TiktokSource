package X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ui.GradientTextView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bgu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C298930Bgu extends FrameLayout {
    public Map<Integer, View> a;
    public final VolumeAnimUtils b;
    public IImageModel c;
    public String d;
    public Boolean e;
    public ImageButton f;

    public final IImageModel getAvatarThumb() {
        return this.c;
    }

    public final Boolean getMute() {
        return this.e;
    }

    public final ImageButton getMuteBtn() {
        return this.f;
    }

    public final String getNickName() {
        return this.d;
    }

    public final void setMuteBtn(ImageButton imageButton) {
        this.f = imageButton;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.lin.w.ScreenLiveLinkView", "com_bytedance_android_live_broadcast_bgbroadcast_game_link_widget_ScreenLiveLinkView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAvatarThumb(IImageModel iImageModel) {
        this.c = iImageModel;
        if (iImageModel == null) {
            ((DraweeView) LIZ(R.id._08__res_0x7f0ab105)).setImageDrawable(null);
            ((SimpleDraweeView) LIZ(R.id._086_res_0x7f0ab0fe)).setImageResource(R.drawable.__res_0x7f086941);
        } else {
            ImageLoader.LJIIIZ((HSImageView) LIZ(R.id._08__res_0x7f0ab105), iImageModel, new IterativeBoxBlurPostProcessor(2, 15));
            LiveImageUtils.LJIJJLI((ImageView) LIZ(R.id._086_res_0x7f0ab0fe), iImageModel, R.drawable.__res_0x7f086941);
        }
    }

    public final void setMute(Boolean bool) {
        this.e = bool;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            LIZ(R.id._0_p_res_0x7f0ab1b5).setBackgroundResource(R.drawable.__res_0x7f086986);
        } else {
            LIZ(R.id._0_p_res_0x7f0ab1b5).setBackgroundResource(R.drawable.__res_0x7f086987);
        }
    }

    public final void setNickName(String str) {
        this.d = str;
        if (TextUtils.isEmpty(str)) {
            ((TextView) LIZ(R.id._1a1_res_0x7f0ab1e9)).setText("");
        } else {
            ((TextView) LIZ(R.id._1a1_res_0x7f0ab1e9)).setText(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C298930Bgu(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.e = Boolean.FALSE;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d383a, this);
        this.b = new VolumeAnimUtils((HSImageView) LIZ(R.id._1go_res_0x7f0ab2cc));
        ((GradientTextView) LIZ(R.id._0_q_res_0x7f0ab1b6)).setLinearGradientCreator(new InterfaceC10938049l() { // from class: X.04An
            @Override // X.InterfaceC10938049l
            public final LinearGradient LIZ(int i, int i2) {
                return new LinearGradient(0.0f, 0.0f, i, i2, ArraysKt___ArraysKt.toIntArray(new Integer[]{Integer.valueOf(Color.rgb(255, 23, 100)), Integer.valueOf(Color.rgb(255, 46, NitaOptAB.OPEN_ALL)), Integer.valueOf(Color.rgb(255, 85, 174))}), ArraysKt___ArraysKt.toFloatArray(new Float[]{Float.valueOf(0.0f), Float.valueOf(0.5583f), Float.valueOf(1.0f)}), Shader.TileMode.CLAMP);
            }
        });
        this.f = (ImageButton) LIZ(R.id._0_p_res_0x7f0ab1b5);
    }
}
