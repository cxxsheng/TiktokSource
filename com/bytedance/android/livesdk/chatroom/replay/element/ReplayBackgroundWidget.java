package com.bytedance.android.livesdk.chatroom.replay.element;

import X.AbstractC1711206gF;
import X.C071I;
import X.C1700906ea;
import X.C1704406f9;
import X.C1810106wC;
import X.C1810206wD;
import X.C1833306zw;
import X.C21248617yr;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1810006wB;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.metrics.ReplayUILatch;
import com.bytedance.android.livesdk.chatroom.vs_base.metrics.ReplayUIMetrics;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayStatusBarUIState;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ReplayBackgroundWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public final C071I a;
    public Episode b;
    public CompositeDisposable c;
    public boolean d;
    public ObjectAnimator e;
    public ObjectAnimator f;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d410a;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        CompositeDisposable compositeDisposable = this.c;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public final HSImageView Ig() {
        View view = this.contentView;
        if (view != null) {
            return (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v1d);
        }
        return null;
    }

    public ReplayBackgroundWidget(C071I session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.a = session;
        this.c = new CompositeDisposable();
    }

    public final void Lg(String str) {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("episode is ");
        Episode episode = this.b;
        if (episode != null) {
            lValueOf = Long.valueOf(episode.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", ");
        sb.append(str);
        ALogger.i("back", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        IImageModel iImageModel;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNl1;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        uh(newConfig);
        Episode episode = this.b;
        if (episode != null) {
            iImageModel = episode.background;
        } else {
            iImageModel = null;
        }
        Jg(iImageModel);
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtNl1 = replayDataContextLIZIZ.nl1()) != null) {
            interfaceC1162204ZtNl1.setValue(Boolean.FALSE);
        }
    }

    public final void uh(Configuration configuration) {
        boolean z;
        if (configuration == null) {
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            ReplayStatusBarUIState replayStatusBarUIState = (ReplayStatusBarUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayStatusBarUIState.class);
            Context context = this.context;
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            replayStatusBarUIState.LJIIZILJ(context, dataCenter, replayStatusBarUIState.LJ());
            return;
        }
        ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
        ReplayStatusBarUIState replayStatusBarUIState2 = (ReplayStatusBarUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayStatusBarUIState.class);
        Context context2 = this.context;
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        if (configuration.orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        replayStatusBarUIState2.LJIIZILJ(context2, dataCenter2, z);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162704Zy<Episode> episode;
        this.c = new CompositeDisposable();
        Episode value = null;
        uh(null);
        this.a.LJIIIZ.LJIIZILJ.observe(this, new AObjectS143S0100000_3(this, 37));
        this.a.LJIIIZ.LJIIIIZZ.observe(this, new AObjectS143S0100000_3(this, 38));
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (episode = replayDataContextLIZIZ.getEpisode()) != null) {
            value = episode.getValue();
        }
        this.b = value;
        IImageModel iImageModel = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
        iImageModel.setUrls(this.a.LJIILIIL);
        Jg(iImageModel);
        this.dataCenter.observe("live_render_view_params", this);
        this.dataCenter.observe("multi_selected_tab_id", this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        IImageModel iImageModel;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -1882223254) {
                if (iHashCode == -1025270493 && key.equals("multi_selected_tab_id")) {
                    Long l = (Long) this.dataCenter.get("multi_selected_tab_id", (String) (-1L));
                    if (l != null && l.longValue() == 5) {
                        final HSImageView hSImageViewIg = Ig();
                        ObjectAnimator objectAnimator = this.f;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        if ((hSImageViewIg != null && hSImageViewIg.getVisibility() == 0) || !this.d) {
                            return;
                        }
                        ObjectAnimator duration = ObjectAnimator.ofFloat(hSImageViewIg, "alpha", 0.0f, 1.0f).setDuration(300L);
                        this.e = duration;
                        if (duration != null) {
                            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.06aH
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    View view = hSImageViewIg;
                                    if (view != null) {
                                        UtilityKotlinExtentionsKt.LJIIIZ(view);
                                    }
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    View view = hSImageViewIg;
                                    if (view != null) {
                                        UtilityKotlinExtentionsKt.LJIIIZ(view);
                                    }
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    View view = hSImageViewIg;
                                    if (view != null) {
                                        view.setAlpha(0.0f);
                                    }
                                    View view2 = hSImageViewIg;
                                    if (view2 != null) {
                                        UtilityKotlinExtentionsKt.LJIIIZ(view2);
                                    }
                                }
                            });
                        }
                        ObjectAnimator objectAnimator2 = this.e;
                        if (objectAnimator2 == null) {
                            return;
                        }
                        objectAnimator2.start();
                        return;
                    }
                    final HSImageView hSImageViewIg2 = Ig();
                    ObjectAnimator objectAnimator3 = this.e;
                    if (objectAnimator3 != null) {
                        objectAnimator3.cancel();
                    }
                    if (hSImageViewIg2 != null && hSImageViewIg2.getVisibility() == 8) {
                        return;
                    }
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(hSImageViewIg2, "alpha", 1.0f, 0.0f).setDuration(300L);
                    this.f = duration2;
                    if (duration2 != null) {
                        TimonTransmit.android_animation_Animator_addListener(duration2, new AnimatorListenerAdapter() { // from class: X.06wA
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                View view = hSImageViewIg2;
                                if (view != null) {
                                    UtilityKotlinExtentionsKt.LJII(view);
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                View view = hSImageViewIg2;
                                if (view != null) {
                                    UtilityKotlinExtentionsKt.LJII(view);
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                View view = hSImageViewIg2;
                                if (view != null) {
                                    UtilityKotlinExtentionsKt.LJIIIZ(view);
                                }
                            }
                        });
                    }
                    ObjectAnimator objectAnimator4 = this.f;
                    if (objectAnimator4 == null) {
                        return;
                    }
                    objectAnimator4.start();
                    return;
                }
                return;
            }
            if (!key.equals("live_render_view_params")) {
                return;
            }
            Episode episode = this.b;
            if (episode != null) {
                iImageModel = episode.background;
            } else {
                iImageModel = null;
            }
            Jg(iImageModel);
        }
    }

    public final void Jg(IImageModel iImageModel) {
        boolean z;
        IBaseUser owner;
        IImageModel avatarThumb;
        IImageModel avatarThumb2;
        IBaseUser owner2;
        List<String> urls;
        Bitmap bitmapLIZJ;
        EpisodeBasicInfo episodeBasicInfo;
        MultiTab replaysTabs;
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        WeakReference<View> weakReference = C1833306zw.LIZ;
        if (weakReference == null || !Intrinsics.areEqual(weakReference, contentView)) {
            C1833306zw.LIZ = new WeakReference<>(contentView);
        }
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.video_background);
        Episode episode = this.b;
        if (episode != null && (episodeBasicInfo = episode.episodeBasicInfo) != null && (replaysTabs = episodeBasicInfo.getReplaysTabs()) != null && replaysTabs.getDisableBackground() == 1) {
            this.d = false;
            HSImageView hSImageViewIg = Ig();
            if (hSImageViewIg != null) {
                hSImageViewIg.setBackgroundResource(R.color.__res_0x7f062215);
            }
        } else {
            this.d = true;
            if (iImageModel != null && iImageModel.isValid()) {
                HSImageView hSImageViewIg2 = Ig();
                if (hSImageViewIg2 != null) {
                    hSImageViewIg2.setBackgroundResource(R.color.__res_0x7f062212);
                }
            } else {
                HSImageView hSImageViewIg3 = Ig();
                if (hSImageViewIg3 != null) {
                    hSImageViewIg3.setBackgroundResource(R.color.__res_0x7f062213);
                }
            }
        }
        HSImageView hSImageViewIg4 = Ig();
        if (hSImageViewIg4 != null) {
            hSImageViewIg4.setVisibility(0);
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1810106wC.class);
        if (abstractC1711206gFLIZ.LJIIIZ() && !abstractC1711206gFLIZ.LJIIL()) {
            if (iImageModel != null && iImageModel.isValid()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                VSApplicationScope scope = VSScopeUtil.INSTANCE.getScope();
                ScopeManager.LIZ.getClass();
                InterfaceC1810006wB interfaceC1810006wB = (InterfaceC1810006wB) ScopeManager.LJFF(scope, InterfaceC1810006wB.class);
                if (interfaceC1810006wB != null && (bitmapLIZJ = interfaceC1810006wB.LIZJ(Long.valueOf(this.a.LIZIZ))) != null && !bitmapLIZJ.isRecycled()) {
                    th(hSImageView, bitmapLIZJ);
                    Lg("show prepared background");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start show episode background: ");
                if (iImageModel != null) {
                    urls = iImageModel.getUrls();
                } else {
                    urls = null;
                }
                sb.append(urls);
                Lg(StringBuilderCache.release(sb));
                this.c.add(LiveImageUtils.loadFirstAvailableImageBitmap(iImageModel, 0, 0, true, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS226S0300000_3(this, hSImageView, iImageModel, 7), 151)));
                return;
            }
            Episode episode2 = this.b;
            if (episode2 == null || (owner = episode2.getOwner()) == null || (avatarThumb = owner.getAvatarThumb()) == null || !avatarThumb.isValid()) {
                return;
            }
            float screenWidth = UIUtils.getScreenWidth(this.a.LIZ) / UIUtils.getScreenHeight(this.a.LIZ);
            Episode episode3 = this.b;
            if (episode3 != null && (owner2 = episode3.getOwner()) != null) {
                avatarThumb2 = owner2.getAvatarThumb();
            } else {
                avatarThumb2 = null;
            }
            this.c.add(LiveImageUtils.loadFirstAvailableImageBitmap(avatarThumb2, 0, 0, true, new LiveBlurProcessor(2, screenWidth, null)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, hSImageView, 41), 151)));
            return;
        }
        hSImageView.setImageResource(R.color.__res_0x7f06220f);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        C1833306zw.LIZIZ(dataCenter);
    }

    public final void th(HSImageView hSImageView, Bitmap bitmap) {
        int i;
        InterfaceC1162304Zu interfaceC1162304Zu;
        if (hSImageView == null) {
            return;
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            GenericDraweeHierarchy hierarchy = hSImageView.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FOCUS_CROP);
                hierarchy.setActualImageFocusPoint(new PointF(0.5f, 0.0f));
                hierarchy.setImage(new BitmapDrawable(bitmap), 1.0f, true);
            } else {
                hierarchy = null;
            }
            hSImageView.setHierarchy(hierarchy);
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = this.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.s.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[17])) != null) {
                interfaceC1162304Zu.setValue(bitmap);
            }
            hSImageView.setBackground(null);
            ReplayUILatch.MAIN_UI.countDown(new C1700906ea(ReplayUIMetrics.BACK_GROUND, System.currentTimeMillis()), this.dataCenter);
            return;
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (ReplayRoomFragmentScopeUtil.LIZ(C1810206wD.class).LJIIL()) {
            i = R.color.__res_0x7f06220f;
        } else {
            i = R.color.__res_0x7f062211;
        }
        hSImageView.setImageResource(i);
        hSImageView.setBackground(null);
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        C1833306zw.LIZIZ(dataCenter2);
    }

    public final void Kg(HSImageView hSImageView, Bitmap bitmap, IImageModel iImageModel) {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        List<String> urls = null;
        if (ReplayRoomFragmentScopeUtil.LIZ(C1810206wD.class).LJIIIZ()) {
            th(hSImageView, bitmap);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finish show episode background: ");
            if (iImageModel != null) {
                urls = iImageModel.getUrls();
            }
            sb.append(urls);
            Lg(StringBuilderCache.release(sb));
        } else {
            hSImageView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("landscape screen, show black background: ");
            if (iImageModel != null) {
                urls = iImageModel.getUrls();
            }
            sb2.append(urls);
            Lg(StringBuilderCache.release(sb2));
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        C1833306zw.LIZIZ(dataCenter);
    }
}
