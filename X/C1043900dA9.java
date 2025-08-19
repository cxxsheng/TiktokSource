package X;

import Y.ACListenerS25S0300000_24;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.ImageChallengeCommentModel;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.ugc.aweme.FeedCommentConfigStruct;
import com.ss.ugc.aweme.ImageChallengeStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0dA9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043900dA9 extends RecyclerView.ViewHolder implements InterfaceC1041650d6W<ImageChallengeCommentModel> {
    public final C1043750d9u a;
    public final LifecycleOwner b;
    public final CommentColorMode c;
    public VideoCommentPageParam d;
    public final DuxRadiusImageView e;
    public final DuxTextView f;
    public final DuxTextView g;
    public final DuxButton h;
    public final DuxImageView i;
    public final View[] j;

    @Override // X.InterfaceC1041650d6W
    public final void onUnbind() {
    }

    @Override // X.InterfaceC1041650d6W
    public final /* bridge */ /* synthetic */ void onBind(ImageChallengeCommentModel imageChallengeCommentModel) {
        h2(null);
    }

    public final void h2(ImageChallengeCommentModel imageChallengeCommentModel) {
        Aweme aweme;
        FeedCommentConfigStruct feedCommentConfigStruct;
        ImageChallengeStruct imageChallengeStruct;
        UrlModel cover;
        if (imageChallengeCommentModel != null && (aweme = imageChallengeCommentModel.getAweme()) != null && (feedCommentConfigStruct = aweme.feedCommentConfig) != null && (imageChallengeStruct = feedCommentConfigStruct.imageChallenge) != null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewExtensionsKt.LJIIIIZZ(itemView);
            this.f.setText(imageChallengeStruct.insertText);
            this.g.setText(imageChallengeStruct.insertSubText);
            this.h.setText(imageChallengeStruct.insertButtonText);
            Video video = imageChallengeCommentModel.getAweme().getVideo();
            String enterFrom = null;
            if (video != null) {
                cover = video.getCover();
            } else {
                cover = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
            lightenImageRequestBuilderLoad.intoImageView(this.e);
            float f = 36;
            lightenImageRequestBuilderLoad.resize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            lightenImageRequestBuilderLoad.display();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.f.setTextColor(CommentColorUtil.LIZ(context, R.color.TextPrimary, this.c));
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.g.setTextColor(CommentColorUtil.LIZ(context2, R.color.__res_0x7f060187, this.c));
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            int iLIZ = CommentColorUtil.LIZ(context3, R.color.__res_0x7f0600f2, this.c);
            for (View view : this.j) {
                if (view != null) {
                    view.setBackgroundColor(iLIZ);
                }
            }
            CommentColorUtil commentColorUtil = CommentColorUtil.LIZ;
            DuxImageView duxImageView = this.i;
            CommentColorMode commentColorMode = this.c;
            commentColorUtil.getClass();
            CommentColorUtil.LJ(duxImageView, R.color.__res_0x7f060187, commentColorMode);
            View itemView2 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView2, new ACListenerS25S0300000_24(itemView2, this, imageChallengeCommentModel, 6));
            DuxImageView duxImageView2 = this.i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS25S0300000_24(duxImageView2, this, imageChallengeCommentModel, 7));
            VideoCommentPageParam videoCommentPageParam = this.d;
            if (videoCommentPageParam != null) {
                enterFrom = videoCommentPageParam.getEnterFrom();
            }
            Aweme aweme2 = imageChallengeCommentModel.getAweme();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme2));
            eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme2));
            eventMapBuilderNewBuilder.appendParam("is_author", C16EO.LJIILL(aweme2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pic_challenge_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobInsertChallengeVHShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            return;
        }
        View itemView3 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
        ViewExtensionsKt.makeGone(itemView3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1043900dA9(ViewGroup viewGroup, C1043750d9u c1043750d9u, LifecycleOwner lifecycleOwner) throws Throwable {
        CommentColorMode commentColorModeYk1;
        View itemView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d048a, viewGroup, false);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super(itemView);
        this.a = c1043750d9u;
        this.b = lifecycleOwner;
        CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT;
        this.c = commentColorMode;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (DuxRadiusImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yb6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cmd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DuxImageView view = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.i = view;
        this.j = new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_9_res_0x7f0a2ce0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_0)};
        if (itemView.getContext() instanceof FragmentActivity) {
            Context context = itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ((FragmentActivity) context);
            if (commentColorViewModelLIZIZ != null && (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) != null) {
                commentColorMode = commentColorModeYk1;
            }
            this.c = commentColorMode;
        }
        AhaUtil.Companion.getClass();
        float f = 8;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Intrinsics.checkNotNullParameter(view, "view");
        UIUtils.expandClickRegion(view, iRoundToInt, iRoundToInt2, iRoundToInt3, iRoundToInt4);
    }
}
