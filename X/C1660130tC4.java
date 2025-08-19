package X;

import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.api.spv.model.ScaleType;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosConfig;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosModel;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Deprecated(message = "重构实验中,请同步修改[SearchCommodityHorizonPhotosAlbumView]")
/* renamed from: X.0tC4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660130tC4 implements WeakHandler.IHandler {
    public final Integer a;
    public final PlayMobType b;
    public final ISlidesPhotosView c;
    public Aweme d;
    public InterfaceC1661720tEd e;
    public final Lazy f;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C861580XkH event) {
        String aid;
        Integer numValueOf;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoEvent: aid=");
        Aweme aweme2 = this.d;
        String aid2 = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" eventAid=");
        sb.append(event.LIZIZ);
        sb.append(" sPos=");
        Aweme aweme3 = this.d;
        if (aweme3 != null) {
            numValueOf = Integer.valueOf(aweme3.getSearchPosition());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" curPos=");
        sb.append(event.LIZJ);
        StringBuilderCache.release(sb);
        Aweme aweme4 = this.d;
        String str = event.LIZIZ;
        if (aweme4 != null) {
            aid2 = aweme4.getAid();
        }
        if (Intrinsics.areEqual(str, aid2) && (aweme = this.d) != null && event.LIZLLL == aweme.getSearchPosition()) {
            System.currentTimeMillis();
            ISlidesPhotosView iSlidesPhotosView = this.c;
            if (iSlidesPhotosView != null) {
                iSlidesPhotosView.reset(event.LIZJ, 0L);
            }
            ISlidesPhotosView iSlidesPhotosView2 = this.c;
            if (iSlidesPhotosView2 != null) {
                iSlidesPhotosView2.startLoop(false, false);
            }
            System.currentTimeMillis();
            Object stickyEvent = EventBus.getDefault().getStickyEvent(C861580XkH.class);
            if (stickyEvent != null) {
                EventBus.getDefault().removeStickyEvent(stickyEvent);
            }
        }
    }

    public C1660130tC4(ViewGroup slidesPhotosContainer, Fragment fragment, int i, int i2) {
        PlayMobType playMobType = PlayMobType.NONE;
        Intrinsics.checkNotNullParameter(slidesPhotosContainer, "slidesPhotosContainer");
        Intrinsics.checkNotNullParameter(playMobType, "playMobType");
        this.a = null;
        this.b = playMobType;
        SlidesPhotosConfig.Builder builder = new SlidesPhotosConfig.Builder();
        builder.enterFrom(2);
        builder.photoPlayDuration(2500L);
        builder.scrollAnimationDuration(PhotosService.LIZIZ.getSlidesPhotoScrollAnimationDuration(this.d, 1000L));
        builder.width(i);
        builder.height(i2);
        builder.autoPlay(true);
        builder.stopByDrag(false);
        builder.dragEnabled(false);
        builder.pinchEnabled(false);
        builder.showStickerTag(false);
        builder.enableLoopPlay(true);
        builder.pageType(null);
        builder.playMobType(playMobType);
        builder.importantForAccessibility(2);
        SlidesPhotosConfig slidesPhotosConfigBuild = builder.build();
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        SlidesPhotosView slidesPhotosViewLJJIJ = iSearchBusinessServiceLIZIZ != null ? iSearchBusinessServiceLIZIZ.LJJIJ(slidesPhotosContainer, fragment, slidesPhotosConfigBuild) : null;
        this.c = slidesPhotosViewLJJIJ;
        EventBusWrapper.register(this);
        if (slidesPhotosViewLJJIJ != null) {
            slidesPhotosViewLJJIJ.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YNT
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
                    Aweme aweme = this.a.d;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append(" onViewDetachedFromWindow");
                    StringBuilderCache.release(sb);
                    ISlidesPhotosView iSlidesPhotosView = this.a.c;
                    if (iSlidesPhotosView != null) {
                        iSlidesPhotosView.reset(0, 0L);
                    }
                    EventBusWrapper.unregister(this.a);
                }
            });
            slidesPhotosViewLJJIJ.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0tC5
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i3) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i3, float f, int i4) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i3) {
                    this.a.getClass();
                }
            });
        }
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 294));
    }

    public static void LIZ(C1660130tC4 c1660130tC4, Aweme aweme, int i, int i2, HashMap searchParams) {
        ScaleType scaleType = ScaleType.AUTO_MODE;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        System.currentTimeMillis();
        SlidesPhotosConfig.Builder builder = new SlidesPhotosConfig.Builder();
        builder.enterFrom(2);
        builder.photoPlayDuration(2500L);
        builder.scrollAnimationDuration(PhotosService.LIZIZ.getSlidesPhotoScrollAnimationDuration(c1660130tC4.d, 1000L));
        builder.width(i);
        builder.height(i2);
        builder.autoPlay(true);
        builder.dragEnabled(false);
        builder.pinchEnabled(false);
        builder.stopByDrag(false);
        builder.showStickerTag(false);
        builder.enableLoopPlay(true);
        builder.scaleType(scaleType);
        builder.pageType(c1660130tC4.a);
        builder.playMobType(c1660130tC4.b);
        SlidesPhotosConfig slidesPhotosConfigBuild = builder.build();
        c1660130tC4.d = aweme;
        slidesPhotosConfigBuild.setPlayerContext(c1660130tC4.e);
        ISlidesPhotosView iSlidesPhotosView = c1660130tC4.c;
        if (iSlidesPhotosView != null) {
            iSlidesPhotosView.setSlidesPhotosConfig(slidesPhotosConfigBuild);
        }
        SlidesPhotosModel slidesPhotosModel = new SlidesPhotosModel(c1660130tC4.d);
        slidesPhotosModel.setSearchParams(searchParams);
        ISlidesPhotosView iSlidesPhotosView2 = c1660130tC4.c;
        if (iSlidesPhotosView2 != null) {
            iSlidesPhotosView2.bind(slidesPhotosModel);
        }
        System.currentTimeMillis();
    }
}
