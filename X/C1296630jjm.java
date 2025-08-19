package X;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.LruCache;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.settings.CommentFeedFragmentSwipeFixSettings;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragExitAB;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.ScreenAdaptionComponent;
import com.ss.android.ugc.aweme.experiment.DetailSeekBarEnableDragJudge;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.swipe.DragSwipeManager;
import com.ss.android.ugc.aweme.swipe.DragSwipeServiceImpl;
import com.ss.android.ugc.aweme.swipe.DragSwipeType;
import com.ss.android.ugc.aweme.swipe.IDragSwipeService;
import com.ss.android.ugc.aweme.swipe.ISwipeBackListener;
import com.ss.android.ugc.aweme.swipe.QuitType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.view.swipe.SwipeDismissFrameLayout;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0jjm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1296630jjm extends AbstractC551380Ld7 implements InterfaceC551280Lcx {
    public InterfaceC1296500jjZ d;
    public boolean e;
    public QuitType f = QuitType.CLICK;

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        InterfaceC1296500jjZ interfaceC1296500jjZ = this.d;
        if (interfaceC1296500jjZ != null) {
            interfaceC1296500jjZ.LIZJ();
        }
    }

    @Override // X.AbstractC551380Ld7
    public final void LJIJJ() {
        LJIJJLI();
        this.e = true;
        InterfaceC1296500jjZ interfaceC1296500jjZ = this.d;
        if (interfaceC1296500jjZ != null) {
            interfaceC1296500jjZ.LIZLLL();
        }
    }

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
        InterfaceC1296500jjZ interfaceC1296500jjZ = this.d;
        if (interfaceC1296500jjZ != null) {
            interfaceC1296500jjZ.LIZIZ(this.f);
        }
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        this.f = QuitType.SYSTEM_BACK;
        this.e = true;
        InterfaceC1296500jjZ interfaceC1296500jjZ = this.d;
        if (interfaceC1296500jjZ != null) {
            interfaceC1296500jjZ.onBackPressed();
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
        InterfaceC1296500jjZ interfaceC1296500jjZ = this.d;
        if (interfaceC1296500jjZ != null) {
            interfaceC1296500jjZ.onWindowFocusChanged(z);
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC1296500jjZ interfaceC1296500jjZ = this.d;
        if (interfaceC1296500jjZ != null) {
            interfaceC1296500jjZ.onDestroy();
        }
    }

    public final void LJIL(IFeedViewHolder iFeedViewHolder) {
        if (iFeedViewHolder instanceof VideoViewHolder) {
            VideoViewHolder videoViewHolder = (VideoViewHolder) iFeedViewHolder;
            BaseFeedPlayerView baseFeedPlayerViewLJIILIIL = videoViewHolder.LJIILIIL();
            if (baseFeedPlayerViewLJIILIIL != null && baseFeedPlayerViewLJIILIIL.LJIIL()) {
                videoViewHolder.LJJIII();
                videoViewHolder.LJJII(true);
                C1AS4.LIZIZ.LIZLLL("UltraDetailActivity", "ensureSurfaceViewTranslateX: onScrollEnd");
            }
            videoViewHolder.H0.O6.setValue(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        IDragSwipeService iDragSwipeServiceLIZIZ;
        InterfaceC1227810hwm interfaceC1227810hwmLJ;
        Intrinsics.checkNotNullParameter(type, "type");
        final DragSwipeType dragSwipeType = DragSwipeType.ZOOM;
        if (this.d == null) {
            View viewFindViewById = LJIILL().getActivity().findViewById(R.id.fyh);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            SwipeDismissFrameLayout swipeDismissFrameLayout = (SwipeDismissFrameLayout) viewFindViewById;
            swipeDismissFrameLayout.setEnableSwipeDismiss(false);
            swipeDismissFrameLayout.setBanScrollWhenSwipeDisable(true);
            final View viewFindViewById2 = LJIILL().getActivity().findViewById(R.id.giw);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            if (DetailDragExitAB.LIZIZ()) {
                viewFindViewById2.setVisibility(0);
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDragSwipeService.class, false);
            if (serviceFromMap != null) {
                iDragSwipeServiceLIZIZ = (IDragSwipeService) serviceFromMap;
            } else {
                iDragSwipeServiceLIZIZ = DragSwipeServiceImpl.LIZIZ();
            }
            FragmentActivity activity = LJIILL().getActivity();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UltraDetailActivity_");
            sb.append(C549580LaD.LIZ(LJIILL()));
            DragSwipeManager dragSwipeManagerLIZ = iDragSwipeServiceLIZIZ.LIZ(activity, dragSwipeType, StringBuilderCache.release(sb));
            this.d = dragSwipeManagerLIZ;
            if (dragSwipeManagerLIZ != null) {
                interfaceC1227810hwmLJ = dragSwipeManagerLIZ.LJ();
            } else {
                interfaceC1227810hwmLJ = null;
            }
            final String aid = LJIILL().LJJIL().getAid();
            Intrinsics.checkNotNullExpressionValue(aid, "getAid(...)");
            final int videoType = LJIILL().LJJIL().getVideoType();
            final String enterFrom = LJIILL().LJJIL().getEnterFrom();
            Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
            if (interfaceC1227810hwmLJ != null) {
                interfaceC1227810hwmLJ.setAnimModelGroupId(aid);
                interfaceC1227810hwmLJ.lD(new ISwipeBackListener() { // from class: X.0jjz
                    public boolean LIZ = true;
                    public final CleanModeCommand LIZIZ;

                    @Override // com.ss.android.ugc.aweme.swipe.ISwipeBackListener
                    public final void LIZJ(float f) {
                        if (DetailDragExitAB.LIZIZ()) {
                            viewFindViewById2.setAlpha(1 - f);
                        }
                    }

                    public final void LIZLLL(IFeedViewHolder iFeedViewHolder) {
                        BaseFeedVideoViewHolder baseFeedVideoViewHolder;
                        BaseFeedPlayerView baseFeedPlayerViewLJIILIIL;
                        C1AS4 c1as4 = C1AS4.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setPageDragSwipeCancel: nextHolder = ");
                        sb2.append(iFeedViewHolder);
                        c1as4.LIZLLL("UltraDetailActivity", StringBuilderCache.release(sb2));
                        if ((iFeedViewHolder instanceof VideoViewHolder) && (baseFeedPlayerViewLJIILIIL = (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) iFeedViewHolder).LJIILIIL()) != null && baseFeedPlayerViewLJIILIIL.LJIIL()) {
                            c1as4.LIZLLL("UltraDetailActivity", "setPageDragSwipeCancel do onPageDragSwipe(false)");
                            baseFeedVideoViewHolder.LJJII(false);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.swipe.ISwipeBackListener
                    public final void LIZ(ISwipeBackListener.SwipeState state) throws NoSuchMethodException, SecurityException {
                        C0ZR5 c0zr5;
                        Intrinsics.checkNotNullParameter(state, "state");
                        C1296630jjm c1296630jjm = this.LIZJ;
                        EventBusWrapper.post(new C880910YaM(state.ordinal(), videoType, C21629519e6.LJFF(C2002107m4.al1(c1296630jjm.LJIILL().getActivity())), aid, enterFrom, c1296630jjm.LJIILL().LJJIL().getSearchDragSwipeParam()));
                        if (state == ISwipeBackListener.SwipeState.IDLE) {
                            if (dragSwipeType == DragSwipeType.ZOOM) {
                                IFeedViewHolder nextViewHolderWithCache = this.LIZJ.LJIILL().R90().getNextViewHolderWithCache();
                                LIZLLL(nextViewHolderWithCache);
                                IFeedViewHolder prevViewHolderWithCache = this.LIZJ.LJIILL().R90().getPrevViewHolderWithCache();
                                LIZLLL(prevViewHolderWithCache);
                                C1AS4 c1as4 = C1AS4.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("notifyPageDragSwipeCancel: nextHolder = ");
                                sb2.append(nextViewHolderWithCache);
                                sb2.append(", prevHolder = ");
                                sb2.append(prevViewHolderWithCache);
                                c1as4.LIZLLL("UltraDetailActivity", StringBuilderCache.release(sb2));
                                return;
                            }
                            return;
                        }
                        if (state == ISwipeBackListener.SwipeState.DRAGGING) {
                            IFeedViewHolder iFeedViewHolderLJIL = this.LIZJ.LJIILL().Iw().LJIL();
                            View view = null;
                            if (iFeedViewHolderLJIL instanceof VideoViewHolder) {
                                VideoSurfaceHolder surfaceHolder = ((BaseFeedVideoViewHolder) iFeedViewHolderLJIL).j.getSurfaceHolder();
                                if (surfaceHolder != null) {
                                    view = surfaceHolder.getView();
                                }
                                if ((view instanceof C0ZR5) && (c0zr5 = (C0ZR5) view) != null) {
                                    c0zr5.LIZ();
                                }
                            }
                            if (dragSwipeType == DragSwipeType.ZOOM) {
                                IFeedViewHolder nextViewHolderWithCache2 = this.LIZJ.LJIILL().R90().getNextViewHolderWithCache();
                                this.LIZJ.LJIL(nextViewHolderWithCache2);
                                IFeedViewHolder prevViewHolderWithCache2 = this.LIZJ.LJIILL().R90().getPrevViewHolderWithCache();
                                this.LIZJ.LJIL(prevViewHolderWithCache2);
                                C1AS4 c1as42 = C1AS4.LIZIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("ensurePreAndNextHolderTranslateX: nextHolder = ");
                                sb3.append(nextViewHolderWithCache2);
                                sb3.append(", prevHolder = ");
                                sb3.append(prevViewHolderWithCache2);
                                c1as42.LIZLLL("UltraDetailActivity", StringBuilderCache.release(sb3));
                            }
                            if (DetailDragExitAB.LJ()) {
                                boolean zIsPlaying = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
                                this.LIZ = zIsPlaying;
                                if (zIsPlaying) {
                                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                                }
                            }
                            if (!DetailDragExitAB.LIZ()) {
                                return;
                            }
                            CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(this.LIZJ.LJIILL().getActivity(), C549580LaD.LIZ(this.LIZJ.LJIILL()), this.LIZIZ);
                            return;
                        }
                        if (state == ISwipeBackListener.SwipeState.SETTLING_TO_CANCEL) {
                            if (DetailDragExitAB.LIZIZ()) {
                                viewFindViewById2.setAlpha(0.0f);
                            }
                            if (DetailDragExitAB.LJ() && this.LIZ) {
                                PhotosService.LIZIZ.LJJLIIIJILLIZJL("slide-reset", false);
                                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                            }
                            if (!DetailDragExitAB.LIZ()) {
                                return;
                            }
                            CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(this.LIZJ.LJIILL().getActivity(), C549580LaD.LIZ(this.LIZJ.LJIILL()), this.LIZIZ.LJ());
                            return;
                        }
                        if (state != ISwipeBackListener.SwipeState.FINISHED) {
                            return;
                        }
                        this.LIZJ.LJIJJLI();
                        C1296630jjm c1296630jjm2 = this.LIZJ;
                        if (!c1296630jjm2.e) {
                            c1296630jjm2.f = QuitType.SWIPE;
                        }
                        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                        SlidesStaggerScaleAnimStore.LIZ(aid);
                    }

                    @Override // com.ss.android.ugc.aweme.swipe.ISwipeBackListener
                    public final boolean LIZIZ(MotionEvent ev) {
                        Rect delegateBound;
                        int rawX;
                        float rawY;
                        Intrinsics.checkNotNullParameter(ev, "ev");
                        C1296630jjm c1296630jjm = this.LIZJ;
                        boolean z = false;
                        if (((ScreenAdaptionComponent) c1296630jjm.LJIILL().XR0(Reflection.getOrCreateKotlinClass(ScreenAdaptionComponent.class))).c) {
                            C546670LPi.LIZIZ("ExitAnim", " Window 发生变化，降级动画");
                        } else {
                            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                            IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(c1296630jjm.LJIILL().getActivity(), C549580LaD.LIZ(c1296630jjm.LJIILL()));
                            if (pinchViewModel != null && pinchViewModel.Eg1()) {
                                C546670LPi.LIZIZ("ExitAnim", " pinch中不支持滑动");
                            } else if (feedPinchService.getSpeedService().LIZ()) {
                                C546670LPi.LIZIZ("ExitAnim", " 倍速中不支持滑动");
                            } else if (DialogShowingManager.Companion.getInstance(c1296630jjm.LJIILL().getActivity()).isAnyDialogShowing(false)) {
                                C546670LPi.LIZIZ("ExitAnim", "有弹窗展示，不支持滑动");
                            } else {
                                Aweme awemeLJIJJ = c1296630jjm.LJIILL().Iw().LJIJJ();
                                if (awemeLJIJJ != null && awemeLJIJJ.isLive()) {
                                    C546670LPi.LIZIZ("ExitAnim", "是直播视频，不支持滑动");
                                } else {
                                    C1679780thl c1679780thl = (C1679780thl) ViewModelProviders.of(c1296630jjm.LJIILL().getActivity()).get(C1679780thl.class);
                                    C1681330tkG c1681330tkG = c1679780thl.w;
                                    if (c1681330tkG != null) {
                                        delegateBound = c1681330tkG.getDelegateBound();
                                    } else {
                                        delegateBound = null;
                                    }
                                    if (((Boolean) DetailSeekBarEnableDragJudge.LIZ.getValue()).booleanValue()) {
                                        rawX = (int) ev.getX();
                                        rawY = ev.getY();
                                    } else {
                                        rawX = (int) ev.getRawX();
                                        rawY = ev.getRawY();
                                    }
                                    int i = (int) rawY;
                                    if (delegateBound != null && delegateBound.contains(rawX, i)) {
                                        C546670LPi.LIZIZ("ExitAnim", "触摸到进度条热区，不支持滑动");
                                    } else if (!c1679780thl.q) {
                                        CommentService.LIZ.getClass();
                                        if (!CommentServiceImpl.LLLL().LJJJ(c1296630jjm.LJIILL().getActivity()) && (!((Boolean) CommentFeedFragmentSwipeFixSettings.LIZ.getValue()).booleanValue() || !CommentServiceImpl.LLLL().LLIIII(c1296630jjm.LJIILL().getActivity()))) {
                                            z = true;
                                        }
                                    }
                                }
                            }
                        }
                        return !z;
                    }

                    {
                        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "drag_exit");
                        cleanModeCommand.LJFF = false;
                        this.LIZIZ = cleanModeCommand;
                    }
                });
            }
        }
        InterfaceC1296500jjZ interfaceC1296500jjZ = this.d;
        if (interfaceC1296500jjZ != null) {
            interfaceC1296500jjZ.onCreate();
        }
    }
}
