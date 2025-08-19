package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sticker.music.MusicMarqueeView;
import com.ss.android.ugc.aweme.sticker.music.MusicPlayingAnimationView;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Whw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834650Whw extends FrameLayout implements InterfaceC2264108nE {
    public final FrameLayout a;
    public final SmartImageView b;
    public final MusicMarqueeView c;
    public final TextView d;
    public final MusicPlayingAnimationView e;

    @Override // X.InterfaceC2264108nE
    public int getStyleType() {
        return 2;
    }

    @Override // X.InterfaceC2264108nE
    public final void pauseAnimation() {
        this.c.LIZ();
        MusicPlayingAnimationView musicPlayingAnimationView = this.e;
        if (!musicPlayingAnimationView.i.isPaused()) {
            musicPlayingAnimationView.i.pause();
            musicPlayingAnimationView.j.pause();
            musicPlayingAnimationView.k.pause();
        }
    }

    @Override // X.InterfaceC2264108nE
    public final void resumeAnimation() {
        this.c.LIZIZ();
        MusicPlayingAnimationView musicPlayingAnimationView = this.e;
        if (musicPlayingAnimationView.i.isPaused()) {
            musicPlayingAnimationView.i.resume();
            musicPlayingAnimationView.j.resume();
            musicPlayingAnimationView.k.resume();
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
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.mu.MusicInterestStickerViewV2", "com_ss_android_ugc_aweme_sticker_music_MusicInterestStickerViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C834650Whw(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1d79, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.m_n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.rtd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (MusicMarqueeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.rp2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.rtx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (MusicPlayingAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    @Override // X.InterfaceC2264108nE
    public void setMusic(C836090WkG model) {
        String str;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(model, "model");
        UrlModel urlModel = model.LIZJ;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
            str = urlList.get(0);
        } else {
            str = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
        lightenImageRequestBuilderLoad.into(this.b);
        lightenImageRequestBuilderLoad.display();
        this.d.setText(model.LJ);
        final MusicMarqueeView musicMarqueeView = this.c;
        musicMarqueeView.setText(model.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(musicMarqueeView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Wht
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(musicMarqueeView.getViewTreeObserver(), this);
                if (musicMarqueeView.getMeasuredWidth() < musicMarqueeView.getCurTextLength()) {
                    musicMarqueeView.LIZJ();
                } else {
                    musicMarqueeView.LIZLLL();
                }
            }
        });
        this.c.LIZJ();
        MusicPlayingAnimationView musicPlayingAnimationView = this.e;
        musicPlayingAnimationView.i.start();
        musicPlayingAnimationView.j.start();
        musicPlayingAnimationView.k.start();
    }
}
