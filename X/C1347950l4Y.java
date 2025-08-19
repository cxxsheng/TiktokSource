package X;

import Y.ACListenerS65S0100000_28;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.MusicCoverLeakExp;
import com.ss.android.ugc.aweme.feed.ui.musiccover.MusicCoverView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l4Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347950l4Y {
    public static boolean LJJI;
    public static int LJJIFFI;
    public final MusicCoverView LIZ;
    public final View LIZIZ;
    public final FeedPlayerContext LIZJ;
    public final FeedItemFragmentVM LIZLLL;
    public final View.OnClickListener LJ;
    public String LJFF;
    public boolean LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public Bitmap LJIJ;
    public float LJIJI;
    public float LJIJJ;
    public float LJIJJLI;
    public final ViewTreeObserverOnGlobalLayoutListenerC1348000l4d LJIL;
    public final C1348280l55 LJJ;

    public final boolean LJFF() {
        if (LJJI && LJJIFFI == hashCode()) {
            return true;
        }
        return false;
    }

    public final void LJII() {
        ViewTreeObserver viewTreeObserver;
        MusicCoverView musicCoverView = this.LIZ;
        if (musicCoverView != null && (viewTreeObserver = musicCoverView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.LJIL);
        }
    }

    public final View LIZJ() {
        ViewParent parent;
        ViewParent parent2;
        MusicCoverView musicCoverView = this.LIZ;
        if (musicCoverView != null && (parent2 = musicCoverView.getParent()) != null) {
            parent = parent2.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof View)) {
            return null;
        }
        return (View) parent;
    }

    public final int LJ() {
        Long lValueOf;
        int i;
        ISimPlayer iSimPlayerLJIIJJI;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        IPlayer.VideoInfo videoInfo;
        FeedPlayerContext feedPlayerContext = this.LIZJ;
        if (feedPlayerContext != null && (iSimPlayerLJIIJJI = feedPlayerContext.LJIIJJI()) != null && (videoInfoProvider = iSimPlayerLJIIJJI.getVideoInfoProvider()) != null && (videoInfo = videoInfoProvider.getVideoInfo()) != null) {
            lValueOf = Long.valueOf(videoInfo.LJIIJ);
            if (lValueOf != null && lValueOf.longValue() > 30) {
                i = 1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("    getRotateSpeedFromFps, current video fps = ");
            sb.append(lValueOf);
            sb.append(", choose speed = ");
            sb.append(i);
            LJI(StringBuilderCache.release(sb));
            return i;
        }
        lValueOf = null;
        i = 2;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("    getRotateSpeedFromFps, current video fps = ");
        sb2.append(lValueOf);
        sb2.append(", choose speed = ");
        sb2.append(i);
        LJI(StringBuilderCache.release(sb2));
        return i;
    }

    public final void LJIIJ() {
        MutableLiveData<Triple<Integer, Integer, Integer>> mutableLiveData;
        Pair pairLIZLLL = LIZLLL(LIZJ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("    updateCoverHoleLocation, hole location = (");
        sb.append(((Number) pairLIZLLL.getFirst()).intValue());
        sb.append(", ");
        sb.append(((Number) pairLIZLLL.getSecond()).intValue());
        sb.append(')');
        LJI(StringBuilderCache.release(sb));
        FeedItemFragmentVM feedItemFragmentVM = this.LIZLLL;
        if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.X6) != null) {
            mutableLiveData.setValue(new Triple<>(pairLIZLLL.getFirst(), pairLIZLLL.getSecond(), Integer.valueOf(this.LJIIL)));
        }
    }

    public static void LJI(String str) {
        CrashlyticsWrapper.log(3, "GLPlateAnimation", str);
    }

    public static Pair LIZLLL(View view) {
        int[] iArr = new int[2];
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        return new Pair(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
    }

    public final int LJIIIIZZ(Bitmap bitmap) {
        Set<String> linkedHashSet;
        QLiveData<Set<String>> qLiveData;
        if (MuteModeService.LIZIZ.LIZIZ()) {
            LJI("    sendRotatePlatAnimationCommand, in mute mode, return");
            return -1;
        }
        FeedItemFragmentVM feedItemFragmentVM = this.LIZLLL;
        if (feedItemFragmentVM == null || (qLiveData = feedItemFragmentVM.U4) == null || (linkedHashSet = qLiveData.getValue()) == null) {
            linkedHashSet = new LinkedHashSet<>();
        }
        if (linkedHashSet.contains("listen_video")) {
            LJI("    sendRotatePlatAnimationCommand, ListenAweme is showing, return");
            return -2;
        }
        if (bitmap == null) {
            LJI("    sendRotatePlatAnimationCommand, bitmap is null, return");
            return -3;
        }
        if (!this.LJI) {
            LJI("    sendRotatePlatAnimationCommand, unselected, not necessray, return");
            return -4;
        }
        if (this.LIZIZ != null && this.LIZ != null) {
            FeedPlayerContext feedPlayerContext = this.LIZJ;
            if (feedPlayerContext != null && Intrinsics.areEqual(feedPlayerContext.LIZLLL(C20071013Yj.e), Boolean.TRUE)) {
                if (LJFF()) {
                    LJI("    sendRotatePlatAnimationCommand, already in animation, return");
                    return -8;
                }
                if (this.LJII) {
                    LJI("    sendRotatePlatAnimationCommand, already send start animation, return");
                    return -9;
                }
                if (!this.LJIILLIIL) {
                    LJI("     sendRotatePlatAnimationCommand,  not current page, return");
                    return -11;
                }
                if (this.LJIILL) {
                    LJI("     sendRotatePlatAnimationCommand,  in clean mode, return");
                    this.LJIIZILJ = true;
                    return -12;
                }
                return LIZIZ(bitmap);
            }
            LJI("    sendRotatePlatAnimationCommand, texture render is not open, return;");
            return -6;
        }
        LJI("    sendRotatePlatAnimationCommand, videoview or coverview is null, return");
        return -5;
    }

    public final void LIZ(String str) {
        boolean z;
        View view;
        MusicCoverView musicCoverView;
        if (LJFF() && !this.LJIILL && this.LJI) {
            Pair pairLIZLLL = LIZLLL(LIZJ());
            Pair pairLIZLLL2 = LIZLLL(this.LIZIZ);
            int iIntValue = ((Number) pairLIZLLL.getFirst()).intValue() - ((Number) pairLIZLLL2.getFirst()).intValue();
            int iIntValue2 = ((Number) pairLIZLLL.getSecond()).intValue() - ((Number) pairLIZLLL2.getSecond()).intValue();
            View view2 = this.LIZIZ;
            if (view2 != null && this.LJIIJ == view2.getWidth()) {
                z = true;
            } else {
                z = false;
            }
            if (!z || (view = this.LIZIZ) == null || this.LJIIJJI != view.getHeight() || (musicCoverView = this.LIZ) == null || this.LJIIL != musicCoverView.getWidth() || this.LJIILIIL != iIntValue || this.LJIILJJIL != iIntValue2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doOnLayoutChange, should update animation position, aweme = ");
                sb.append(this.LJFF);
                sb.append(", entry = ");
                sb.append(str);
                LJI(StringBuilderCache.release(sb));
                LIZIZ(null);
            }
            if (this.LJIIIIZZ != ((Number) pairLIZLLL.getFirst()).intValue() || this.LJIIIZ != ((Number) pairLIZLLL.getSecond()).intValue()) {
                this.LJIIIIZZ = ((Number) pairLIZLLL.getFirst()).intValue();
                this.LJIIIZ = ((Number) pairLIZLLL.getSecond()).intValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doOnLayoutChange, should update the hole position. aweme = ");
                sb2.append(this.LJFF);
                sb2.append(", entry = ");
                sb2.append(str);
                sb2.append(", newlocation = (");
                sb2.append(((Number) pairLIZLLL.getFirst()).intValue());
                sb2.append(", ");
                sb2.append(((Number) pairLIZLLL.getSecond()).intValue());
                sb2.append(") videoviewlocation = (");
                sb2.append(((Number) pairLIZLLL2.getFirst()).intValue());
                sb2.append(", ");
                sb2.append(((Number) pairLIZLLL2.getSecond()).intValue());
                sb2.append(')');
                LJI(StringBuilderCache.release(sb2));
                LJIIJ();
            }
        }
    }

    public final int LIZIZ(Bitmap bitmap) {
        View view = this.LIZIZ;
        if (view != null && this.LIZ != null) {
            Pair pairLIZLLL = LIZLLL(view);
            int iIntValue = ((Number) pairLIZLLL.getFirst()).intValue();
            View view2 = this.LIZIZ;
            Intrinsics.checkNotNull(view2);
            int width = iIntValue + view2.getWidth();
            int iIntValue2 = ((Number) pairLIZLLL.getSecond()).intValue();
            View view3 = this.LIZIZ;
            Intrinsics.checkNotNull(view3);
            int height = iIntValue2 + view3.getHeight();
            Pair pairLIZLLL2 = LIZLLL(LIZJ());
            int iIntValue3 = ((Number) pairLIZLLL2.getFirst()).intValue();
            MusicCoverView musicCoverView = this.LIZ;
            Intrinsics.checkNotNull(musicCoverView);
            int width2 = iIntValue3 + musicCoverView.getWidth();
            int iIntValue4 = ((Number) pairLIZLLL2.getSecond()).intValue();
            MusicCoverView musicCoverView2 = this.LIZ;
            Intrinsics.checkNotNull(musicCoverView2);
            int height2 = iIntValue4 + musicCoverView2.getHeight();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("    doSendRotatePlatAnimationCommand, video location = (");
            sb.append(((Number) pairLIZLLL.getFirst()).intValue());
            sb.append(", ");
            sb.append(((Number) pairLIZLLL.getSecond()).intValue());
            sb.append("), video size = ");
            View view4 = this.LIZIZ;
            Intrinsics.checkNotNull(view4);
            sb.append(view4.getWidth());
            sb.append('x');
            View view5 = this.LIZIZ;
            Intrinsics.checkNotNull(view5);
            sb.append(view5.getHeight());
            sb.append("; cover location = (");
            sb.append(((Number) pairLIZLLL2.getFirst()).intValue());
            sb.append(", ");
            sb.append(((Number) pairLIZLLL2.getSecond()).intValue());
            sb.append("), cover size = ");
            MusicCoverView musicCoverView3 = this.LIZ;
            Intrinsics.checkNotNull(musicCoverView3);
            sb.append(musicCoverView3.getWidth());
            sb.append(" x ");
            MusicCoverView musicCoverView4 = this.LIZ;
            Intrinsics.checkNotNull(musicCoverView4);
            sb.append(musicCoverView4.getHeight());
            LJI(StringBuilderCache.release(sb));
            if (width >= width2 && height >= height2) {
                Intrinsics.checkNotNull(this.LIZ);
                float width3 = r0.getWidth() * 1.0f;
                Intrinsics.checkNotNull(this.LIZIZ);
                this.LJIJI = width3 / r0.getWidth();
                float fIntValue = ((Number) pairLIZLLL2.getFirst()).intValue() - ((Number) pairLIZLLL.getFirst()).intValue();
                MusicCoverView musicCoverView5 = this.LIZ;
                Intrinsics.checkNotNull(musicCoverView5);
                int width4 = musicCoverView5.getWidth();
                Intrinsics.checkNotNull(this.LIZIZ);
                float f = 2;
                float width5 = fIntValue + (((width4 - r0.getWidth()) * 1.0f) / f);
                Intrinsics.checkNotNull(this.LIZIZ);
                this.LJIJJ = width5 / ((r0.getWidth() * 1.0f) / f);
                float fIntValue2 = ((Number) pairLIZLLL2.getSecond()).intValue() - ((Number) pairLIZLLL.getSecond()).intValue();
                MusicCoverView musicCoverView6 = this.LIZ;
                Intrinsics.checkNotNull(musicCoverView6);
                int height3 = musicCoverView6.getHeight();
                Intrinsics.checkNotNull(this.LIZIZ);
                float height4 = fIntValue2 + (((height3 - r0.getHeight()) * 1.0f) / f);
                Intrinsics.checkNotNull(this.LIZIZ);
                this.LJIJJLI = height4 / ((r0.getWidth() * 1.0f) / f);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("    doSendRotatePlatAnimationCommand, try to draw plate animation in video, mScaleRatio = ");
                sb2.append(this.LJIJI);
                sb2.append(", mXposRatio = ");
                sb2.append(this.LJIJJ);
                sb2.append(", mYposRatio = ");
                sb2.append(this.LJIJJLI);
                LJI(StringBuilderCache.release(sb2));
                C1348300l57 c1348300l57 = new C1348300l57(bitmap, this.LJIJI, this.LJIJJ, this.LJIJJLI, LJ(), 1.0f, 0, this.LJJ);
                FeedPlayerContext feedPlayerContext = this.LIZJ;
                if (feedPlayerContext != null) {
                    feedPlayerContext.LIZLLL(new C1348290l56(c1348300l57));
                }
                this.LJII = true;
                View view6 = this.LIZIZ;
                Intrinsics.checkNotNull(view6);
                this.LJIIJ = view6.getWidth();
                View view7 = this.LIZIZ;
                Intrinsics.checkNotNull(view7);
                this.LJIIJJI = view7.getHeight();
                this.LJIILIIL = ((Number) pairLIZLLL2.getFirst()).intValue() - ((Number) pairLIZLLL.getFirst()).intValue();
                this.LJIILJJIL = ((Number) pairLIZLLL2.getSecond()).intValue() - ((Number) pairLIZLLL.getSecond()).intValue();
                this.LJIIIIZZ = ((Number) pairLIZLLL2.getFirst()).intValue();
                this.LJIIIZ = ((Number) pairLIZLLL2.getSecond()).intValue();
                MusicCoverView musicCoverView7 = this.LIZ;
                Intrinsics.checkNotNull(musicCoverView7);
                this.LJIIL = musicCoverView7.getWidth();
                return 0;
            }
            LJI("    doSendRotatePlatAnimationCommand, plate position is not within video, return");
            return -7;
        }
        return -5;
    }

    public final void LJIIIZ(final boolean z, final boolean z2, boolean z3) {
        boolean zAreEqual;
        MutableLiveData<Triple<Integer, Integer, Integer>> mutableLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendStopRotatePlatAnimationCommand, texturesurfacevalid  = ");
        FeedPlayerContext feedPlayerContext = this.LIZJ;
        if (feedPlayerContext != null) {
            zAreEqual = Intrinsics.areEqual(feedPlayerContext.LIZLLL(C20071013Yj.e), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        sb.append(zAreEqual);
        sb.append(", aweme = ");
        sb.append(this.LJFF);
        sb.append(", isVisibleCoverView = ");
        sb.append(z);
        sb.append(", isRemoveOnClickListenr = ");
        sb.append(z2);
        sb.append(", isUpdateInAnimationStatue = ");
        sb.append(z3);
        sb.append(", this hash = ");
        sb.append(hashCode());
        LJI(StringBuilderCache.release(sb));
        C1348300l57 c1348300l57 = new C1348300l57(null, -1.0f, -1.0f, -1.0f, 0, 0.0f, 0, null);
        FeedPlayerContext feedPlayerContext2 = this.LIZJ;
        if (feedPlayerContext2 != null) {
            feedPlayerContext2.LIZLLL(new C1348290l56(c1348300l57));
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0l05
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                if (z) {
                    MusicCoverView musicCoverView = this.LIZ;
                    Intrinsics.checkNotNull(musicCoverView);
                    if (musicCoverView.getVisibility() != 0) {
                        this.getClass();
                        C1347950l4Y.LJI("    make cover view visible");
                        MusicCoverView musicCoverView2 = this.LIZ;
                        Intrinsics.checkNotNull(musicCoverView2);
                        musicCoverView2.setVisibility(0);
                    }
                }
                if (z2) {
                    this.getClass();
                    C1347950l4Y.LJI("    remove cover view parent onclicklistener");
                    MusicCoverView musicCoverView3 = this.LIZ;
                    Intrinsics.checkNotNull(musicCoverView3);
                    Object parent = musicCoverView3.getParent();
                    if ((parent instanceof View) && (view = (View) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
                    }
                }
            }
        });
        FeedItemFragmentVM feedItemFragmentVM = this.LIZLLL;
        if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.X6) != null) {
            mutableLiveData.setValue(null);
        }
        if (z3) {
            LJI("    set not in animation and send start command again");
            LJJIFFI = 0;
            LJJI = false;
            this.LJII = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0l4d] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0l4b] */
    public C1347950l4Y(Fragment pageFragment, MusicCoverView mCoverView, View view, FeedPlayerContext mPlayerContext, FeedItemFragmentVM feedItemFragmentVM, ACListenerS65S0100000_28 mOnClickListener) {
        Intrinsics.checkNotNullParameter(pageFragment, "pageFragment");
        Intrinsics.checkNotNullParameter(mCoverView, "mCoverView");
        Intrinsics.checkNotNullParameter(mPlayerContext, "mPlayerContext");
        Intrinsics.checkNotNullParameter(mOnClickListener, "mOnClickListener");
        this.LIZ = mCoverView;
        this.LIZIZ = view;
        this.LIZJ = mPlayerContext;
        this.LIZLLL = feedItemFragmentVM;
        this.LJ = mOnClickListener;
        if (((Boolean) MusicCoverLeakExp.LIZ.getValue()).booleanValue()) {
            pageFragment.getLifecycle().addObserver(new C1555820qTp(this));
        }
        this.LJIILLIIL = true;
        this.LJIJI = 1.0f;
        this.LJIJJ = 1.0f;
        this.LJIJJLI = 1.0f;
        this.LJIL = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0l4d
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.LIZ("mGlobalLayoutChangListener");
            }
        };
        this.LJJ = new C1348280l55(new InterfaceC1348010l4e() { // from class: X.0l4b
            @Override // X.InterfaceC1348010l4e
            public final void onAnimationState(int i) {
                if (i == 1) {
                    C1347950l4Y.LJJI = true;
                    C1347950l4Y.LJJIFFI = this.LIZ.hashCode();
                    final C1347950l4Y c1347950l4Y = this.LIZ;
                    c1347950l4Y.LJII = false;
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0l4Z
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View view2;
                            ViewTreeObserver viewTreeObserver;
                            c1347950l4Y.getClass();
                            C1347950l4Y.LJI("    UiAnimationCallback, UI anaimation started, hide the cover and add layout change listener on root view's parent");
                            MusicCoverView musicCoverView = c1347950l4Y.LIZ;
                            Intrinsics.checkNotNull(musicCoverView);
                            if (musicCoverView.getVisibility() == 0) {
                                MusicCoverView musicCoverView2 = c1347950l4Y.LIZ;
                                Intrinsics.checkNotNull(musicCoverView2);
                                musicCoverView2.setVisibility(4);
                            }
                            final C1347950l4Y c1347950l4Y2 = c1347950l4Y;
                            MusicCoverView musicCoverView3 = c1347950l4Y2.LIZ;
                            if (musicCoverView3 != null && (viewTreeObserver = musicCoverView3.getViewTreeObserver()) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, c1347950l4Y2.LJIL);
                            }
                            if (((Boolean) MusicCoverLeakExp.LIZ.getValue()).booleanValue()) {
                                final MusicCoverView musicCoverView4 = c1347950l4Y2.LIZ;
                                if (!ViewCompat.isAttachedToWindow(musicCoverView4)) {
                                    c1347950l4Y2.LJII();
                                } else {
                                    musicCoverView4.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0l4c
                                        @Override // android.view.View.OnAttachStateChangeListener
                                        public final void onViewAttachedToWindow(View view3) {
                                        }

                                        @Override // android.view.View.OnAttachStateChangeListener
                                        public final void onViewDetachedFromWindow(View view3) {
                                            musicCoverView4.removeOnAttachStateChangeListener(this);
                                            c1347950l4Y2.LJII();
                                        }
                                    });
                                }
                            }
                            MusicCoverView musicCoverView5 = c1347950l4Y.LIZ;
                            Intrinsics.checkNotNull(musicCoverView5);
                            Object parent = musicCoverView5.getParent();
                            if ((parent instanceof View) && (view2 = (View) parent) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, c1347950l4Y.LJ);
                            }
                            c1347950l4Y.LJIIJ();
                        }
                    });
                    return;
                }
                if (i != 2) {
                    return;
                }
                final C1347950l4Y c1347950l4Y2 = this.LIZ;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0l4a
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1347950l4Y c1347950l4Y3 = c1347950l4Y2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("    UiAnimationCallback,  notify draw the cover hole only, location = (");
                        sb.append(c1347950l4Y2.LJIIIIZZ);
                        sb.append(", ");
                        sb.append(c1347950l4Y2.LJIIIZ);
                        sb.append(')');
                        String strRelease = StringBuilderCache.release(sb);
                        c1347950l4Y3.getClass();
                        C1347950l4Y.LJI(strRelease);
                        c1347950l4Y2.LJIIJ();
                    }
                });
            }
        });
    }
}
