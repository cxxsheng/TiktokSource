package com.bytedance.android.livesdk.chatroom.replay.player.seekbar;

import X.AbstractC1711206gF;
import X.C06Y0;
import X.C06YB;
import X.C06YM;
import X.C1621630sBy;
import X.C1669806Yz;
import X.C1678306aw;
import X.C1702906eu;
import X.C1704406f9;
import X.C1704906fE;
import X.C1718006hL;
import X.C1719606hb;
import X.C1720006hf;
import X.C847640X6x;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1669606Yx;
import X.InterfaceC1702406ep;
import X.InterfaceC1717506hG;
import X.InterfaceC1717806hJ;
import X.InterfaceC1718806hT;
import X.InterfaceC1828206z7;
import X.ViewTreeObserverOnGlobalLayoutListenerC1719406hZ;
import Y.AUListenerS189S0100000_1;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayProgressBarHelper;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplaySeekBar;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayVerticalProgressBarWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayInteractionFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.PlayerProgressBarSkin;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ShowExperienceInfo;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ReplayVerticalProgressBarWidget extends LiveRecyclableWidget implements InterfaceC1717506hG {
    public TextView a;
    public ReplaySeekBar c;
    public ReplayDataContext h;
    public IReplayInnerProgressService i;
    public C06YM j;
    public C1718006hL k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f6320m;
    public AnimatorSet n;
    public ReplayProgressBarHelper o;
    public ReplayProgressBarHelper p;
    public int q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f6321t;
    public float u;
    public float v;
    public float w;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 158));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 159));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 156));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 157));
    public CompositeDisposable g = new CompositeDisposable();
    public final ViewTreeObserverOnGlobalLayoutListenerC1719406hZ x = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.06hZ
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            final ReplayVerticalProgressBarWidget replayVerticalProgressBarWidget = this.a;
            final ReplaySeekBar replaySeekBarLg = replayVerticalProgressBarWidget.Lg();
            TimonTransmit.android_view_View_post(replaySeekBarLg, new Runnable() { // from class: X.06hV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams;
                    int marginStart;
                    int marginEnd;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    ViewGroup.MarginLayoutParams marginLayoutParams2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(replayVerticalProgressBarWidget.Lg(), new int[2]);
                    replayVerticalProgressBarWidget.f6321t = r1.Lg().getPaddingLeft();
                    replayVerticalProgressBarWidget.u = r2.Lg().getMeasuredWidth() - replayVerticalProgressBarWidget.Lg().getPaddingRight();
                    ReplayVerticalProgressBarWidget replayVerticalProgressBarWidget2 = replayVerticalProgressBarWidget;
                    replayVerticalProgressBarWidget2.v = -r6[0];
                    replayVerticalProgressBarWidget2.w = replayVerticalProgressBarWidget2.Kg() - r6[0];
                    ReplaySeekBar replaySeekBar = replayVerticalProgressBarWidget.c;
                    ViewGroup.LayoutParams layoutParams2 = null;
                    if (replaySeekBar != null) {
                        layoutParams = replaySeekBar.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginStart = marginLayoutParams2.getMarginStart();
                    } else {
                        marginStart = 0;
                    }
                    ReplaySeekBar replaySeekBar2 = replayVerticalProgressBarWidget.c;
                    if (replaySeekBar2 != null) {
                        layoutParams2 = replaySeekBar2.getLayoutParams();
                    }
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginEnd = marginLayoutParams.getMarginEnd();
                    } else {
                        marginEnd = 0;
                    }
                    ReplayVerticalProgressBarWidget replayVerticalProgressBarWidget3 = replayVerticalProgressBarWidget;
                    replayVerticalProgressBarWidget3.r = (-r6[0]) + marginStart;
                    replayVerticalProgressBarWidget3.s = (replayVerticalProgressBarWidget3.Kg() - r6[0]) - marginEnd;
                    replaySeekBarLg.setUseCustomCoordinate(true);
                    ReplaySeekBar replaySeekBar3 = replaySeekBarLg;
                    ReplayVerticalProgressBarWidget replayVerticalProgressBarWidget4 = replayVerticalProgressBarWidget;
                    float f = replayVerticalProgressBarWidget4.f6321t;
                    float f2 = replayVerticalProgressBarWidget4.u;
                    replaySeekBar3.getClass();
                    float f3 = replaySeekBar3.T;
                    replaySeekBar3.N = f + f3;
                    replaySeekBar3.f6317O = f2 - f3;
                    replaySeekBar3.setNeedDrawWave(false);
                    replaySeekBarLg.LJIIL(C1621630sBy.LIZJ(5.0f), C1621630sBy.LIZJ(20.0f));
                    replaySeekBarLg.setSlideStyleDiff(true);
                    replaySeekBarLg.setSlideLeft(replayVerticalProgressBarWidget.v);
                    replaySeekBarLg.setSlideRight(replayVerticalProgressBarWidget.w);
                }
            });
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4106;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1717506hG
    public final void O7() {
        th(false);
    }

    static {
        UtilityKotlinExtentionsKt.LIZJ(7);
        UtilityKotlinExtentionsKt.LIZIZ(2.5f);
    }

    public final View Jg() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final ReplaySeekBar Lg() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ReplaySeekBar) value;
    }

    public final int Kg() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
            return C847640X6x.LIZLLL();
        }
        return C847640X6x.LIZJ();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl1;
        super.onResume();
        if (!this.l) {
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = this.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (interfaceC1702406epBl1 = replayDataContextLIZIZ.bl1()) != null) {
                interfaceC1702406epBl1.LIZ(new ALambdaS887S0100000_3(this, 341));
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.g.dispose();
        this.g.clear();
        this.k = null;
        ReplayProgressBarHelper replayProgressBarHelper = this.o;
        if (replayProgressBarHelper != null) {
            replayProgressBarHelper.LJI();
        }
        ReplayProgressBarHelper replayProgressBarHelper2 = this.p;
        if (replayProgressBarHelper2 != null) {
            replayProgressBarHelper2.LJI();
        }
        ViewTreeObserver viewTreeObserver = Lg().getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.x);
        }
    }

    @Override // X.InterfaceC1717506hG
    public final void L7(long j) {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null && viewGroup.getAlpha() > 0.0f) {
            String strLIZ = C1719606hb.LIZ(j);
            TextView textView = this.a;
            if (textView != null) {
                textView.setText(strLIZ);
            }
        }
    }

    @Override // X.InterfaceC1717506hG
    public final void y6(long j) {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setText(C1719606hb.LIZ(j));
    }

    public final void th(boolean z) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        ReplaySeekBar replaySeekBar;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        if (z) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(Jg());
            TextView textView = this.a;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(textView);
            }
            C1718006hL c1718006hL = this.k;
            if (c1718006hL != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c1718006hL.w.LIZ(c1718006hL, C1718006hL.F[19])) != null) {
                interfaceC1162304Zu2.setValue(Boolean.TRUE);
            }
            ReplaySeekBar replaySeekBar2 = this.c;
            if (replaySeekBar2 != null && replaySeekBar2.getVisibility() == 0 && (replaySeekBar = this.c) != null) {
                replaySeekBar.setAlpha(0.8f);
                return;
            }
            return;
        }
        UtilityKotlinExtentionsKt.LJIIIZ(Jg());
        TextView textView2 = this.a;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJIIIZ(textView2);
        }
        ReplaySeekBar replaySeekBar3 = this.c;
        if (replaySeekBar3 != null && replaySeekBar3.getVisibility() == 0) {
            int i = this.q;
            if (i == Integer.MAX_VALUE) {
                this.q = 0;
            } else {
                this.q = i + 1;
            }
            final int i2 = this.q;
            ReplaySeekBar replaySeekBar4 = this.c;
            if (replaySeekBar4 != null) {
                TimonTransmit.android_view_View_postDelayed(replaySeekBar4, new Runnable() { // from class: X.06hW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Float fValueOf;
                        ReplaySeekBar replaySeekBar5;
                        ReplaySeekBar replaySeekBar6;
                        ObjectAnimator objectAnimatorOfFloat;
                        ObjectAnimator duration;
                        int i3 = i2;
                        ReplayVerticalProgressBarWidget replayVerticalProgressBarWidget = this;
                        if (i3 == replayVerticalProgressBarWidget.q) {
                            ReplaySeekBar replaySeekBar7 = replayVerticalProgressBarWidget.c;
                            if (replaySeekBar7 != null) {
                                fValueOf = Float.valueOf(replaySeekBar7.getAlpha());
                            } else {
                                fValueOf = null;
                            }
                            if (Intrinsics.areEqual(fValueOf, 1.0f) && (replaySeekBar5 = this.c) != null && replaySeekBar5.getVisibility() == 0) {
                                ReplayVerticalProgressBarWidget replayVerticalProgressBarWidget2 = this;
                                C1718006hL c1718006hL2 = replayVerticalProgressBarWidget2.k;
                                if ((c1718006hL2 != null && c1718006hL2.j) || (replaySeekBar6 = replayVerticalProgressBarWidget2.c) == null || (objectAnimatorOfFloat = ObjectAnimator.ofFloat(replaySeekBar6, "alpha", 0.8f, 0.5f)) == null || (duration = objectAnimatorOfFloat.setDuration(200L)) == null) {
                                    return;
                                }
                                duration.start();
                            }
                        }
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }
        }
        C1718006hL c1718006hL2 = this.k;
        if (c1718006hL2 == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c1718006hL2.w.LIZ(c1718006hL2, C1718006hL.F[19])) == null) {
            return;
        }
        interfaceC1162304Zu.setValue(Boolean.FALSE);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Integer numValueOf;
        Object obj;
        ReplaySeekBar replaySeekBar;
        C06YM c06ymProvideVSPlayerViewControlService;
        C1718006hL c1718006hLProvideContext;
        boolean z;
        int iLIZJ;
        Boolean value;
        TextView textView;
        C06YB c06ybProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        C06YB c06ybProvideContext2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl12;
        InterfaceC1162704Zy<Episode> episode;
        Episode value2;
        ShowExperienceInfo showExperienceInfo;
        PlayerProgressBarSkin playerProgressBarSkin;
        List<String> urls;
        String str;
        List<String> urls2;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to Load, dataCenter:");
        DataCenter dataCenter = this.dataCenter;
        TextView textView2 = null;
        if (dataCenter != null) {
            numValueOf = Integer.valueOf(dataCenter.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.d("VSVerticalProgressBarWidget", StringBuilderCache.release(sb));
        this.o = new ReplayProgressBarHelper(Lg(), this.dataCenter, this.context, true, this);
        if (objArr != null) {
            obj = objArr[0];
        } else {
            obj = null;
        }
        if (obj instanceof ReplaySeekBar) {
            replaySeekBar = (ReplaySeekBar) obj;
        } else {
            replaySeekBar = null;
        }
        this.c = replaySeekBar;
        if (replaySeekBar != null) {
            this.p = new ReplayProgressBarHelper(replaySeekBar, this.dataCenter, this.context, true, this);
        }
        this.i = C1704906fE.LJ().provideVSProgressService(this.dataCenter);
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null) {
            c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter);
        } else {
            c06ymProvideVSPlayerViewControlService = null;
        }
        this.j = c06ymProvideVSPlayerViewControlService;
        this.l = false;
        IReplayInnerProgressService iReplayInnerProgressService = this.i;
        if (iReplayInnerProgressService != null) {
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            c1718006hLProvideContext = iReplayInnerProgressService.provideContext(dataCenter2);
        } else {
            c1718006hLProvideContext = null;
        }
        this.k = c1718006hLProvideContext;
        this.g = new CompositeDisposable();
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter3 = this.dataCenter;
        c1704406f9.getClass();
        this.h = C1704406f9.LIZIZ(dataCenter3);
        ReplaySeekBar replaySeekBarLg = Lg();
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null && !DataCenterExtensionsKt.LIZLLL(dataCenter4, true)) {
            z = true;
        } else {
            z = false;
        }
        replaySeekBarLg.setMIsFullScreen(z);
        ViewTreeObserver viewTreeObserver = Lg().getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.x);
        }
        ReplaySeekBar replaySeekBar2 = this.c;
        if (replaySeekBar2 != null) {
            replaySeekBar2.setNeedDrawWave(false);
            replaySeekBar2.setSlideStyleDiff(true);
            replaySeekBar2.LJIIL(C1621630sBy.LIZJ(5.0f), C1621630sBy.LIZJ(20.0f));
        }
        ReplaySeekBar replaySeekBarLg2 = Lg();
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1720006hf.class);
        if (abstractC1711206gFLIZ.LJII()) {
            iLIZJ = C1621630sBy.LIZJ(8.0f);
        } else if (abstractC1711206gFLIZ.LJIIIZ()) {
            iLIZJ = C1621630sBy.LIZJ(6.0f);
        } else {
            iLIZJ = C1621630sBy.LIZJ(5.0f);
        }
        ReplaySeekBar.LJIILIIL(replaySeekBarLg2, iLIZJ);
        ReplayDataContext replayDataContext = this.h;
        if (replayDataContext != null && (episode = replayDataContext.getEpisode()) != null && (value2 = episode.getValue()) != null && (showExperienceInfo = value2.showExperienceInfo) != null && (playerProgressBarSkin = showExperienceInfo.playerProgressBarSkin) != null) {
            if (!TextUtils.isEmpty(playerProgressBarSkin.barColor)) {
                Lg().setProgressColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(playerProgressBarSkin.barColor));
                Lg().setProgressEndColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(playerProgressBarSkin.barColor));
            }
            IImageModel iImageModel = playerProgressBarSkin.sliderDynamicIcon;
            if (iImageModel != null && (urls2 = iImageModel.getUrls()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls2)) != null) {
                Lg().setProgressWebpUrl(str2);
            }
            IImageModel iImageModel2 = playerProgressBarSkin.sliderStaticIcon;
            if (iImageModel2 != null && (urls = iImageModel2.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) != null) {
                ImageLoader.LJIJ(str, new BaseBitmapDataSubscriber() { // from class: X.06zD
                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    }

                    @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                    public final void onNewResultImpl(Bitmap bitmap) {
                        Bitmap bitmapCopy;
                        if (bitmap != null && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_4444, false)) != null) {
                            this.LIZ.Lg().setThumbBitmap(bitmapCopy);
                        }
                    }
                });
            }
        }
        ReplaySeekBar replaySeekBarLg3 = Lg();
        final ReplayProgressBarHelper replayProgressBarHelper = this.o;
        replaySeekBarLg3.setOnSSSeekBarChangeListener(new InterfaceC1828206z7() { // from class: X.06hB
            @Override // X.InterfaceC1828206z7
            public final void LLLIIII() {
            }

            @Override // X.InterfaceC1828206z7
            public final void LIZLLL(ReplaySeekBar seekBar) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                ReplayProgressBarHelper replayProgressBarHelper2 = replayProgressBarHelper;
                if (replayProgressBarHelper2 != null) {
                    replayProgressBarHelper2.LJFF();
                }
            }

            @Override // X.InterfaceC1828206z7
            public final void LJ(ReplaySeekBar seekBar) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                ReplayProgressBarHelper replayProgressBarHelper2 = replayProgressBarHelper;
                if (replayProgressBarHelper2 != null) {
                    replayProgressBarHelper2.LJ(true);
                }
            }

            @Override // X.InterfaceC1828206z7
            public final void LJFF(ReplaySeekBar seekBar) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                ReplayProgressBarHelper replayProgressBarHelper2 = replayProgressBarHelper;
                if (replayProgressBarHelper2 != null) {
                    replayProgressBarHelper2.LIZLLL(true);
                }
            }

            @Override // X.InterfaceC1828206z7
            public final void LIZIZ(ReplaySeekBar seekBar, C1827406yz vsSeekBarMark) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                Intrinsics.checkNotNullParameter(vsSeekBarMark, "vsSeekBarMark");
                ReplayProgressBarHelper replayProgressBarHelper2 = this.o;
                if (replayProgressBarHelper2 != null) {
                    replayProgressBarHelper2.LIZ(vsSeekBarMark);
                }
            }

            @Override // X.InterfaceC1828206z7
            public final void LIZ(ReplaySeekBar seekBar, boolean z2, C1827406yz c1827406yz) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                ReplayProgressBarHelper replayProgressBarHelper2 = replayProgressBarHelper;
                if (replayProgressBarHelper2 != null) {
                    replayProgressBarHelper2.LIZIZ(seekBar, z2, c1827406yz);
                }
            }

            @Override // X.InterfaceC1828206z7
            public final void LIZJ(ReplaySeekBar seekBar, float f, boolean z2, float f2) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                ReplayProgressBarHelper replayProgressBarHelper2 = replayProgressBarHelper;
                if (replayProgressBarHelper2 != null && replayProgressBarHelper2.LIZJ(f, f2, z2) && z2) {
                    this.th(true);
                }
            }
        });
        ReplayInteractionFragmentScope replayInteractionFragmentScope = C1702906eu.LIZ;
        if (replayInteractionFragmentScope != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1718806hT interfaceC1718806hT = (InterfaceC1718806hT) ScopeManager.LJFF(replayInteractionFragmentScope, InterfaceC1718806hT.class);
            if (interfaceC1718806hT != null) {
                interfaceC1718806hT.LIZ(new ALambdaS834S0100000_3(this, 155));
            }
        }
        ReplaySeekBar replaySeekBar3 = this.c;
        if (replaySeekBar3 != null) {
            final ReplayProgressBarHelper replayProgressBarHelper2 = this.p;
            replaySeekBar3.setOnSSSeekBarChangeListener(new InterfaceC1828206z7() { // from class: X.06hB
                @Override // X.InterfaceC1828206z7
                public final void LLLIIII() {
                }

                @Override // X.InterfaceC1828206z7
                public final void LIZLLL(ReplaySeekBar seekBar) {
                    Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                    ReplayProgressBarHelper replayProgressBarHelper22 = replayProgressBarHelper2;
                    if (replayProgressBarHelper22 != null) {
                        replayProgressBarHelper22.LJFF();
                    }
                }

                @Override // X.InterfaceC1828206z7
                public final void LJ(ReplaySeekBar seekBar) {
                    Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                    ReplayProgressBarHelper replayProgressBarHelper22 = replayProgressBarHelper2;
                    if (replayProgressBarHelper22 != null) {
                        replayProgressBarHelper22.LJ(true);
                    }
                }

                @Override // X.InterfaceC1828206z7
                public final void LJFF(ReplaySeekBar seekBar) {
                    Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                    ReplayProgressBarHelper replayProgressBarHelper22 = replayProgressBarHelper2;
                    if (replayProgressBarHelper22 != null) {
                        replayProgressBarHelper22.LIZLLL(true);
                    }
                }

                @Override // X.InterfaceC1828206z7
                public final void LIZIZ(ReplaySeekBar seekBar, C1827406yz vsSeekBarMark) {
                    Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                    Intrinsics.checkNotNullParameter(vsSeekBarMark, "vsSeekBarMark");
                    ReplayProgressBarHelper replayProgressBarHelper22 = this.o;
                    if (replayProgressBarHelper22 != null) {
                        replayProgressBarHelper22.LIZ(vsSeekBarMark);
                    }
                }

                @Override // X.InterfaceC1828206z7
                public final void LIZ(ReplaySeekBar seekBar, boolean z2, C1827406yz c1827406yz) {
                    Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                    ReplayProgressBarHelper replayProgressBarHelper22 = replayProgressBarHelper2;
                    if (replayProgressBarHelper22 != null) {
                        replayProgressBarHelper22.LIZIZ(seekBar, z2, c1827406yz);
                    }
                }

                @Override // X.InterfaceC1828206z7
                public final void LIZJ(ReplaySeekBar seekBar, float f, boolean z2, float f2) {
                    Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                    ReplayProgressBarHelper replayProgressBarHelper22 = replayProgressBarHelper2;
                    if (replayProgressBarHelper22 != null && replayProgressBarHelper22.LIZJ(f, f2, z2) && z2) {
                        this.th(true);
                    }
                }
            });
        }
        ReplayProgressBarHelper replayProgressBarHelper3 = this.o;
        if (replayProgressBarHelper3 != null) {
            replayProgressBarHelper3.LJIIJ = true;
            replayProgressBarHelper3.LJIIIZ = new InterfaceC1717806hJ() { // from class: X.06ha
                @Override // X.InterfaceC1717806hJ
                public final void LIZ() {
                    C06YM c06ym;
                    ReplaySeekBar replaySeekBar4 = this.LIZ.c;
                    if ((replaySeekBar4 != null && replaySeekBar4.getVisibility() == 0) || (c06ym = this.LIZ.j) == null) {
                        return;
                    }
                    c06ym.setVisibilityStatus(false);
                }

                @Override // X.InterfaceC1717806hJ
                public final void LIZIZ() {
                    C06YM c06ym;
                    ReplaySeekBar replaySeekBar4 = this.LIZ.c;
                    if ((replaySeekBar4 != null && replaySeekBar4.getVisibility() == 0) || (c06ym = this.LIZ.j) == null) {
                        return;
                    }
                    c06ym.setVisibilityStatus(true);
                }
            };
        }
        C06YM c06ym = this.j;
        if (c06ym != null && (c06ybProvideContext2 = c06ym.provideContext()) != null && (interfaceC1162204ZtCl12 = c06ybProvideContext2.cl1()) != null) {
            value = interfaceC1162204ZtCl12.getValue();
        } else {
            value = null;
        }
        this.f6320m = value;
        if (!Intrinsics.areEqual(value, Boolean.FALSE)) {
            ReplaySeekBar replaySeekBar4 = this.c;
            if (replaySeekBar4 != null) {
                UtilityKotlinExtentionsKt.LJII(replaySeekBar4);
            }
        } else {
            ReplaySeekBar replaySeekBar5 = this.c;
            if (replaySeekBar5 != null) {
                UtilityKotlinExtentionsKt.LJIIIZ(replaySeekBar5);
            }
        }
        C06YM c06ym2 = this.j;
        if (c06ym2 != null && (c06ybProvideContext = c06ym2.provideContext()) != null && (interfaceC1162204ZtCl1 = c06ybProvideContext.cl1()) != null) {
            DataContextExtensionKt.LIZ(interfaceC1162204ZtCl1, new ALambdaS887S0100000_3(this, 340));
        }
        Object value3 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((View) value3).setVisibility(0);
        AbstractC1711206gF abstractC1711206gFLIZ2 = ReplayRoomFragmentScopeUtil.LIZ(C1720006hf.class);
        View view = this.contentView;
        Object value4 = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        View view2 = (View) value4;
        abstractC1711206gFLIZ2.getClass();
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sx2);
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._46k_res_0x7f0ac9ce);
        } else {
            textView = null;
        }
        if (abstractC1711206gFLIZ2.LJII()) {
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJII(view2);
            }
            if (textView2 != null) {
                UtilityKotlinExtentionsKt.LJII(textView2);
            }
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIIIZ(textView);
            }
        } else {
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIIIZ(view2);
            }
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJII(textView);
            }
            if (textView2 != null) {
                UtilityKotlinExtentionsKt.LJIIIZ(textView2);
            }
            textView = textView2;
        }
        this.a = textView;
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null && DataCenterExtensionsKt.LIZLLL(dataCenter5, true)) {
            C1669806Yz.LJ(Jg(), 0);
        } else {
            View viewJg = Jg();
            C06Y0.LIZ(this.dataCenter).getClass();
            C1669806Yz.LJ(viewJg, (int) UtilityKotlinExtentionsKt.LIZIZ(12.0f));
        }
        this.contentView.setVisibility(0);
    }

    public static ValueAnimator Ig(Function1 function1, float f, float f2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(function1, 37));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    @Override // X.InterfaceC1717506hG
    public final void Df(long j, long j2, ReplaySeekBar progressBar) {
        boolean z;
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null && viewGroup.getAlpha() > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        ReplaySeekBar.LJIIJJI(progressBar, j, j2, false, z, 16);
    }
}
