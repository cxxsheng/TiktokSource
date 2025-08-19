package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.effect.view.EffectLivePreviewActivityProxy;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.utility.SimpleOnGestureListenerProxy;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nhy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449270nhy extends SimpleOnGestureListenerProxy {
    public final C639440Ovr a;
    public final EffectLivePreviewActivityProxy b;
    public final PreviewWidgetContext c;
    public final TextView d;
    public final View e;
    public final InterfaceC1449370ni8 f;
    public AnimationSet g;
    public AnimationSet h;

    @Override // com.bytedance.android.live.utility.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return this.a.fe(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        PreviewWidgetContext previewWidgetContext = this.c;
        if (previewWidgetContext != null) {
            int iIntValue = 1 - previewWidgetContext.cl1().getValue().intValue();
            this.c.cl1().setValue(Integer.valueOf(iIntValue));
            LivePluginProperties.KEY_LIVE_CAMERA_TYPE.LIZJ(Integer.valueOf(iIntValue));
        }
        return true;
    }

    public final void LIZJ(String str) {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl12;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        map.put("request_page", "live_start");
        PreviewWidgetContext previewWidgetContext = this.c;
        LiveMode value2 = null;
        if (previewWidgetContext != null && (interfaceC1162204ZtGl12 = previewWidgetContext.gl1()) != null) {
            value = interfaceC1162204ZtGl12.getValue();
        } else {
            value = null;
        }
        map.put("live_type", C1444670naY.LIZJ(value));
        map.put("draw_direction", str);
        PreviewWidgetContext previewWidgetContext2 = this.c;
        if (previewWidgetContext2 != null && (interfaceC1162204ZtGl1 = previewWidgetContext2.gl1()) != null) {
            value2 = interfaceC1162204ZtGl1.getValue();
        }
        map.put("enter_from", C1445270nbW.LIZIZ(value2));
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        if (currentUserIdStr == null) {
            currentUserIdStr = "";
        }
        map.put("anchor_id", currentUserIdStr);
        iLiveLoggerLIZLLL.sendLog("livesdk_takepage_draw", map, new Object[0]);
    }

    public final AnimationSet LIZ(boolean z) {
        int width;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int iLJJI = C1621630sBy.LJJI();
        TextView textView = this.d;
        if (textView != null) {
            width = textView.getWidth();
        } else {
            width = 0;
        }
        int i = (iLJJI - width) / 2;
        AnimationSet animationSet = new AnimationSet(false);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setInterpolator(new LinearOutSlowInInterpolator());
        alphaAnimation.setDuration(300L);
        if (z) {
            f = -i;
        } else {
            f = i;
        }
        float f6 = -50.0f;
        if (z) {
            f2 = -50.0f;
        } else {
            f2 = 50.0f;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(f, f2, 0.0f, 0.0f);
        translateAnimation.setInterpolator(new LinearOutSlowInInterpolator());
        translateAnimation.setDuration(300L);
        if (z) {
            f3 = -50.0f;
            f4 = 50.0f;
        } else {
            f3 = 50.0f;
            f4 = -50.0f;
        }
        TranslateAnimation translateAnimation2 = new TranslateAnimation(f3, f4, 0.0f, 0.0f);
        translateAnimation2.setInterpolator(new LinearInterpolator());
        translateAnimation2.setStartOffset(300L);
        translateAnimation2.setDuration(200L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setStartOffset(500L);
        alphaAnimation2.setInterpolator(new FastOutSlowInInterpolator());
        alphaAnimation2.setDuration(300L);
        if (z) {
            f6 = 50.0f;
            f5 = i;
        } else {
            f5 = -i;
        }
        TranslateAnimation translateAnimation3 = new TranslateAnimation(f6, f5, 0.0f, 0.0f);
        translateAnimation3.setStartOffset(500L);
        translateAnimation3.setInterpolator(new FastOutSlowInInterpolator());
        translateAnimation3.setDuration(300L);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(translateAnimation2);
        animationSet.addAnimation(alphaAnimation2);
        animationSet.addAnimation(translateAnimation3);
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.0nhz
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view = this.a.e;
                if (view != null) {
                    view.setVisibility(4);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view = this.a.e;
                if (view != null) {
                    view.setVisibility(0);
                }
            }
        });
        return animationSet;
    }

    public static boolean LIZIZ(MotionEvent motionEvent, MotionEvent motionEvent2) {
        if (Math.abs(motionEvent2.getX() - motionEvent.getX()) > Math.abs(motionEvent2.getY() - motionEvent.getY())) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.utility.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (motionEvent != null && !LIZIZ(motionEvent, e2)) {
            return this.a.onScroll(motionEvent, e2, f, f2);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (r2 == com.bytedance.android.livesdkapi.depend.model.live.LiveMode.MEDIA) goto L22;
     */
    @Override // com.bytedance.android.live.utility.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onFling(android.view.MotionEvent r8, android.view.MotionEvent r9, float r10, float r11) {
        /*
            r7 = this;
            java.lang.String r0 = "e2"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r4 = 0
            if (r8 == 0) goto Le2
            boolean r0 = LIZIZ(r8, r9)
            if (r0 == 0) goto Le2
            float r6 = r9.getX()
            float r0 = r8.getX()
            float r6 = r6 - r0
            java.util.List<java.lang.String> r0 = com.bytedance.android.live.effect.api.LiveEffectContext.LJII
            com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type r5 = com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type.DEFAULT
            com.bytedance.android.live.effect.api.LiveEffectContext r0 = X.C1435400nLb.LIZ(r5)
            com.bytedance.android.live.effect.api.ILiveEffectComposerManager r1 = r0.LIZ()
            java.lang.String r0 = X.C1431860nFt.LIZ
            int r0 = r1.LLZL(r0)
            r1 = 1
            if (r0 > 0) goto L5b
            r0 = 1
        L2d:
            r3 = 0
            if (r0 != 0) goto L5d
            X.0nPh r0 = X.C1437940nPh.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L40
            int r0 = r0.intValue()
            if (r0 == 0) goto L52
        L40:
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r7.c
            if (r0 == 0) goto L59
            X.04Zt r0 = r0.gl1()
            if (r0 == 0) goto L59
            java.lang.Object r2 = r0.getValue()
        L4e:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.MEDIA
            if (r2 != r0) goto L5d
        L52:
            r0 = 2131858907(0x7f1195db, float:1.9351615E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            return r4
        L59:
            r2 = r3
            goto L4e
        L5b:
            r0 = 0
            goto L2d
        L5d:
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            java.lang.String r2 = "live_take_page"
            if (r0 <= 0) goto L93
            java.lang.String r0 = "left"
            r7.LIZJ(r0)
            X.0nPh r0 = X.C1437940nPh.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L79
            int r0 = r0.intValue()
            if (r0 == 0) goto Lc2
        L79:
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r7.c
            if (r0 == 0) goto L87
            X.04Zt r0 = r0.gl1()
            if (r0 == 0) goto L87
            java.lang.Object r3 = r0.getValue()
        L87:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.MEDIA
            if (r3 == r0) goto Lc2
            X.0ni8 r0 = r7.f
            if (r0 == 0) goto L92
            r0.LIZ(r1)
        L92:
            return r1
        L93:
            java.lang.String r0 = "right"
            r7.LIZJ(r0)
            X.0nPh r0 = X.C1437940nPh.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto La8
            int r0 = r0.intValue()
            if (r0 == 0) goto Ld2
        La8:
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r7.c
            if (r0 == 0) goto Lb6
            X.04Zt r0 = r0.gl1()
            if (r0 == 0) goto Lb6
            java.lang.Object r3 = r0.getValue()
        Lb6:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.MEDIA
            if (r3 == r0) goto Ld2
            X.0ni8 r0 = r7.f
            if (r0 == 0) goto L92
            r0.LIZ(r4)
            return r1
        Lc2:
            com.bytedance.android.live.effect.api.LiveEffectContext r0 = X.C1435400nLb.LIZ(r5)
            X.0nIE r0 = r0.LIZIZ()
            com.bytedance.android.live.effect.beauty.filter.LiveComposerFilterHelper r0 = r0.LJI()
            r0.LIZJ(r2)
            return r1
        Ld2:
            com.bytedance.android.live.effect.api.LiveEffectContext r0 = X.C1435400nLb.LIZ(r5)
            X.0nIE r0 = r0.LIZIZ()
            com.bytedance.android.live.effect.beauty.filter.LiveComposerFilterHelper r0 = r0.LJI()
            r0.LIZIZ(r2)
            return r1
        Le2:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1449270nhy.onFling(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    public C1449270nhy(C639440Ovr previewFocusContext, EffectLivePreviewActivityProxy effectLivePreviewActivityProxy, PreviewWidgetContext previewWidgetContext, TextView textView, View view, InterfaceC1449370ni8 interfaceC1449370ni8) {
        Intrinsics.checkNotNullParameter(previewFocusContext, "previewFocusContext");
        this.a = previewFocusContext;
        this.b = effectLivePreviewActivityProxy;
        this.c = previewWidgetContext;
        this.d = textView;
        this.e = view;
        this.f = interfaceC1449370ni8;
    }
}
