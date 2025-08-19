package X;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.experiment.SearchSlidesPicPosFix;
import com.ss.android.ugc.aweme.discover.absettings.MemoryLeakLegacyRepairExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchPhotosResumeLoopExp;
import com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.context.IImageContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import com.ss.android.ugc.aweme.photo.SearchAlbumModelData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660070tBy {
    public static final /* synthetic */ int LJIJI = 0;
    public final Integer LIZ;
    public final PlayMobType LIZIZ;
    public final Map<String, Object> LIZJ;
    public CommonHorizonView LIZLLL;
    public Aweme LJ;
    public C861580XkH LJFF;
    public IPlayerContext LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public InterfaceC1660120tC3 LJIILIIL;
    public boolean LJIILJJIL;
    public int LJIILL;
    public boolean LJIILLIIL;
    public Function1<? super Integer, Unit> LJIIZILJ;
    public final CommonHorizonParams LJIJ;

    public C1660070tBy() {
        throw null;
    }

    public final Integer LJI() {
        CommonHorizonView commonHorizonView = this.LIZLLL;
        if (commonHorizonView != null) {
            return Integer.valueOf(commonHorizonView.getCurrentPosition());
        }
        return null;
    }

    public final Integer LJII() {
        CommonHorizonView commonHorizonView = this.LIZLLL;
        if (commonHorizonView != null) {
            return Integer.valueOf(commonHorizonView.hashCode());
        }
        return null;
    }

    public final void LJ() {
        C861580XkH c861580XkH;
        if (SearchSlidesPicPosFix.LIZ() && (c861580XkH = this.LJFF) != null) {
            c861580XkH.LJI = true;
        }
        this.LJFF = null;
    }

    public final void LJIIJ() {
        String string;
        CommonHorizonView commonHorizonView = this.LIZLLL;
        if (commonHorizonView != null) {
            string = Integer.valueOf(commonHorizonView.hashCode()).toString();
        } else {
            string = null;
        }
        InterfaceC1661570tEO interfaceC1661570tEOLIZ = C282350AvG.LIZ(string);
        if (interfaceC1661570tEOLIZ != null) {
            interfaceC1661570tEOLIZ.start(true);
        }
    }

    public final void LIZLLL() {
        Aweme aweme;
        C861580XkH c861580XkH = this.LJFF;
        if (c861580XkH != null && (aweme = this.LJ) != null) {
            if ((!SearchSlidesPicPosFix.LIZ() || !c861580XkH.LJI) && Intrinsics.areEqual(c861580XkH.LIZIZ, aweme.getAid()) && c861580XkH.LIZLLL == aweme.getSearchPosition()) {
                LJIIJJI(c861580XkH.LIZJ);
                Function1<? super Integer, Unit> function1 = this.LJIIZILJ;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(c861580XkH.LIZJ));
                }
                LJ();
            }
        }
    }

    public final Bitmap LJFF() {
        HorizonPagerAdapter.Holder currentViewHolder;
        IImageContext iImageContext;
        CommonHorizonView commonHorizonView = this.LIZLLL;
        if (commonHorizonView != null && (currentViewHolder = commonHorizonView.getCurrentViewHolder()) != null) {
            ViewModel viewModel = new ViewModelProvider(currentViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
            Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
            HolderAbilityVM holderAbilityVM = (HolderAbilityVM) viewModel;
            if (holderAbilityVM != null && (iImageContext = holderAbilityVM.imageContext) != null) {
                return iImageContext.getBitmap();
            }
            return null;
        }
        return null;
    }

    public final boolean LJIIIIZZ() {
        Boolean boolValueOf;
        CommonHorizonView commonHorizonView = this.LIZLLL;
        Boolean boolValueOf2 = null;
        if (commonHorizonView != null) {
            boolValueOf = Boolean.valueOf(commonHorizonView.isLooping());
        } else {
            boolValueOf = null;
        }
        if (!C0G0D.LIZLLL(boolValueOf)) {
            CommonHorizonView commonHorizonView2 = this.LIZLLL;
            if (commonHorizonView2 != null) {
                boolValueOf2 = Boolean.valueOf(commonHorizonView2.isSingleLooping());
            }
            if (!C0G0D.LIZLLL(boolValueOf2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void LJIIIZ() {
        System.currentTimeMillis();
        CommonHorizonView commonHorizonView = this.LIZLLL;
        if (commonHorizonView != null) {
            commonHorizonView.pauseLoop();
        }
        CommonHorizonView commonHorizonView2 = this.LIZLLL;
        if (commonHorizonView2 != null) {
            commonHorizonView2.setIsSelected(false);
        }
        System.currentTimeMillis();
        LJIILL(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[pauseLoop] setLoopingStateForSearch= ");
        sb.append(this.LJIILLIIL);
        C1181120gjT.LIZ("SearchSlidesPhotoAlbum", StringBuilderCache.release(sb));
    }

    public final void LJIIZILJ() {
        System.currentTimeMillis();
        CommonHorizonView commonHorizonView = this.LIZLLL;
        if (commonHorizonView != null) {
            commonHorizonView.stopLoop();
        }
        CommonHorizonView commonHorizonView2 = this.LIZLLL;
        if (commonHorizonView2 != null) {
            commonHorizonView2.setIsSelected(false);
        }
        CommonHorizonView commonHorizonView3 = this.LIZLLL;
        if (commonHorizonView3 != null) {
            commonHorizonView3.unbind();
        }
        this.LIZLLL = null;
        this.LJIIJJI = false;
        this.LJIIL = 0;
        System.currentTimeMillis();
        LJIILL(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[unbind] setLoopingStateForSearch= ");
        sb.append(this.LJIILLIIL);
        C1181120gjT.LIZ("SearchSlidesPhotoAlbum", StringBuilderCache.release(sb));
    }

    public final void LJIIL() {
        String str;
        String aid;
        Integer numValueOf;
        Integer numValueOf2;
        int i;
        C861580XkH c861580XkH;
        System.currentTimeMillis();
        CommonHorizonView commonHorizonView = this.LIZLLL;
        if (commonHorizonView != null && commonHorizonView.isPaused()) {
            CommonHorizonView commonHorizonView2 = this.LIZLLL;
            if (commonHorizonView2 != null) {
                commonHorizonView2.resumeLoop();
            }
            CommonHorizonView commonHorizonView3 = this.LIZLLL;
            if (commonHorizonView3 != null) {
                commonHorizonView3.setIsSelected(true);
            }
        } else {
            if (!SearchSlidesPicPosFix.LIZ() || ((c861580XkH = this.LJFF) != null && !c861580XkH.LJI)) {
                C861580XkH c861580XkH2 = this.LJFF;
                if (c861580XkH2 != null) {
                    str = c861580XkH2.LIZIZ;
                } else {
                    str = null;
                }
                Aweme aweme = this.LJ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(str, aid)) {
                    C861580XkH c861580XkH3 = this.LJFF;
                    if (c861580XkH3 != null) {
                        numValueOf = Integer.valueOf(c861580XkH3.LIZLLL);
                    } else {
                        numValueOf = null;
                    }
                    Aweme aweme2 = this.LJ;
                    if (aweme2 != null) {
                        numValueOf2 = Integer.valueOf(aweme2.getSearchPosition());
                    } else {
                        numValueOf2 = null;
                    }
                    if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                        C861580XkH c861580XkH4 = this.LJFF;
                        if (c861580XkH4 != null) {
                            i = c861580XkH4.LIZJ;
                        } else {
                            i = 0;
                        }
                        LJIIJJI(i);
                        LJ();
                    }
                }
            }
            if (!((Boolean) SearchPhotosResumeLoopExp.LIZ.getValue()).booleanValue() || !LJIIIIZZ()) {
                CommonHorizonView commonHorizonView4 = this.LIZLLL;
                if (commonHorizonView4 != null) {
                    IPlayController.DefaultImpls.startLoop$default(commonHorizonView4, false, 1, null);
                }
                CommonHorizonView commonHorizonView5 = this.LIZLLL;
                if (commonHorizonView5 != null) {
                    commonHorizonView5.setIsSelected(true);
                }
            }
        }
        System.currentTimeMillis();
        LJIILL(true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[resumeLoop] setLoopingStateForSearch= ");
        sb.append(this.LJIILLIIL);
        C1181120gjT.LIZ("SearchSlidesPhotoAlbum", StringBuilderCache.release(sb));
    }

    public final void LJIILIIL(IHorizonProgressEnable iHorizonProgressEnable) {
        CommonHorizonView commonHorizonView = this.LIZLLL;
        if (commonHorizonView != null) {
            commonHorizonView.r = iHorizonProgressEnable;
        }
    }

    public final void LIZ(ViewPager.OnPageChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CommonHorizonView commonHorizonView = this.LIZLLL;
        if (commonHorizonView != null) {
            commonHorizonView.addOnPageChangeListener(listener);
        }
    }

    public final void LJIIJJI(int i) {
        this.LJIIL = i;
        CommonHorizonView commonHorizonView = this.LIZLLL;
        if (commonHorizonView != null) {
            IPlayController.DefaultImpls.reset$default(commonHorizonView, i, 0L, 2, null);
        }
    }

    public final void LJIILL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setLoopingStateForSearch] ");
        sb.append(z);
        C1181120gjT.LIZ("SearchSlidesPhotoAlbum", StringBuilderCache.release(sb));
        this.LJIILLIIL = z;
    }

    public final void LJIJ(Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Aweme aweme2 = this.LJ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, aweme.getAid())) {
            return;
        }
        this.LJ = aweme;
    }

    public final void LJIILJJIL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setIsContinuousPlay] ");
        sb.append(z);
        sb.append(' ');
        C888870YnC.LIZ(3);
        sb.append("notDebug");
        C1181120gjT.LIZLLL("SearchSlidesPhotoAlbum", StringBuilderCache.release(sb));
        this.LJIILJJIL = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(boolean r7) {
        /*
            r6 = this;
            java.lang.System.currentTimeMillis()
            if (r7 == 0) goto L7a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.LJ
            r5 = 0
            if (r0 == 0) goto L78
            boolean r0 = r0.isAd()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L12:
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 == 0) goto L7a
            com.ss.android.ugc.aweme.horizon.CommonHorizonView r0 = r6.LIZLLL
            if (r0 == 0) goto L24
            int r1 = r6.LJIILL
            r2 = 0
            r4 = 2
            com.bytedance.android.horizon.base.IPlayController.DefaultImpls.reset$default(r0, r1, r2, r4, r5)
        L24:
            boolean r0 = com.ss.android.ugc.aweme.base.experiment.SearchSlidesVideoPlayFinishFix.LIZ()
            r1 = 0
            if (r0 == 0) goto L5e
            r6.LJIIJ()
        L2e:
            com.ss.android.ugc.aweme.horizon.CommonHorizonView r0 = r6.LIZLLL
            if (r0 == 0) goto L35
            r0.startLoop(r1)
        L35:
            com.ss.android.ugc.aweme.horizon.CommonHorizonView r1 = r6.LIZLLL
            r0 = 1
            if (r1 == 0) goto L3d
            r1.setIsSelected(r0)
        L3d:
            java.lang.System.currentTimeMillis()
            r6.LJIILL(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[startLoop] setLoopingStateForSearch= "
            r1.append(r0)
            boolean r0 = r6.LJIILLIIL
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "SearchSlidesPhotoAlbum"
            X.C1181120gjT.LIZ(r0, r1)
            r6.LJ()
            return
        L5e:
            com.ss.android.ugc.aweme.horizon.CommonHorizonView r0 = r6.LIZLLL
            if (r0 == 0) goto L6e
            int r0 = r0.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r5 = r0.toString()
        L6e:
            X.0tEO r0 = X.C282350AvG.LIZ(r5)
            if (r0 == 0) goto L2e
            r0.start(r1)
            goto L2e
        L78:
            r0 = r5
            goto L12
        L7a:
            com.ss.android.ugc.aweme.horizon.CommonHorizonView r0 = r6.LIZLLL
            if (r0 == 0) goto L35
            r0.startLoop(r7)
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1660070tBy.LJIILLIIL(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ba A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cb  */
    @org.greenrobot.eventbus.Subscribe(sticky = true, threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVideoEvent(X.C861580XkH r8) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r7.LJIILJJIL
            if (r0 != 0) goto La
            return
        La:
            r7.LJFF = r8
            java.lang.String r1 = r8.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LJ
            r4 = 0
            if (r0 == 0) goto L36
            java.lang.String r0 = r0.getAid()
        L17:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LJ
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L8a
            int r1 = r8.LIZLLL
            int r0 = r0.getSearchPosition()
            if (r1 != r0) goto L8a
            boolean r0 = com.ss.android.ugc.aweme.base.experiment.SearchSlidesPicPosFix.LIZ()
            if (r0 == 0) goto L38
            boolean r0 = r8.LJI
            if (r0 == 0) goto L38
            return
        L36:
            r0 = r4
            goto L17
        L38:
            java.lang.System.currentTimeMillis()
            int r0 = r8.LIZJ
            r7.LJIIJJI(r0)
            kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r1 = r7.LJIIZILJ
            if (r1 == 0) goto L4d
            int r0 = r8.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.invoke(r0)
        L4d:
            boolean r0 = com.ss.android.ugc.aweme.base.experiment.SearchExperienceOptForAlbumCardExperiment.LIZIZ()
            r6 = r0 ^ 1
            if (r6 == 0) goto L5c
            java.lang.String r1 = "SearchSlidesPhotoAlbum"
            java.lang.String r0 = "[onVideoEvent] ftExperienceOptForAlbumCardDisable"
            X.C1181120gjT.LIZ(r1, r0)
        L5c:
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan.LIZ()
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r7.LJIJ
            androidx.fragment.app.Fragment r0 = r0.getFragment()
            if (r0 == 0) goto L8b
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
        L6e:
            android.app.Activity r0 = com.ss.android.ugc.aweme.base.utils.ViewUtils.getActivity(r0)
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.horizon.CommonHorizonView r0 = r7.LIZLLL
            if (r0 == 0) goto L7d
            r0.stopLoop()
        L7d:
            com.ss.android.ugc.aweme.horizon.CommonHorizonView r0 = r7.LIZLLL
            if (r0 == 0) goto L84
            r0.setVideoMute(r2)
        L84:
            java.lang.System.currentTimeMillis()
            r7.LJ()
        L8a:
            return
        L8b:
            r0 = r4
            goto L6e
        L8d:
            java.lang.Boolean r0 = r8.LJ
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto Lb7
            java.lang.Boolean r1 = r8.LJFF
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lb7
            java.lang.Boolean r0 = r8.LJFF
            if (r0 != 0) goto Ld1
            com.ss.android.ugc.aweme.horizon.CommonHorizonView r0 = r7.LIZLLL
            if (r0 == 0) goto Lcf
            boolean r0 = r0.isStoppedByDrag()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        Lb1:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto Ld1
        Lb7:
            r0 = 1
        Lb8:
            if (r6 != 0) goto Lc0
            if (r0 != 0) goto L84
            boolean r0 = r7.LJIIIIZZ
            if (r0 == 0) goto L84
        Lc0:
            com.ss.android.ugc.aweme.horizon.CommonHorizonView r0 = r7.LIZLLL
            if (r0 == 0) goto Lc7
            com.bytedance.android.horizon.base.IPlayController.DefaultImpls.startLoop$default(r0, r2, r3, r4)
        Lc7:
            com.ss.android.ugc.aweme.horizon.CommonHorizonView r0 = r7.LIZLLL
            if (r0 == 0) goto L84
            r0.setIsSelected(r3)
            goto L84
        Lcf:
            r0 = r4
            goto Lb1
        Ld1:
            r0 = 0
            goto Lb8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1660070tBy.onVideoEvent(X.0XkH):void");
    }

    public C1660070tBy(ViewGroup slidesPhotosContainer, Fragment fragment, Integer num, PlayMobType playMobType, Map map, String eventType, int i) {
        Lifecycle lifecycle;
        fragment = (i & 2) != 0 ? null : fragment;
        num = (i & 4) != 0 ? null : num;
        playMobType = (i & 8) != 0 ? PlayMobType.NONE : playMobType;
        map = (i & 16) != 0 ? null : map;
        eventType = (i & 32) != 0 ? "general_search" : eventType;
        Intrinsics.checkNotNullParameter(slidesPhotosContainer, "slidesPhotosContainer");
        Intrinsics.checkNotNullParameter(playMobType, "playMobType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = num;
        this.LIZIZ = playMobType;
        this.LIZJ = map;
        this.LJIIIIZZ = true;
        this.LJIIIZ = 2500L;
        this.LJIIJ = 1000L;
        this.LJIILJJIL = true;
        CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
        commonHorizonParams.setFragment(fragment);
        commonHorizonParams.setLifecycleOwner(fragment);
        commonHorizonParams.setEventType(eventType);
        this.LJIJ = commonHorizonParams;
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.SEARCH);
        builder.clipPlayDuration(2500L);
        builder.scrollAnimationDuration(PhotosService.LIZIZ.getSlidesPhotoScrollAnimationDuration(this.LJ, 1000L));
        builder.autoPlay(true);
        builder.stopByDrag(false);
        builder.dragEnabled(false);
        builder.pinchEnabled(false);
        builder.showStickerTag(false);
        builder.enableLoopPlay(true);
        builder.enterForceMobSlide(true);
        builder.pageType(num);
        builder.playMobType(playMobType);
        builder.importantForAccessibility(2);
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        commonHorizonConfigBuild.configProvider(AFLambdaS391S0000000_33.get$arr$(92));
        commonHorizonParams.setConfig(commonHorizonConfigBuild);
        this.LIZLLL = new CommonHorizonView(slidesPhotosContainer, commonHorizonParams);
        EventBusWrapper.register(this);
        if (MemoryLeakLegacyRepairExperiment.LIZ() && fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Xkc
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        destroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void destroy() {
                    EventBusWrapper.unregister(this.a);
                }
            });
        }
        CommonHorizonView commonHorizonView = this.LIZLLL;
        if (commonHorizonView != null) {
            commonHorizonView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Xju
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    EventBusWrapper.register(this.a);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View p0) {
                    String aid;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(' ');
                    Aweme aweme = this.a.LJ;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append(" onViewDetachedFromWindow");
                    StringBuilderCache.release(sb);
                    Aweme aweme2 = this.a.LJ;
                    if (aweme2 != null && aweme2.isAd()) {
                        C1660070tBy c1660070tBy = this.a;
                        c1660070tBy.LJIIJJI(c1660070tBy.LJIILL);
                    } else {
                        this.a.LJIIJJI(0);
                    }
                    EventBusWrapper.unregister(this.a);
                }
            });
        }
        CommonHorizonView commonHorizonView2 = this.LIZLLL;
        if (commonHorizonView2 != null) {
            commonHorizonView2.addImageLoadListener(new HorizonImageLoadListener() { // from class: X.0tC1
                @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
                public final void onBlurHashCompleted(C1664360tIt params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                }

                @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
                public final void onStarted(int i2) {
                    String aid;
                    C1660070tBy c1660070tBy = this.a;
                    if (!c1660070tBy.LJII) {
                        Aweme aweme = c1660070tBy.LJ;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        C431801fN.LIZJ(aid, SearchVideoPlayExperienceState.ALBUM_START_LOAD, MapsKt__MapsKt.hashMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "album_display_cost"), TuplesKt.to("card_business_type", UGCMonitor.TYPE_PHOTO), TuplesKt.to("is_lynx_card", "0")));
                    }
                }

                @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
                public final void onFailed(HorizonImageLoadParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (!this.a.LJII) {
                        String aid = params.getAid();
                        SearchVideoPlayExperienceState searchVideoPlayExperienceState = SearchVideoPlayExperienceState.ALBUM_LOAD_SUCCESS;
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("first_image_duration", String.valueOf(params.getDuration()));
                        String str = "0";
                        pairArr[1] = TuplesKt.to("image_load_success", "0");
                        String errorMsg = params.getErrorMsg();
                        if (errorMsg == null) {
                            errorMsg = "";
                        }
                        pairArr[2] = TuplesKt.to("image_load_failed_msg", errorMsg);
                        if (params.isCache()) {
                            str = ProfileManager.VERSION;
                        }
                        pairArr[3] = TuplesKt.to("hit_cache", str);
                        C431801fN.LIZJ(aid, searchVideoPlayExperienceState, MapsKt__MapsKt.hashMapOf(pairArr));
                        this.a.LJII = true;
                    }
                }

                @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
                public final void onCompleted(HorizonImageLoadParams params) {
                    Integer numValueOf;
                    List<ImageUrlStruct> list;
                    Intrinsics.checkNotNullParameter(params, "params");
                    C1660070tBy c1660070tBy = this.a;
                    if (!c1660070tBy.LJII) {
                        String aid = params.getAid();
                        SearchVideoPlayExperienceState searchVideoPlayExperienceState = SearchVideoPlayExperienceState.ALBUM_LOAD_SUCCESS;
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("first_image_duration", String.valueOf(params.getDuration()));
                        String str = ProfileManager.VERSION;
                        pairArr[1] = TuplesKt.to("image_load_success", ProfileManager.VERSION);
                        Aweme aweme = c1660070tBy.LJ;
                        if (aweme != null && (list = aweme.images) != null) {
                            numValueOf = Integer.valueOf(list.size());
                        } else {
                            numValueOf = null;
                        }
                        pairArr[2] = TuplesKt.to("total_image_count", String.valueOf(numValueOf));
                        if (!params.isCache()) {
                            str = "0";
                        }
                        pairArr[3] = TuplesKt.to("hit_cache", str);
                        C431801fN.LIZJ(aid, searchVideoPlayExperienceState, MapsKt__MapsKt.hashMapOf(pairArr));
                        this.a.LJII = true;
                    }
                    C1660070tBy c1660070tBy2 = this.a;
                    if (!c1660070tBy2.LJIIJJI && params.LJ == c1660070tBy2.LJIIL) {
                        c1660070tBy2.LJIIJJI = true;
                        InterfaceC1660120tC3 interfaceC1660120tC3 = c1660070tBy2.LJIILIIL;
                        if (interfaceC1660120tC3 != null) {
                            interfaceC1660120tC3.LIZ();
                        }
                    }
                }
            });
        }
    }

    public final void LIZIZ(Aweme aweme, HashMap<String, String> searchParams, HorizonScaleType scaleType, boolean z, boolean z2, long j, boolean z3, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        System.currentTimeMillis();
        this.LJ = aweme;
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.SEARCH);
        builder.clipPlayDuration(this.LJIIIZ);
        builder.scrollAnimationDuration(PhotosService.LIZIZ.getSlidesPhotoScrollAnimationDuration(this.LJ, this.LJIIJ));
        builder.progressInterval(j);
        builder.autoPlay(z3);
        builder.dragEnabled(z);
        boolean z4 = false;
        builder.pinchEnabled(false);
        builder.stopByDrag(z2);
        builder.showStickerTag(false);
        builder.enableLoopPlay(true);
        builder.enterForceMobSlide(true);
        builder.scaleType(scaleType);
        builder.pageType(this.LIZ);
        builder.playMobType(this.LIZIZ);
        builder.initPosition(i);
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        this.LJIILL = i;
        Aweme aweme2 = this.LJ;
        if (aweme2 != null && aweme2.isImageBeat) {
            if (aweme2.isImageBeat) {
                z4 = true;
            }
            commonHorizonConfigBuild.setUseMusicBeatsDriver(z4);
        }
        this.LJIJ.setPlayerContext(this.LJI);
        CommonHorizonView commonHorizonView = this.LIZLLL;
        if (commonHorizonView != null) {
            commonHorizonView.setConfig(commonHorizonConfigBuild);
        }
        CommonHorizonView commonHorizonView2 = this.LIZLLL;
        if (commonHorizonView2 != null) {
            commonHorizonView2.setIsSelected(true);
        }
        CommonHorizonModel commonHorizonModel = new CommonHorizonModel(this.LJ, null, 6);
        SearchAlbumModelData searchAlbumModelData = new SearchAlbumModelData();
        searchAlbumModelData.setSearchParams(searchParams);
        searchAlbumModelData.LIZIZ = this.LIZJ;
        commonHorizonModel.putBizData("com.ss.android.ugc.aweme.photo.SearchAlbumModelData", searchAlbumModelData);
        CommonHorizonView commonHorizonView3 = this.LIZLLL;
        if (commonHorizonView3 != null) {
            commonHorizonView3.bind(commonHorizonModel);
        }
        System.currentTimeMillis();
    }
}
