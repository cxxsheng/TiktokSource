package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.android.ec.model.response.ECCommentVideo;
import com.bytedance.android.ec.model.video.UrlModel;
import com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.ECVideoModel;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.api.video.IECVideoView;
import com.bytedance.android.shopping.api.video.ScaleType;
import com.bytedance.android.shopping.api.video.SelectBitrateResolutionStrategy;
import com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig;
import com.bytedance.android.shopping.api.video.VideoModelConvertor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E4D, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E4D extends SlcRoundFrameLayout {
    public ViewGroup c;
    public ECStatusView d;
    public SimpleDraweeView e;
    public SimpleDraweeView f;
    public ECVideoPlayerView g;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void LIZJ(boolean z) {
        if (z) {
            ECStatusView eCStatusView = this.d;
            if (eCStatusView != null) {
                eCStatusView.showLoading();
                return;
            }
            return;
        }
        ECStatusView eCStatusView2 = this.d;
        if (eCStatusView2 == null) {
            return;
        }
        eCStatusView2.reset();
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.v.customslice.CommentSliceVideoView", "com_bytedance_android_shopping_commentv3_view_customslice_CommentSliceVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0E4D(Context context) {
        GenericDraweeHierarchy hierarchy;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.inflate(context, R.layout.__res_0x7f0d0c6d, this);
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rmz);
        this.d = (ECStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.loading_view);
        this.e = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.skm);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fca);
        this.f = simpleDraweeView;
        if (simpleDraweeView != null && (hierarchy = simpleDraweeView.getHierarchy()) != null) {
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ECVideoPlayerView eCVideoPlayerView = new ECVideoPlayerView(context2, null, 0, new SimPlayerStrategyConfig(AVScene.CONTENT_COMMENT_ITEM, true, true, 0, false, SelectBitrateResolutionStrategy.VIEW_SIZE_ADAPTION, true, false, 136, null));
        this.g = eCVideoPlayerView;
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            viewGroup.addView(eCVideoPlayerView, 0, new ViewGroup.LayoutParams(-1, -1));
        }
        ECStatusView eCStatusView = this.d;
        if (eCStatusView != null) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            eCStatusView.setEmptyViewAndErrorView(context3, null, null);
        }
    }

    public final void LIZIZ(ECCommentVideo eCCommentVideo, String str) {
        String str2;
        List<String> urlList;
        SimpleDraweeView simpleDraweeView = this.f;
        if (simpleDraweeView != null) {
            UrlModel cover = eCCommentVideo.getCover();
            if (cover != null && (urlList = cover.getUrlList()) != null) {
                str2 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
            } else {
                str2 = null;
            }
            simpleDraweeView.setImageURI(str2);
        }
        SimpleDraweeView simpleDraweeView2 = this.e;
        if (simpleDraweeView2 != null) {
            simpleDraweeView2.setImageURI(str);
        }
        ECPlayerOptions eCPlayerOptions = new ECPlayerOptions(true, false, 0, 0, 0, false, ECSettingKeys.getCOMMENT_ADD_COOKIE(), false, null, 444, null);
        VideoModelConvertor.INSTANCE.getClass();
        ECVideoModel eCVideoModelLIZIZ = VideoModelConvertor.LIZIZ(eCCommentVideo, eCPlayerOptions, null, null);
        ECVideoPlayerView eCVideoPlayerView = this.g;
        if (eCVideoPlayerView != null) {
            IECVideoView.DefaultImpls.setScaleType$default(eCVideoPlayerView, ScaleType.CENTER_CROP, null, 2, null);
        }
        ECVideoPlayerView eCVideoPlayerView2 = this.g;
        if (eCVideoPlayerView2 != null) {
            eCVideoPlayerView2.bindVideoModel(eCVideoModelLIZIZ);
        }
    }
}
