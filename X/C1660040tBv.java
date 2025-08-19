package X;

import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.photo.SearchAlbumModelData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0tBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660040tBv implements WeakHandler.IHandler {
    public final Integer a;
    public final PlayMobType b;
    public final CommonHorizonView c;
    public Aweme d;
    public IPlayerContext e;
    public final CommonHorizonParams f;
    public final Lazy g;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C861580XkH event) {
        String aid;
        Integer numValueOf;
        String aid2;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoEvent: aid=");
        Aweme aweme2 = this.d;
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
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(str, aid2) && (aweme = this.d) != null && event.LIZLLL == aweme.getSearchPosition()) {
            System.currentTimeMillis();
            CommonHorizonView commonHorizonView = this.c;
            if (commonHorizonView != null) {
                IPlayController.DefaultImpls.reset$default(commonHorizonView, event.LIZJ, 0L, 2, null);
            }
            CommonHorizonView commonHorizonView2 = this.c;
            if (commonHorizonView2 != null) {
                IPlayController.DefaultImpls.startLoop$default(commonHorizonView2, false, 1, null);
            }
            System.currentTimeMillis();
            Object stickyEvent = EventBus.getDefault().getStickyEvent(C861580XkH.class);
            if (stickyEvent != null) {
                EventBus.getDefault().removeStickyEvent(stickyEvent);
            }
        }
    }

    public C1660040tBv(ViewGroup slidesPhotosContainer, Fragment fragment) {
        PlayMobType playMobType = PlayMobType.NONE;
        Intrinsics.checkNotNullParameter(slidesPhotosContainer, "slidesPhotosContainer");
        Intrinsics.checkNotNullParameter(playMobType, "playMobType");
        this.a = null;
        this.b = playMobType;
        CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
        commonHorizonParams.setFragment(fragment);
        commonHorizonParams.setLifecycleOwner(fragment);
        commonHorizonParams.setEventType("general_search");
        this.f = commonHorizonParams;
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.SEARCH);
        builder.clipPlayDuration(2500L);
        builder.scrollAnimationDuration(PhotosService.LIZIZ.getSlidesPhotoScrollAnimationDuration(this.d, 1000L));
        builder.autoPlay(true);
        builder.stopByDrag(false);
        builder.dragEnabled(false);
        builder.pinchEnabled(false);
        builder.showStickerTag(false);
        builder.enableLoopPlay(true);
        builder.pageType(null);
        builder.playMobType(playMobType);
        builder.importantForAccessibility(2);
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        commonHorizonConfigBuild.configProvider(AFLambdaS391S0000000_33.get$arr$(91));
        commonHorizonParams.setConfig(commonHorizonConfigBuild);
        CommonHorizonView commonHorizonView = new CommonHorizonView(slidesPhotosContainer, commonHorizonParams);
        this.c = commonHorizonView;
        EventBusWrapper.register(this);
        commonHorizonView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YNU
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
                CommonHorizonView commonHorizonView2 = this.a.c;
                if (commonHorizonView2 != null) {
                    IPlayController.DefaultImpls.reset$default(commonHorizonView2, 0, 0L, 2, null);
                }
                EventBusWrapper.unregister(this.a);
            }
        });
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 293));
    }

    public static void LIZ(C1660040tBv c1660040tBv, Aweme aweme, HashMap searchParams) {
        HorizonScaleType scaleType = HorizonScaleType.AUTO_MODE;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        System.currentTimeMillis();
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.SEARCH);
        builder.clipPlayDuration(2500L);
        builder.scrollAnimationDuration(PhotosService.LIZIZ.getSlidesPhotoScrollAnimationDuration(c1660040tBv.d, 1000L));
        builder.autoPlay(true);
        builder.dragEnabled(false);
        builder.pinchEnabled(false);
        builder.stopByDrag(false);
        builder.showStickerTag(false);
        builder.enableLoopPlay(true);
        builder.scaleType(scaleType);
        builder.pageType(c1660040tBv.a);
        builder.playMobType(c1660040tBv.b);
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        c1660040tBv.d = aweme;
        c1660040tBv.f.setPlayerContext(c1660040tBv.e);
        CommonHorizonView commonHorizonView = c1660040tBv.c;
        if (commonHorizonView != null) {
            commonHorizonView.setConfig(commonHorizonConfigBuild);
        }
        CommonHorizonModel commonHorizonModel = new CommonHorizonModel(c1660040tBv.d, null, 6);
        SearchAlbumModelData searchAlbumModelData = new SearchAlbumModelData();
        searchAlbumModelData.setSearchParams(searchParams);
        commonHorizonModel.putBizData("com.ss.android.ugc.aweme.photo.SearchAlbumModelData", searchAlbumModelData);
        CommonHorizonView commonHorizonView2 = c1660040tBv.c;
        if (commonHorizonView2 != null) {
            commonHorizonView2.bind(commonHorizonModel);
        }
        System.currentTimeMillis();
    }
}
