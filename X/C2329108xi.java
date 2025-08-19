package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.above.guide.LandscapeGuidePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08xi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2329108xi {
    public final /* synthetic */ LandscapeGuidePresenter LIZ;

    public C2329108xi(LandscapeGuidePresenter landscapeGuidePresenter) {
        this.LIZ = landscapeGuidePresenter;
    }

    public final void LIZ(final InterfaceC2312308v0 view, final RunnableC2328308xa showAction) {
        Integer numValueOf;
        Aweme aweme;
        Video video;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(showAction, "showAction");
        LandscapeGuidePresenter landscapeGuidePresenter = this.LIZ;
        Boolean value = landscapeGuidePresenter.LLJLLL().B.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            C2330508xw c2330508xwLLJLLL = landscapeGuidePresenter.LLJLLL();
            if (!Intrinsics.areEqual(c2330508xwLLJLLL.E.getValue(), bool) && !Intrinsics.areEqual(c2330508xwLLJLLL.F.getValue(), bool) && !Intrinsics.areEqual(c2330508xwLLJLLL.G.getValue(), bool) && !landscapeGuidePresenter.LLJZIJLIL().Yk1() && !landscapeGuidePresenter.LLJZ().Bl1() && !Intrinsics.areEqual(landscapeGuidePresenter.LLJLLL().u.getValue(), bool) && !Intrinsics.areEqual(landscapeGuidePresenter.LLJLLL().v.getValue(), bool)) {
                LandscapeFeedItem landscapeFeedItemLLFZ = landscapeGuidePresenter.LLFZ();
                if (landscapeFeedItemLLFZ != null && (aweme = landscapeFeedItemLLFZ.getAweme()) != null && (video = aweme.getVideo()) != null) {
                    numValueOf = Integer.valueOf(video.getDuration());
                } else {
                    numValueOf = null;
                }
                Integer value2 = landscapeGuidePresenter.LLJZIJLIL().b.getValue();
                if (numValueOf != null && numValueOf.intValue() > 0 && value2 != null && value2.intValue() > 0) {
                    if (numValueOf.intValue() - (value2.intValue() % numValueOf.intValue()) < 5000) {
                        return;
                    }
                }
                if (view instanceof InterfaceC2329608xn) {
                    InterfaceC2329608xn interfaceC2329608xn = (InterfaceC2329608xn) view;
                    if (interfaceC2329608xn.LJ() == 0) {
                        if (this.LIZ.LLLILZJ()) {
                            final LandscapeGuidePresenter landscapeGuidePresenter2 = this.LIZ;
                            landscapeGuidePresenter2.LLLIZZ(interfaceC2329608xn, new Runnable() { // from class: X.08xg
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    landscapeGuidePresenter2.LLJZIJLIL().o3.setValue(view);
                                    showAction.run();
                                }
                            });
                            return;
                        }
                        return;
                    }
                    if (this.LIZ.LLLILZJ()) {
                        return;
                    }
                    final LandscapeGuidePresenter landscapeGuidePresenter3 = this.LIZ;
                    landscapeGuidePresenter3.LLLIZZ(interfaceC2329608xn, new Runnable() { // from class: X.08xh
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            landscapeGuidePresenter3.LLJZIJLIL().o3.setValue(view);
                            showAction.run();
                        }
                    });
                    return;
                }
                if (view instanceof InterfaceC2330308xu) {
                    if (this.LIZ.LLLILZJ()) {
                        return;
                    }
                    this.LIZ.LLJZIJLIL().o3.setValue(view);
                    final LandscapeGuidePresenter landscapeGuidePresenter4 = this.LIZ;
                    InterfaceC2330308xu interfaceC2330308xu = (InterfaceC2330308xu) view;
                    if (landscapeGuidePresenter4.y != null) {
                        landscapeGuidePresenter4.getQuery().visible();
                        SmartImageView smartImageView = landscapeGuidePresenter4.y;
                        if (smartImageView != null) {
                            smartImageView.setVisibility(0);
                        }
                        landscapeGuidePresenter4.LLLIL().removeAllListeners();
                        TimonTransmit.android_animation_Animator_addListener(landscapeGuidePresenter4.LLLIL(), new AnimatorListenerAdapter() { // from class: X.08xt
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                landscapeGuidePresenter4.LLLILZ();
                            }
                        });
                        interfaceC2330308xu.LIZJ();
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0814d1);
                        lightenImageRequestBuilderLoad.LJJ = true;
                        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                        lightenImageRequestBuilderLoad.into(landscapeGuidePresenter4.y);
                        lightenImageRequestBuilderLoad.callerId("landscape_guide");
                        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0zFZ
                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onFailed(Uri uri, View view2, Throwable th) {
                                landscapeGuidePresenter4.LLLIL().start();
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                                if (!(animatable instanceof AnimatedDrawable2)) {
                                    return;
                                }
                                AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                                animatedDrawable2.setAnimationBackend(new AnimationBackendDelegate<AnimationBackend>(animatedDrawable2.getAnimationBackend()) { // from class: X.0zFW
                                    public final int LIZ = 3;

                                    @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
                                    public final int getLoopCount() {
                                        return this.LIZ;
                                    }
                                });
                                animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
                                final LandscapeGuidePresenter landscapeGuidePresenter5 = landscapeGuidePresenter4;
                                animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0zFa
                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                        super.onAnimationStop(animatedDrawable22);
                                        landscapeGuidePresenter5.LLLIL().start();
                                    }
                                });
                                animatedDrawable2.start();
                            }
                        });
                        DuxTextView duxTextView = landscapeGuidePresenter4.z;
                        if (duxTextView != null) {
                            duxTextView.setVisibility(0);
                        }
                        AhaUtil.Companion.getClass();
                        String strLJFF = C817760Vvn.LJFF(interfaceC2330308xu.LIZ());
                        DuxTextView duxTextView2 = landscapeGuidePresenter4.z;
                        if (duxTextView2 != null) {
                            duxTextView2.setText(strLJFF);
                        }
                        DuxTextView duxTextView3 = landscapeGuidePresenter4.z;
                        if (duxTextView3 != null) {
                            duxTextView3.setContentDescription(strLJFF);
                        }
                        landscapeGuidePresenter4.LLLIILIL().removeAllListeners();
                        landscapeGuidePresenter4.LLLIILIL().start();
                    }
                    showAction.run();
                    return;
                }
                if (!(view instanceof InterfaceC2312508v2) || !this.LIZ.LLLILZJ()) {
                    return;
                }
                this.LIZ.LLJZIJLIL().o3.setValue(view);
                showAction.run();
            }
        }
    }
}
