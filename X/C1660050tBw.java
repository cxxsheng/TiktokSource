package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660050tBw {
    public static final /* synthetic */ int LJI = 0;
    public final Integer LIZ;
    public final CommonHorizonView LIZIZ;
    public Aweme LIZJ;
    public IPlayerContext LIZLLL;
    public final PlayMobType LJ;
    public final CommonHorizonParams LJFF;

    public final CommonHorizonConfig LIZ(boolean z, HorizonScaleType horizonScaleType) {
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.FEED);
        builder.clipPlayDuration(2500L);
        builder.scrollAnimationDuration(PhotosService.LIZIZ.getSlidesPhotoScrollAnimationDuration(this.LIZJ, 1000L));
        builder.progressInterval(300L);
        builder.autoPlay(true);
        builder.dragEnabled(true);
        builder.pinchEnabled(false);
        builder.showStickerTag(true);
        builder.enableLoopPlay(true);
        builder.enterForceMobSlide(true);
        builder.stopByDrag(false);
        builder.scaleType(horizonScaleType);
        builder.pageType(this.LIZ);
        builder.playMobType(this.LJ);
        builder.showInnerProgressBar(z);
        builder.setBackground(Integer.valueOf(R.color.__res_0x7f0603d9));
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        commonHorizonConfigBuild.LJJIL = ViewLeakFixV3.LIZ();
        return commonHorizonConfigBuild;
    }

    public C1660050tBw(ViewGroup slidesPhotosContainer, Fragment fragment, Integer num, String str) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(slidesPhotosContainer, "slidesPhotosContainer");
        this.LIZ = num;
        this.LJ = PlayMobType.DRIVEN;
        CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
        commonHorizonParams.setFragment(fragment);
        commonHorizonParams.setLifecycleOwner(fragment);
        commonHorizonParams.setEventType(str);
        this.LJFF = commonHorizonParams;
        CommonHorizonConfig commonHorizonConfigLIZ = LIZ(true, HorizonScaleType.CENTER_CROP);
        commonHorizonConfigLIZ.configProvider(AFLambdaS391S0000000_33.get$arr$(93));
        commonHorizonParams.setConfig(commonHorizonConfigLIZ);
        CommonHorizonView commonHorizonView = new CommonHorizonView(slidesPhotosContainer, commonHorizonParams);
        this.LIZIZ = commonHorizonView;
        EventBusWrapper.register(this);
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0jmW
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
        commonHorizonView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0kAc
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
                sb.append("Story2HorizonSlidesPlayer: ");
                Aweme aweme = this.a.LIZJ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                sb.append(" onViewDetachedFromWindow");
                StringBuilderCache.release(sb);
                EventBusWrapper.unregister(this.a);
            }
        });
    }
}
