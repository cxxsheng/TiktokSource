package X;

import Y.AObjectS144S0100000_4;
import Y.AObserverS235S0100000_1;
import Y.AObserverS259S0100000_29;
import Y.ASListenerS19S0100000_29;
import android.app.Activity;
import android.content.Context;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.memories.data.IThumbnailFling;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.player.MemoriesPlayerView;
import com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesHolder;
import com.ss.android.ugc.aweme.memories.player.model.MemoriesFeedParams;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryOptimize;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryWhiteSelectedBGEnable;
import com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesAdapter;
import com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder;
import com.ss.android.ugc.aweme.memories.ui.gallery.GalleryThumbnailView;
import com.ss.android.ugc.aweme.memories.ui.gallery.GalleryZoomLayoutManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0m5T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386960m5T implements QIPresenter, InterfaceC1386740m57 {
    public final C1386990m5W A;
    public final C1386980m5V B;
    public final ASListenerS19S0100000_29 C;
    public final MemoriesHolder a;
    public final Function0<Unit> b;
    public final Function0<Unit> c;
    public boolean d;
    public GalleryThumbnailView e;
    public View f;
    public MemoriesAdapter g;
    public GalleryZoomLayoutManager h;
    public View i;
    public TextView j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public Context f3299m;
    public Fragment n;
    public FeedPlayerContext o;
    public int p;
    public boolean q;
    public Aweme r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public MemoriesPlayerView f3300t;
    public int u;
    public final boolean v;
    public final LaunchConfig w;
    public CoroutineScope x;
    public final C1386970m5U y;
    public final C1386950m5S z;

    @Override // X.InterfaceC1386730m56
    public final void LJJJJJL(Memento memento) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLLLIIIILLL(String str) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLZIL(int i, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.q;
    }

    public final void LJ() {
        View view;
        if (PastMemoryWhiteSelectedBGEnable.LIZ() && (view = this.f) != null) {
            view.setVisibility(0);
        }
    }

    public final void LIZLLL() {
        MemoriesAdapter memoriesAdapter = this.g;
        if (memoriesAdapter != null) {
            memoriesAdapter.LLLLJI(true);
        }
        GalleryThumbnailView galleryThumbnailView = this.e;
        if (galleryThumbnailView != null) {
            galleryThumbnailView.setVisibility(8);
        }
        View view = this.f;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1386750m58
    public final void b() {
        C1387700m6f.LIZ("memories MemoriesThumbnailUIPresenter:onMementoDataLoaded");
        this.d = !MemoriesDataCenter.LIZLLL(null).isEmpty();
        LIZIZ();
        if (LIZ()) {
            LIZJ(4);
        }
    }

    public final boolean LIZ() {
        boolean zHasMore = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService().hasMore();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("memories MemoriesThumbnailUIPresenter:hasMore=");
        sb.append(zHasMore);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        return zHasMore;
    }

    @Override // X.InterfaceC1386730m56
    public final void LLFII() {
        C1387700m6f.LIZ("memories MemoriesThumbnailUIPresenter:onMementoDataRemovedFromDeleteCheck");
        if (this.g == null || this.e == null) {
            return;
        }
        if (MemoriesDataCenter.LIZLLL(null).isEmpty()) {
            LIZLLL();
            return;
        }
        GalleryThumbnailView galleryThumbnailView = this.e;
        Intrinsics.checkNotNull(galleryThumbnailView);
        galleryThumbnailView.setVisibility(0);
        LJ();
        MemoriesAdapter memoriesAdapter = this.g;
        if (memoriesAdapter != null) {
            memoriesAdapter.setData(MemoriesDataCenter.LIZLLL(null));
        }
        MemoriesDataCenter.LJI(3, 0, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void unbind() {
        if (!this.q) {
            return;
        }
        this.q = false;
        GalleryZoomLayoutManager galleryZoomLayoutManager = this.h;
        if (galleryZoomLayoutManager != null) {
            galleryZoomLayoutManager.LJIJJ();
        }
        MemoriesDataCenter.LJIIIIZZ(this);
        this.c.invoke();
        CoroutineScope coroutineScope = this.x;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.x = null;
    }

    public final void LIZIZ() {
        Fragment fragment;
        C1387700m6f.LIZ("memories MemoriesThumbnailUIPresenter:initialList");
        Context context = this.f3299m;
        if (context != null) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (!((Activity) context).isFinishing()) {
                Context context2 = this.f3299m;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                if (!((Activity) context2).isDestroyed() && (fragment = this.n) != null && !fragment.isDetached()) {
                    if (this.g == null) {
                        C1387700m6f.LIZ("memories MemoriesThumbnailUIPresenter:initList");
                        if (this.f3299m != null) {
                            GalleryThumbnailView galleryThumbnailView = this.e;
                            Intrinsics.checkNotNull(galleryThumbnailView);
                            galleryThumbnailView.setVisibility(0);
                            Context context3 = this.f3299m;
                            Intrinsics.checkNotNull(context3);
                            this.g = new MemoriesAdapter(context3, 0);
                            Context context4 = this.f3299m;
                            Intrinsics.checkNotNull(context4);
                            GalleryZoomLayoutManager galleryZoomLayoutManager = new GalleryZoomLayoutManager(context4);
                            this.h = galleryZoomLayoutManager;
                            galleryZoomLayoutManager.LJIJJ();
                            GalleryZoomLayoutManager galleryZoomLayoutManager2 = this.h;
                            if (galleryZoomLayoutManager2 != null) {
                                galleryZoomLayoutManager2.LJIILLIIL(this.e);
                            }
                            GalleryZoomLayoutManager galleryZoomLayoutManager3 = this.h;
                            if (galleryZoomLayoutManager3 != null) {
                                galleryZoomLayoutManager3.k = this.z;
                            }
                            MemoriesAdapter memoriesAdapter = this.g;
                            Intrinsics.checkNotNull(memoriesAdapter);
                            memoriesAdapter.b = this.y;
                            if (!PastMemoryOptimize.LIZ()) {
                                GalleryZoomLayoutManager galleryZoomLayoutManager4 = this.h;
                                if (galleryZoomLayoutManager4 != null) {
                                    galleryZoomLayoutManager4.j = this.B;
                                }
                            } else {
                                GalleryZoomLayoutManager galleryZoomLayoutManager5 = this.h;
                                if (galleryZoomLayoutManager5 != null) {
                                    galleryZoomLayoutManager5.j = this.A;
                                }
                            }
                            GalleryThumbnailView galleryThumbnailView2 = this.e;
                            if (galleryThumbnailView2 != null) {
                                galleryThumbnailView2.setAdapter(this.g);
                            }
                            GalleryThumbnailView galleryThumbnailView3 = this.e;
                            if (galleryThumbnailView3 != null) {
                                galleryThumbnailView3.addOnScrollListener(this.C);
                            }
                            GalleryThumbnailView galleryThumbnailView4 = this.e;
                            if (galleryThumbnailView4 != null) {
                                galleryThumbnailView4.setClipChildren(false);
                            }
                            GalleryThumbnailView galleryThumbnailView5 = this.e;
                            if (galleryThumbnailView5 != null) {
                                galleryThumbnailView5.setHasFixedSize(true);
                            }
                        }
                    }
                    if (this.d) {
                        GalleryThumbnailView galleryThumbnailView6 = this.e;
                        Intrinsics.checkNotNull(galleryThumbnailView6);
                        galleryThumbnailView6.setVisibility(0);
                        LJ();
                        MemoriesAdapter memoriesAdapter2 = this.g;
                        if (memoriesAdapter2 != null) {
                            memoriesAdapter2.setData(MemoriesDataCenter.LIZLLL(null));
                        }
                        if (!MemoriesDataCenter.LIZLLL(null).isEmpty()) {
                            MemoriesDataCenter.LJII(0, 0, null, new Pair(0, 0));
                            return;
                        }
                        return;
                    }
                    LIZLLL();
                }
            }
        }
    }

    @Override // X.InterfaceC1386750m58
    public final void LLLLZ(List<Memento> appendList) {
        Intrinsics.checkNotNullParameter(appendList, "appendList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("memories MemoriesThumbnailUIPresenter:onMementoDataRangeAdded size=");
        sb.append(appendList.size());
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        MemoriesAdapter memoriesAdapter = this.g;
        if (memoriesAdapter == null) {
            return;
        }
        Intrinsics.checkNotNull(memoriesAdapter);
        memoriesAdapter.LLLLIL(appendList);
        if (LIZ()) {
            LIZJ(4);
        }
        if (!appendList.isEmpty()) {
            LJ();
        }
    }

    public final void LIZJ(final int i) {
        int itemCount;
        C1387700m6f.LIZ("memories MemoriesThumbnailUIPresenter:loadMore-start");
        GalleryThumbnailView galleryThumbnailView = this.e;
        if (galleryThumbnailView != null && galleryThumbnailView.getLayoutManager() != null && LIZ()) {
            GalleryThumbnailView galleryThumbnailView2 = this.e;
            Intrinsics.checkNotNull(galleryThumbnailView2);
            if (galleryThumbnailView2.getLayoutManager() instanceof GalleryZoomLayoutManager) {
                GalleryThumbnailView galleryThumbnailView3 = this.e;
                Intrinsics.checkNotNull(galleryThumbnailView3);
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) galleryThumbnailView3.getLayoutManager();
                Intrinsics.checkNotNull(linearLayoutManager);
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                MemoriesAdapter memoriesAdapter = this.g;
                if (memoriesAdapter != null) {
                    itemCount = memoriesAdapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (itemCount - iFindLastVisibleItemPosition < 20) {
                    C1387700m6f.LIZ("memories MemoriesThumbnailUIPresenter:loadMore-loading");
                    MemoriesAdapter memoriesAdapter2 = this.g;
                    if (memoriesAdapter2 != null) {
                        memoriesAdapter2.LLLLLLLZIL();
                    }
                    MemoriesPlayerView memoriesPlayerView = this.f3300t;
                    if (memoriesPlayerView != null) {
                        memoriesPlayerView.LJJJ(PlaceholderAweme.StatusType.DEFAULT);
                    }
                    IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService().loadMoreMemories(20, new WeakReference<>(new IMemoryLoadCallback() { // from class: X.0m5I
                        @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                        public final void onEmpty() {
                            C1387700m6f.LIZ("MemoriesPlayerPresenter fetch memory empty");
                            GalleryThumbnailView galleryThumbnailView4 = this.LIZ.e;
                            if (galleryThumbnailView4 != null && i == 1) {
                                Intrinsics.checkNotNull(galleryThumbnailView4);
                                Context context = galleryThumbnailView4.getContext();
                                GalleryThumbnailView galleryThumbnailView5 = this.LIZ.e;
                                Intrinsics.checkNotNull(galleryThumbnailView5);
                                CreativeStyleToastFactory.LIZJ(context, galleryThumbnailView5.getContext().getString(R.string.__res_0x7f1157a9));
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                        public final void onResult(List<? extends Memory> result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            C1387700m6f.LIZ("MemoriesPlayerPresenter fetch memory success");
                        }

                        @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            if (i != 1) {
                                MemoriesAdapter memoriesAdapter3 = this.LIZ.g;
                                if (memoriesAdapter3 != null) {
                                    memoriesAdapter3.LLLLLLLLLL();
                                }
                                MemoriesPlayerView memoriesPlayerView2 = this.LIZ.f3300t;
                                if (memoriesPlayerView2 != null) {
                                    memoriesPlayerView2.LJJJ(PlaceholderAweme.StatusType.NET_ERROR);
                                }
                            }
                            C1387700m6f.LIZ("MemoriesPlayerPresenter fetch memory onError");
                        }
                    }));
                }
            }
        }
    }

    public final void LJFF(GalleryThumbnailView galleryThumbnailView) {
        Object objCreateFailure;
        Object systemService;
        Vibrator vibrator;
        if (galleryThumbnailView == null) {
            try {
                Context context = this.f3299m;
                if (context != null) {
                    systemService = context.getSystemService("vibrator");
                } else {
                    systemService = null;
                }
                if (systemService instanceof Vibrator) {
                    vibrator = (Vibrator) systemService;
                } else {
                    vibrator = null;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    VibrationEffect vibrationEffectCreateOneShot = VibrationEffect.createOneShot(10L, 255);
                    if (vibrator != null) {
                        vibrator.vibrate(vibrationEffectCreateOneShot, (AudioAttributes) null);
                        return;
                    }
                    return;
                }
                if (vibrator != null) {
                    vibrator.vibrate(10L);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.pl.wid.mem9", "vib", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        try {
            objCreateFailure = Boolean.valueOf(galleryThumbnailView.performHapticFeedback(1, 2));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.pl.wid.mem9", "saf1per1hapfee", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        ((Boolean) objCreateFailure).booleanValue();
    }

    @Override // X.InterfaceC1386730m56
    public final void LLJJJJ(List awemes, boolean z) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
    }

    @Override // X.InterfaceC1386750m58
    public final void LJJLIIIJJIZ(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("memories MemoriesThumbnailUIPresenter:onMementoDataRemoved startPos=");
        sb.append(i);
        sb.append("; size=");
        sb.append(i2);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        if (this.g == null || this.e == null) {
            return;
        }
        if (MemoriesDataCenter.LIZLLL(null).isEmpty()) {
            LIZLLL();
            return;
        }
        GalleryThumbnailView galleryThumbnailView = this.e;
        Intrinsics.checkNotNull(galleryThumbnailView);
        int i3 = 0;
        galleryThumbnailView.setVisibility(0);
        LJ();
        MemoriesAdapter memoriesAdapter = this.g;
        Intrinsics.checkNotNull(memoriesAdapter);
        memoriesAdapter.LLLLLLL(i, i2);
        int i4 = i2 + i;
        int i5 = MemoriesDataCenter.LJ;
        if (i > i5 || i5 >= i4) {
            i3 = i5;
        }
        MemoriesDataCenter.LJI(3, i3, null);
    }

    @Override // com.ss.android.ugc.aweme.memories.data.IThumbnailFling
    public final void LJLJJL(Pair<Integer, Integer> curAwemePos, int i, IThumbnailFling.FlingStatus status) {
        Intrinsics.checkNotNullParameter(curAwemePos, "curAwemePos");
        Intrinsics.checkNotNullParameter(status, "status");
        if (status != IThumbnailFling.FlingStatus.END) {
            LJFF(this.e);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, View view, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        Activity activityP;
        FragmentActivity fragmentActivity;
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        VideoItemParams videoItemParams2;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(view, "view");
        C1387700m6f.LIZ("memories MemoriesThumbnailUIPresenter:bind");
        boolean z = qModel instanceof VideoItemParams;
        MemoriesPlayerView memoriesPlayerView = null;
        if (z && (videoItemParams2 = (VideoItemParams) qModel) != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null) {
            this.n = interfaceC1659530tB6.getFragmentP();
            this.o = interfaceC1659530tB6.feedPlayerContext();
            IFeedViewHolder currentViewHolderP2 = interfaceC1659530tB6.getCurrentViewHolderP();
            if (currentViewHolderP2 != null) {
                aweme = currentViewHolderP2.getAweme();
            } else {
                aweme = null;
            }
            this.r = aweme;
        }
        this.x = CoroutineScopeKt.MainScope();
        this.q = true;
        MemoriesDataCenter.LJ(this);
        if (z && (videoItemParams = (VideoItemParams) qModel) != null) {
            InterfaceC1659530tB6 interfaceC1659530tB62 = videoItemParams.mFeedContext;
            if (interfaceC1659530tB62 != null) {
                activityP = interfaceC1659530tB62.getActivityP();
            } else {
                activityP = null;
            }
            if (activityP instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activityP;
            } else {
                fragmentActivity = null;
            }
            if (!this.s && fragmentActivity != null && !fragmentActivity.isFinishing()) {
                InterfaceC1659530tB6 interfaceC1659530tB63 = videoItemParams.mFeedContext;
                if (interfaceC1659530tB63 != null && (currentViewHolderP = interfaceC1659530tB63.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null) {
                    feedVM.f6.observe(fragmentActivity, new AObserverS235S0100000_1(view, 29));
                    BaseFeedPlayerView baseFeedPlayerViewLJIILIIL = this.a.LJIILIIL();
                    if (baseFeedPlayerViewLJIILIIL instanceof MemoriesPlayerView) {
                        memoriesPlayerView = (MemoriesPlayerView) baseFeedPlayerViewLJIILIIL;
                    }
                    this.f3300t = memoriesPlayerView;
                    feedVM.h6.observe(fragmentActivity, new AObserverS259S0100000_29(this, 113));
                    feedVM.getMemoriesShowLoadingEvent().observe(fragmentActivity, new AObserverS259S0100000_29(this, 114));
                }
                FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                String eventType = videoItemParams.getEventType();
                if (eventType == null) {
                    eventType = "";
                }
                IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(fragmentActivity, eventType);
                if (pinchViewModel != null) {
                    pinchViewModel.TI0(this.n, new AObjectS144S0100000_4(view, 245));
                }
                this.s = true;
            }
            View view2 = this.i;
            if (view2 != null) {
                ViewExtensionFunctionsKt.onDebounceClick(500L, view2, new ALambdaS502S0200000_29(this, fragmentActivity, 50));
            }
        }
        this.b.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f0  */
    @Override // X.InterfaceC1386740m57
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(int r16, final int r17, kotlin.Pair r18) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1386960m5T.m(int, int, kotlin.Pair):void");
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0m5U] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0m5S] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0m5W] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0m5V] */
    public C1386960m5T(MemoriesHolder memoriesHolder, VideoViewHolderProducerParams params, Function0<Unit> onBind, Function0<Unit> onUnbind) {
        MemoriesFeedParams memoriesFeedParams;
        Intrinsics.checkNotNullParameter(memoriesHolder, "memoriesHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onBind, "onBind");
        Intrinsics.checkNotNullParameter(onUnbind, "onUnbind");
        this.a = memoriesHolder;
        this.b = onBind;
        this.c = onUnbind;
        UIUtils.dip2Px(4.0f);
        this.k = UIUtils.dip2Px(10.0f);
        this.l = UIUtils.dip2Px(12.0f);
        UIUtils.dip2Px(38.0f);
        this.v = C0QX2.LIZ(C2268221DjV.LIZIZ());
        FeedParam feedParamP = params.LIZLLL.getFeedParamP();
        LaunchConfig launchConfig = null;
        if ((feedParamP instanceof MemoriesFeedParams) && (memoriesFeedParams = (MemoriesFeedParams) feedParamP) != null) {
            launchConfig = memoriesFeedParams.getLaunchConfig();
        }
        this.w = launchConfig;
        this.y = new InterfaceC674680QRr() { // from class: X.0m5U
            @Override // X.InterfaceC674680QRr
            public final void LIZ(int i, MemoriesBaseViewHolder memoriesBaseViewHolder) {
                C1386960m5T c1386960m5T = this.LIZ;
                if (c1386960m5T.u != 0) {
                    return;
                }
                Boolean boolValueOf = null;
                c1386960m5T.LJFF(null);
                GalleryZoomLayoutManager galleryZoomLayoutManager = this.LIZ.h;
                Intrinsics.checkNotNull(galleryZoomLayoutManager);
                if (galleryZoomLayoutManager.c == i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MemoriesThumbnailUIPresenter onItemClick: ");
                    sb.append(this.LIZ.r);
                    sb.append(' ');
                    C1386960m5T c1386960m5T2 = this.LIZ;
                    FeedPlayerContext feedPlayerContext = c1386960m5T2.o;
                    if (feedPlayerContext != null) {
                        boolValueOf = Boolean.valueOf(feedPlayerContext.LJIJJLI(c1386960m5T2.r));
                    }
                    sb.append(boolValueOf);
                    StringBuilderCache.release(sb);
                    return;
                }
                if (this.LIZ.p != i) {
                    MemoriesDataCenter.LJI(0, i, null);
                }
                C1386960m5T c1386960m5T3 = this.LIZ;
                c1386960m5T3.p = i;
                GalleryThumbnailView galleryThumbnailView = c1386960m5T3.e;
                if (galleryThumbnailView == null) {
                    return;
                }
                galleryThumbnailView.smoothScrollToPosition(i);
            }
        };
        this.z = new InterfaceC2289691Ed2() { // from class: X.0m5S
            @Override // X.InterfaceC2289691Ed2
            public final void LIZ(int i, boolean z) {
                IThumbnailFling.FlingStatus flingStatus;
                if (z) {
                    flingStatus = IThumbnailFling.FlingStatus.FLINGING;
                } else {
                    flingStatus = IThumbnailFling.FlingStatus.END;
                }
                MemoriesDataCenter.LJI(0, i, flingStatus);
            }

            @Override // X.InterfaceC2289691Ed2
            public final void LIZIZ(View view, int i) {
                Integer numValueOf;
                if (view == null) {
                    return;
                }
                if (this.LIZ.v) {
                    view.performAccessibilityAction(64, null);
                    view.sendAccessibilityEvent(32768);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h6_res_0x7f0aacae);
                MemoriesAdapter memoriesAdapter = this.LIZ.g;
                if (memoriesAdapter != null) {
                    numValueOf = Integer.valueOf(memoriesAdapter.getItemViewType(i));
                } else {
                    numValueOf = null;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTranslationX() == 0.0f && (numValueOf == null || (numValueOf.intValue() != -2 && numValueOf.intValue() != -1 && numValueOf.intValue() != -3))) {
                    this.LIZ.getClass();
                }
                if (this.LIZ.p != i) {
                    MemoriesDataCenter.LJI(0, i, null);
                }
                this.LIZ.p = i;
            }
        };
        this.A = new InterfaceC1387010m5Y() { // from class: X.0m5W
            @Override // X.InterfaceC1387010m5Y
            public final void LIZ(View view, float f) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h6_res_0x7f0aacae);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h4_res_0x7f0aacac);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h9_res_0x7f0aacb1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h5_res_0x7f0aacad);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0go_res_0x7f0aac71);
                float fAbs = Math.abs(f);
                Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag(R.id.zyh);
                if (tag != null && Intrinsics.areEqual(tag, Boolean.TRUE)) {
                    float f2 = this.LIZ.k * f;
                    float f3 = (1 + 0.25f) - (0.25f * fAbs);
                    view.setScaleX(f3);
                    view.setScaleY(f3);
                    view.setTranslationX(f2);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(fAbs);
                    }
                } else {
                    float f4 = this.LIZ.k * f;
                    float f5 = (1 + 0.25f) - (0.25f * fAbs);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(fAbs);
                    }
                    view.setScaleX(f5);
                    view.setScaleY(f5);
                    view.setTranslationX(f4);
                }
                view.invalidate();
            }
        };
        this.B = new InterfaceC1387010m5Y() { // from class: X.0m5V
            @Override // X.InterfaceC1387010m5Y
            public final void LIZ(View view, float f) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h6_res_0x7f0aacae);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h4_res_0x7f0aacac);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h5_res_0x7f0aacad);
                float fAbs = Math.abs(f);
                Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getTag(R.id.zyh);
                if (PastMemoryWhiteSelectedBGEnable.LIZ()) {
                    if (tag != null && Intrinsics.areEqual(tag, Boolean.TRUE)) {
                        float f2 = this.LIZ.l * f;
                        float f3 = 1;
                        float f4 = (f3 + 0.42105263f) - (0.42105263f * fAbs);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(f4);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setScaleY((f3 + 0.18181819f) - (0.18181819f * fAbs));
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setScaleX((f3 / f4) * ((f3 + 0.57575756f) - (0.57575756f * fAbs)));
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleY(f4 * 0.7f);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationX(f2);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setTranslationX((-2) * (f3 - fAbs));
                    } else {
                        float f5 = this.LIZ.l * f;
                        float f6 = 1;
                        float f7 = (f6 + 0.4473684f) - (0.4473684f * fAbs);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(f7);
                        float f8 = (f6 + 0.57575756f) - (fAbs * 0.57575756f);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleY(f8);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleX((f6 / f7) * f8);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationX(f5);
                    }
                } else if (tag != null && Intrinsics.areEqual(tag, Boolean.TRUE)) {
                    float f9 = this.LIZ.l * f;
                    float f10 = (1 + 0.33f) - (fAbs * 0.33f);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleY(0.7f * f10);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(f10);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationX(f9);
                } else {
                    float f11 = this.LIZ.l * f;
                    float f12 = (1 + 0.33f) - (fAbs * 0.33f);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleY(f12);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(f12);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationX(f11);
                }
                view.invalidate();
            }
        };
        this.C = new ASListenerS19S0100000_29(this, 11);
    }
}
