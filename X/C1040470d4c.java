package X;

import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0d4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040470d4c extends UIModule<C1035300cwH, C1038350d1C<C1035300cwH>> {
    public ViewStubDelegate<RemoteImageView> e;
    public boolean f;
    public C1053340dPN g;
    public final int h;
    public UrlModel i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1040470d4c(C1038350d1C<C1035300cwH> viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.e = C1037840d0N.LIZ(R.id.jyg, rootView, false);
    }

    public final void LJJIIJ(float f) {
        DraweeView draweeView;
        GenericDraweeHierarchy genericDraweeHierarchy;
        RoundingParams roundingParams;
        ViewStubDelegate<RemoteImageView> viewStubDelegate = this.e;
        if (viewStubDelegate != null && (draweeView = (DraweeView) viewStubDelegate.LIZJ()) != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null && (roundingParams = genericDraweeHierarchy.getRoundingParams()) != null) {
            roundingParams.setBorderWidth(f);
            GenericDraweeHierarchy genericDraweeHierarchy2 = (GenericDraweeHierarchy) draweeView.getHierarchy();
            if (genericDraweeHierarchy2 != null) {
                genericDraweeHierarchy2.setRoundingParams(roundingParams);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v37, types: [X.0dPN] */
    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        DraweeView draweeView;
        GenericDraweeHierarchy genericDraweeHierarchy;
        DraweeView draweeView2;
        GenericDraweeHierarchy genericDraweeHierarchy2;
        View viewLIZJ;
        ViewGroup.LayoutParams layoutParams;
        GenericDraweeHierarchy genericDraweeHierarchy3;
        GenericDraweeHierarchy genericDraweeHierarchy4;
        RoundingParams roundingParams;
        DraweeView draweeView3;
        GenericDraweeHierarchy genericDraweeHierarchy5;
        C1035300cwH s = (C1035300cwH) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        Comment comment = s.LIZ;
        ViewStubDelegate<RemoteImageView> viewStubDelegate = this.e;
        if (viewStubDelegate != null) {
            if (comment.getEmoji() != null) {
                if (!viewStubDelegate.LIZJ) {
                    viewStubDelegate.LJFF(new ACListenerS37S0200000_24(comment, this, 23));
                    viewStubDelegate.LJI(new View.OnLongClickListener() { // from class: X.0cwI
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view);
                            }
                            OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1035310cwI.class.getName());
                            return LIZ(this, view);
                        }

                        public static boolean LIZ(ViewOnLongClickListenerC1035310cwI viewOnLongClickListenerC1035310cwI, View view) {
                            boolean z;
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",3,");
                                    sb.append(viewOnLongClickListenerC1035310cwI.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.he.CommentHeaderEmojiModule$updateGifEmoji$1$2", "com_ss_android_ugc_aweme_comment_ui_header_CommentHeaderEmojiModule$updateGifEmoji$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            C1040470d4c c1040470d4c = viewOnLongClickListenerC1035310cwI.a;
                            if (!c1040470d4c.f && view != null) {
                                Comment comment2 = ((C1035300cwH) c1040470d4c.a.bl1()).LIZ;
                                Context contextLJJ = c1040470d4c.LJJ();
                                VideoCommentPageParam videoCommentPageParam = ((C1035300cwH) c1040470d4c.a.bl1()).LIZJ;
                                if (videoCommentPageParam != null && videoCommentPageParam.getShowInDialog()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                C1068710doA.LIZJ(view, C1038740d1p.LIZ(contextLJJ, z), comment2);
                            }
                            if (Boolean.TRUE != null) {
                                return true;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                    ViewStubDelegate<RemoteImageView> viewStubDelegate2 = this.e;
                    if (viewStubDelegate2 != null) {
                        DraweeView draweeView4 = (DraweeView) viewStubDelegate2.LIZJ();
                        if (draweeView4 != null && (genericDraweeHierarchy4 = (GenericDraweeHierarchy) draweeView4.getHierarchy()) != null && (roundingParams = genericDraweeHierarchy4.getRoundingParams()) != null) {
                            roundingParams.setOverlayColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJ(), R.color.ConstTextInverse));
                            ViewStubDelegate<RemoteImageView> viewStubDelegate3 = this.e;
                            if (viewStubDelegate3 != null && (draweeView3 = (DraweeView) viewStubDelegate3.LIZJ()) != null && (genericDraweeHierarchy5 = (GenericDraweeHierarchy) draweeView3.getHierarchy()) != null) {
                                genericDraweeHierarchy5.setRoundingParams(roundingParams);
                            }
                        }
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(CommentColorUtil.LIZ(LJJ(), R.color.__res_0x7f06001d, CommentColorMode.MODE_LIGHT));
                        if (draweeView4 != null && (genericDraweeHierarchy3 = (GenericDraweeHierarchy) draweeView4.getHierarchy()) != null) {
                            genericDraweeHierarchy3.setPlaceholderImage(colorDrawable);
                        }
                        LJJIIJ(0.0f);
                    }
                }
                viewStubDelegate.LJII(0);
                Emoji emoji = comment.getEmoji();
                Intrinsics.checkNotNull(emoji);
                Intrinsics.checkNotNullParameter(emoji, "emoji");
                if (this.e != null) {
                    UrlModel animateUrl = emoji.getAnimateUrl();
                    ViewStubDelegate<RemoteImageView> viewStubDelegate4 = this.e;
                    if (viewStubDelegate4 != null && (viewLIZJ = viewStubDelegate4.LIZJ()) != null && (layoutParams = viewLIZJ.getLayoutParams()) != null) {
                        layoutParams.height = this.h;
                        layoutParams.width = this.h;
                    }
                    if (this.g == null) {
                        this.g = new InterfaceC1744070vNS() { // from class: X.0dPN
                            @Override // X.InterfaceC1744070vNS
                            public final void R1() {
                                GenericDraweeHierarchy genericDraweeHierarchy6;
                                C1040470d4c c1040470d4c = this.a;
                                ViewStubDelegate<RemoteImageView> viewStubDelegate5 = c1040470d4c.e;
                                if (viewStubDelegate5 != null) {
                                    DraweeView draweeView5 = (DraweeView) viewStubDelegate5.LIZJ();
                                    if (draweeView5 != null && (genericDraweeHierarchy6 = (GenericDraweeHierarchy) draweeView5.getHierarchy()) != null) {
                                        genericDraweeHierarchy6.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                                    }
                                    if (c1040470d4c.f) {
                                        c1040470d4c.f = false;
                                    }
                                }
                            }

                            @Override // X.InterfaceC1744070vNS
                            public final void onSuccess() {
                                String commentTag;
                                String groupId;
                                C1040470d4c c1040470d4c = this.a;
                                c1040470d4c.f = false;
                                C1053310dPK c1053310dPK = new C1053310dPK();
                                VideoCommentPageParam videoCommentPageParam = ((C1035300cwH) c1040470d4c.a.bl1()).LIZJ;
                                String authorUid = null;
                                if (videoCommentPageParam != null) {
                                    commentTag = videoCommentPageParam.getCommentTag();
                                } else {
                                    commentTag = null;
                                }
                                c1053310dPK.LIZIZ = commentTag;
                                VideoCommentPageParam videoCommentPageParam2 = ((C1035300cwH) c1040470d4c.a.bl1()).LIZJ;
                                if (videoCommentPageParam2 != null) {
                                    groupId = videoCommentPageParam2.getGroupId();
                                } else {
                                    groupId = null;
                                }
                                c1053310dPK.LIZJ = groupId;
                                VideoCommentPageParam videoCommentPageParam3 = ((C1035300cwH) c1040470d4c.a.bl1()).LIZJ;
                                if (videoCommentPageParam3 != null) {
                                    authorUid = videoCommentPageParam3.getAuthorUid();
                                }
                                c1053310dPK.LIZLLL = authorUid;
                                c1053310dPK.LJIIJ = ((C1035300cwH) c1040470d4c.a.bl1()).LIZ.getCid();
                                C1053360dPP.LIZIZ(new CommentMobParameters(c1053310dPK));
                                Lazy lazy = UtilsKt.LIZ;
                                c1040470d4c.LJJIIJ(UnitUtils.dp2px(0.5d));
                            }

                            @Override // X.InterfaceC1744070vNS
                            public final void onFail() {
                                DraweeView draweeView5;
                                DraweeView draweeView6;
                                GenericDraweeHierarchy genericDraweeHierarchy6;
                                ViewStubDelegate<RemoteImageView> viewStubDelegate5 = this.a.e;
                                if (viewStubDelegate5 == null) {
                                    return;
                                }
                                View viewLIZJ2 = viewStubDelegate5.LIZJ();
                                if (viewLIZJ2 != null) {
                                    viewLIZJ2.setBackgroundResource(R.color.BGInputReverse);
                                }
                                ViewStubDelegate<RemoteImageView> viewStubDelegate6 = this.a.e;
                                if (viewStubDelegate6 != null && (draweeView6 = (DraweeView) viewStubDelegate6.LIZJ()) != null && (genericDraweeHierarchy6 = (GenericDraweeHierarchy) draweeView6.getHierarchy()) != null) {
                                    genericDraweeHierarchy6.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_INSIDE);
                                }
                                ViewStubDelegate<RemoteImageView> viewStubDelegate7 = this.a.e;
                                if (viewStubDelegate7 != null && (draweeView5 = (DraweeView) viewStubDelegate7.LIZJ()) != null) {
                                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                                    ViewStubDelegate<RemoteImageView> viewStubDelegate8 = this.a.e;
                                    Intrinsics.checkNotNull(viewStubDelegate8);
                                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(((DraweeView) viewStubDelegate8.LIZJ()).getController());
                                    ImageRequestBuilder imageRequestBuilderNewBuilderWithResourceId = ImageRequestBuilder.newBuilderWithResourceId(R.drawable.__res_0x7f08086e);
                                    ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                                    imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.ARGB_8888);
                                    imageRequestBuilderNewBuilderWithResourceId.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
                                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithResourceId.build());
                                    draweeView5.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                                }
                                C1040470d4c c1040470d4c = this.a;
                                c1040470d4c.getClass();
                                Lazy lazy = UtilsKt.LIZ;
                                c1040470d4c.LJJIIJ(UnitUtils.dp2px(0.5d));
                                this.a.f = true;
                            }
                        };
                    }
                    if (C1053420dPV.LIZ(((C1035300cwH) this.a.bl1()).LIZ.getCid())) {
                        ViewStubDelegate<RemoteImageView> viewStubDelegate5 = this.e;
                        if (viewStubDelegate5 != null && (draweeView2 = (DraweeView) viewStubDelegate5.LIZJ()) != null && (genericDraweeHierarchy2 = (GenericDraweeHierarchy) draweeView2.getHierarchy()) != null) {
                            genericDraweeHierarchy2.setFadeDuration(0);
                        }
                    } else {
                        ViewStubDelegate<RemoteImageView> viewStubDelegate6 = this.e;
                        if (viewStubDelegate6 != null && (draweeView = (DraweeView) viewStubDelegate6.LIZJ()) != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
                            genericDraweeHierarchy.setFadeDuration(300);
                        }
                    }
                    if (animateUrl == null || !animateUrl.equals(this.i)) {
                        ViewStubDelegate<RemoteImageView> viewStubDelegate7 = this.e;
                        Intrinsics.checkNotNull(viewStubDelegate7);
                        LoadParams.Builder builder = new LoadParams.Builder((RemoteImageView) viewStubDelegate7.LIZJ());
                        LoadParams loadParams = builder.LIZIZ;
                        loadParams.LIZIZ = animateUrl;
                        loadParams.LJI = true;
                        builder.LIZIZ.LJFF = new BaseRequestListener() { // from class: X.0d3r
                            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                            public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0d3q
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        HandlerC1059040dYZ handlerC1059040dYZ = C1059010dYW.LIZ;
                                        C1059010dYW.LJIIJ("emoji");
                                    }
                                });
                            }

                            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                            public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
                                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0d3p
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        HandlerC1059040dYZ handlerC1059040dYZ = C1059010dYW.LIZ;
                                        C1059010dYW.LJIIJ("emoji");
                                    }
                                });
                            }
                        };
                        builder.LIZLLL(this.g);
                        C1883590z0U.LIZIZ(builder.LIZ());
                    }
                    this.i = animateUrl;
                }
                ViewGroup.LayoutParams layoutParams2 = viewStubDelegate.LIZJ().getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = Constants.LJI;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStubDelegate.LIZJ(), layoutParams2);
                    return;
                }
                return;
            }
            if (!viewStubDelegate.LIZJ) {
                return;
            }
            viewStubDelegate.LJII(8);
        }
    }
}
