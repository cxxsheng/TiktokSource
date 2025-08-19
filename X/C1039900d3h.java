package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentMediaLoadSliHelper;
import com.ss.android.ugc.aweme.comment.model.MediaSliMobDetector;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0d3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039900d3h extends UIModule<C1035300cwH, C1038350d1C<C1035300cwH>> {
    public SmartCircleImageView e;
    public Comment f;
    public View g;
    public final C1037080cz9 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0cz9] */
    public C1039900d3h(final C1038350d1C<C1035300cwH> viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.h = new AbstractC1033910cu2() { // from class: X.0cz9
            @Override // X.AbstractC1033910cu2
            public final void LIZLLL(View view) {
                String uid;
                User user;
                Intrinsics.checkNotNullParameter(view, "view");
                Comment comment = this.a.f;
                boolean z = false;
                if (comment == null || comment.getBlockAvatar() || NoDoubleClickUtils.isDoubleClick(view)) {
                    return;
                }
                Comment comment2 = this.a.f;
                if (comment2 != null && (user = comment2.getUser()) != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(uid)) {
                    Context contextLJJ = this.a.LJJ();
                    VideoCommentPageParam videoCommentPageParam = viewModel.bl1().LIZJ;
                    if (videoCommentPageParam != null && videoCommentPageParam.getShowInDialog()) {
                        z = true;
                    }
                    C1039670d3K.LIZLLL(C1038740d1p.LIZ(contextLJJ, z), this.a.f, true, "click_comment_head");
                }
            }
        };
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        User user;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad;
        String cid;
        List<String> urlList;
        Comment comment;
        Comment comment2;
        C1035300cwH s = (C1035300cwH) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        Comment comment3 = s.LIZ;
        this.f = comment3;
        if (comment3 != null && (user = comment3.getUser()) != null) {
            UrlModel avatarThumb = user.getAvatarThumb();
            if (C10W6.LJIL(user) && (((comment = this.f) == null || comment.getServiceId() != 1201) && ((comment2 = this.f) == null || comment2.getCommentType() != 309))) {
                avatarThumb = C10W6.LIZJ().getAvatarThumb();
            }
            SmartCircleImageView smartCircleImageView = null;
            if (avatarThumb != null && (urlList = avatarThumb.getUrlList()) != null && !urlList.isEmpty()) {
                lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
                Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
            } else {
                lightenImageRequestBuilderLoad = Lighten.load(R.drawable.ic_img_signin_defaultavatar);
                Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
            }
            int[] iArrLIZ = C10K4.LIZ(100);
            CommentMediaLoadSliHelper.INSTANCE.getClass();
            MediaSliMobDetector mediaSliMobDetectorLIZ = CommentMediaLoadSliHelper.LIZ();
            Comment comment4 = this.f;
            if (comment4 != null) {
                cid = comment4.getCid();
            } else {
                cid = null;
            }
            mediaSliMobDetectorLIZ.LIZLLL(cid);
            lightenImageRequestBuilderLoad.LIZLLL(iArrLIZ);
            lightenImageRequestBuilderLoad.resize(0, 0);
            lightenImageRequestBuilderLoad.LJJIZ = true;
            lightenImageRequestBuilderLoad.callerId("comment_avatar");
            lightenImageRequestBuilderLoad.LJJJJJ = new InterfaceC1892800zFL() { // from class: X.0d3k
                @Override // X.InterfaceC1892800zFL
                public final void onRequestCancellation(String str) {
                }

                @Override // X.InterfaceC1892800zFL
                public final void onRequestStart(Uri uri, C1892360zEd c1892360zEd, Object obj, String str, boolean z) {
                }

                @Override // X.InterfaceC1892800zFL
                public final void onUltimateProducerReached(String str, String str2, boolean z) {
                    String cid2;
                    CommentMediaLoadSliHelper.INSTANCE.getClass();
                    MediaSliMobDetector mediaSliMobDetectorLIZ2 = CommentMediaLoadSliHelper.LIZ();
                    C1039900d3h c1039900d3h = this.LIZ;
                    Comment comment5 = c1039900d3h.f;
                    String cid3 = null;
                    if (comment5 != null) {
                        cid2 = comment5.getCid();
                    } else {
                        cid2 = null;
                    }
                    mediaSliMobDetectorLIZ2.LJ(cid2);
                    Comment comment6 = c1039900d3h.f;
                    if (comment6 != null) {
                        cid3 = comment6.getCid();
                    }
                    mediaSliMobDetectorLIZ2.LIZIZ(cid3);
                }

                @Override // X.InterfaceC1892800zFL
                public final void onRequestSuccess(Uri uri, C1892360zEd c1892360zEd, String str, boolean z) {
                    String cid2;
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0d3n
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            HandlerC1059040dYZ handlerC1059040dYZ = C1059010dYW.LIZ;
                            C1059010dYW.LJIIJ("avatar");
                        }
                    });
                    CommentMediaLoadSliHelper.INSTANCE.getClass();
                    MediaSliMobDetector mediaSliMobDetectorLIZ2 = CommentMediaLoadSliHelper.LIZ();
                    C1039900d3h c1039900d3h = this.LIZ;
                    Comment comment5 = c1039900d3h.f;
                    String cid3 = null;
                    if (comment5 != null) {
                        cid2 = comment5.getCid();
                    } else {
                        cid2 = null;
                    }
                    mediaSliMobDetectorLIZ2.LJ(cid2);
                    Comment comment6 = c1039900d3h.f;
                    if (comment6 != null) {
                        cid3 = comment6.getCid();
                    }
                    mediaSliMobDetectorLIZ2.LIZIZ(cid3);
                }

                @Override // X.InterfaceC1892800zFL
                public final void onRequestFailure(Uri uri, C1892360zEd c1892360zEd, String str, Throwable th, boolean z) {
                    String cid2;
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0d3m
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            HandlerC1059040dYZ handlerC1059040dYZ = C1059010dYW.LIZ;
                            C1059010dYW.LJIIJ("avatar");
                        }
                    });
                    CommentMediaLoadSliHelper.INSTANCE.getClass();
                    MediaSliMobDetector mediaSliMobDetectorLIZ2 = CommentMediaLoadSliHelper.LIZ();
                    C1039900d3h c1039900d3h = this.LIZ;
                    Comment comment5 = c1039900d3h.f;
                    String cid3 = null;
                    if (comment5 != null) {
                        cid2 = comment5.getCid();
                    } else {
                        cid2 = null;
                    }
                    mediaSliMobDetectorLIZ2.LIZ(0, cid2);
                    Comment comment6 = c1039900d3h.f;
                    if (comment6 != null) {
                        cid3 = comment6.getCid();
                    }
                    mediaSliMobDetectorLIZ2.LIZIZ(cid3);
                }
            };
            SmartCircleImageView smartCircleImageView2 = this.e;
            if (smartCircleImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            } else {
                smartCircleImageView = smartCircleImageView2;
            }
            lightenImageRequestBuilderLoad.into(smartCircleImageView);
            lightenImageRequestBuilderLoad.display();
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        RoundingParams roundingParams;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SmartCircleImageView smartCircleImageView = (SmartCircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = smartCircleImageView;
        SmartCircleImageView smartCircleImageView2 = null;
        if (smartCircleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            smartCircleImageView = null;
        }
        GenericDraweeHierarchy hierarchy = smartCircleImageView.getHierarchy();
        if (hierarchy != null && (roundingParams = hierarchy.getRoundingParams()) != null) {
            roundingParams.setBorderWidth(Constants.LIZIZ);
            roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(rootView.getContext(), R.color.const_lSecondary));
        }
        SmartCircleImageView smartCircleImageView3 = this.e;
        if (smartCircleImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            smartCircleImageView3 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(smartCircleImageView3, this.h);
        SmartCircleImageView smartCircleImageView4 = this.e;
        if (smartCircleImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            smartCircleImageView4 = null;
        }
        C564520LyJ.LIZIZ(R.string.__res_0x7f11016c, smartCircleImageView4);
        SmartCircleImageView smartCircleImageView5 = this.e;
        if (smartCircleImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            smartCircleImageView5 = null;
        }
        smartCircleImageView5.setPlaceholderImage(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(rootView.getContext(), R.color.BGInputReverse)));
        SmartCircleImageView smartCircleImageView6 = this.e;
        if (smartCircleImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            smartCircleImageView6 = null;
        }
        ViewGroup.LayoutParams layoutParams = smartCircleImageView6.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = rootView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0701e4);
        }
        SmartCircleImageView smartCircleImageView7 = this.e;
        if (smartCircleImageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            smartCircleImageView7 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = smartCircleImageView7.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = rootView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0701e4);
        }
        SmartCircleImageView smartCircleImageView8 = this.e;
        if (smartCircleImageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            smartCircleImageView8 = null;
        }
        smartCircleImageView8.setPlaceholderImage(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(rootView.getContext(), R.color.__res_0x7f060040)));
        this.g = rootView;
        int paddingStart = rootView.getPaddingStart();
        float f = 1;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        SmartCircleImageView smartCircleImageView9 = this.e;
        if (smartCircleImageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
        } else {
            smartCircleImageView2 = smartCircleImageView9;
        }
        C1065250dia.LIZ(smartCircleImageView2, paddingStart, 0, iRoundToInt, iRoundToInt2);
    }
}
