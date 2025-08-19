package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.transition.Transition;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.core.app.ActivityCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.18hp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21397818hp implements InterfaceC1330510kcQ {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public C1107704Eu LJFF;
    public final MutableLiveData<Object> LJ = new MutableLiveData<>();
    public int LJI = 82;

    @Override // X.InterfaceC1330510kcQ
    public final int LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1330510kcQ
    public final MutableLiveData<Object> LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC1330510kcQ
    public final boolean onBackPressed() {
        if (!this.LIZJ || this.LIZLLL != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1330510kcQ
    public final void LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Transition sharedElementEnterTransition = activity.getWindow().getSharedElementEnterTransition();
        if (sharedElementEnterTransition != null) {
            sharedElementEnterTransition.addListener(new C21398118hs() { // from class: X.18hq
                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionStart(Transition transition) {
                }

                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionEnd(Transition transition) {
                    Animatable animatable;
                    int frameCount;
                    AnimatedDrawable2 animatedDrawable2;
                    DraweeController controller;
                    AnimatedDrawable2 animatedDrawable22;
                    DraweeController controller2;
                    DraweeController controller3;
                    Animatable animatable2;
                    Animatable animatable3 = null;
                    this.LIZ.LJ.setValue(null);
                    C1107704Eu c1107704Eu = this.LIZ.LJFF;
                    if (c1107704Eu != null && (controller3 = c1107704Eu.getController()) != null && (animatable2 = controller3.getAnimatable()) != null) {
                        animatable2.start();
                    }
                    C1107704Eu c1107704Eu2 = this.LIZ.LJFF;
                    if (c1107704Eu2 != null && (controller2 = c1107704Eu2.getController()) != null) {
                        animatable = controller2.getAnimatable();
                    } else {
                        animatable = null;
                    }
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable22 = (AnimatedDrawable2) animatable) != null) {
                        frameCount = animatedDrawable22.getFrameCount();
                    } else {
                        frameCount = 0;
                    }
                    C21397818hp c21397818hp = this.LIZ;
                    if (c21397818hp.LJI < frameCount) {
                        C1107704Eu c1107704Eu3 = c21397818hp.LJFF;
                        if (c1107704Eu3 != null && (controller = c1107704Eu3.getController()) != null) {
                            animatable3 = controller.getAnimatable();
                        }
                        if ((animatable3 instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable3) != null) {
                            animatedDrawable2.jumpToFrame(this.LIZ.LJI);
                        }
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1330510kcQ
    public final void onPause(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.LIZJ && this.LIZLLL == 1) {
            this.LIZIZ = true;
            ActivityCompat.startPostponedEnterTransition(activity);
            C1107704Eu c1107704Eu = this.LJFF;
            if (c1107704Eu != null) {
                c1107704Eu.setVisibility(8);
            }
        }
    }

    @Override // X.InterfaceC1330510kcQ
    public final void onResume(Activity activity) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        C1107704Eu c1107704Eu;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View rootView;
        ViewParent parent;
        Field field;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.LIZJ && this.LIZIZ && (c1107704Eu = this.LJFF) != null) {
            c1107704Eu.setVisibility(8);
            c1107704Eu.setLockVisibility(true);
            try {
                Window window = activity.getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (rootView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView()) != null && (parent = rootView.getParent()) != null) {
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl"), new Object[]{"mPausedForTransition"});
                    if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Field) && (field = (Field) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke) != null) {
                        field.setAccessible(true);
                        field.set(parent, Boolean.FALSE);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.tur2.adf12", "sepau1fotra6", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.LIZIZ = false;
        }
    }

    @Override // X.InterfaceC1330510kcQ
    public final C1107704Eu LIZJ(final Activity activity, Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(context, "context");
        if (intent != null) {
            this.LIZLLL = intent.getIntExtra("feed_turnarounds", 0);
            String stringExtra = intent.getStringExtra("feed_turnarounds_path");
            if (this.LIZLLL == 1) {
                String stringExtra2 = intent.getStringExtra("aweme_id");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath());
                sb.append(stringExtra);
                sb.append(stringExtra2);
                File file = new File(StringBuilderCache.release(sb));
                if (!file.exists()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
                    sb2.append(stringExtra);
                    sb2.append(stringExtra2);
                    file = new File(StringBuilderCache.release(sb2));
                }
                if (file.exists()) {
                    final C1107704Eu c1107704Eu = new C1107704Eu(context);
                    c1107704Eu.setVisibility(8);
                    this.LJI = intent.getIntExtra("feed_turnarounds_frame", 82);
                    ViewCompat.setTransitionName(c1107704Eu, "feed_turnarounds");
                    activity.postponeEnterTransition();
                    TimonTransmit.android_view_View_postDelayed(c1107704Eu, new Runnable() { // from class: X.18hr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ActivityCompat.startPostponedEnterTransition(activity);
                        }
                    }, 1000L);
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.fromFile(file));
                    final int i = this.LJI;
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.18hi
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFailure(String str, Throwable th) {
                            ActivityCompat.startPostponedEnterTransition(activity);
                        }

                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                            AnimatedDrawable2 animatedDrawable2;
                            long frameDurationMs;
                            final C21397818hp c21397818hp = this.LIZ;
                            final Activity activity2 = activity;
                            final View view = c1107704Eu;
                            int i2 = i;
                            c21397818hp.getClass();
                            final Ref.LongRef longRef = new Ref.LongRef();
                            if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                                AnimatedDrawable2 animatedDrawable22 = (AnimatedDrawable2) animatable;
                                if (animatedDrawable22.getFrameCount() > i2) {
                                    animatedDrawable2.jumpToFrame(i2 - 1);
                                }
                                int frameCount = animatedDrawable22.getFrameCount();
                                for (int i3 = i2 - 1; i3 < frameCount; i3++) {
                                    long j = longRef.element;
                                    AnimationBackend animationBackend = animatedDrawable2.getAnimationBackend();
                                    if (animationBackend != null) {
                                        frameDurationMs = animationBackend.getFrameDurationMs(i3);
                                    } else {
                                        frameDurationMs = 0;
                                    }
                                    longRef.element = j + frameDurationMs;
                                }
                                animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
                                animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.18hj
                                    public int a = -1;

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable23) {
                                        view.setVisibility(8);
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable23) {
                                        this.a = -1;
                                        final View view2 = view;
                                        Runnable runnable = new Runnable() { // from class: X.0lBe
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                view2.setVisibility(8);
                                            }
                                        };
                                        long j2 = longRef.element;
                                        long j3 = 2000;
                                        if (j2 > 2000) {
                                            j3 = CameraPositionSearchWaitTime.DEFAULT + j2;
                                        }
                                        TimonTransmit.android_view_View_postDelayed(view2, runnable, j3);
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable23, int i4) {
                                        C21397818hp c21397818hp2 = c21397818hp;
                                        Activity activity3 = activity2;
                                        if (!c21397818hp2.LIZ) {
                                            c21397818hp2.LIZ = true;
                                            ActivityCompat.startPostponedEnterTransition(activity3);
                                        }
                                        if (this.a > i4) {
                                            if (animatedDrawable23 != null) {
                                                animatedDrawable23.stop();
                                            }
                                            view.setVisibility(8);
                                        }
                                        this.a = i4;
                                    }
                                });
                            }
                        }
                    });
                    c1107704Eu.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    c1107704Eu.setVisibility(0);
                    this.LIZLLL = 1;
                    this.LJFF = c1107704Eu;
                    this.LIZJ = true;
                    return c1107704Eu;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
