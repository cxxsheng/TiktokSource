package X;

import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.comment.AdCommentViewServiceImpl;
import com.ss.android.ugc.aweme.ad.comment.service.IAdCommentViewService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentIntentionInfo;
import com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.util.NoPaddingSingleLineTextView;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0dB0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044430dB0 extends RecyclerView.ViewHolder implements InterfaceC1041650d6W<CommentIntentionInfo> {
    public final Fragment a;
    public NoPaddingSingleLineTextView b;
    public FrameLayout c;
    public DuxButton d;
    public RemoteImageView e;
    public CommentIntentionInfo f;
    public Aweme g;
    public String h;
    public final C1043750d9u i;
    public final CommentColorMode j;
    public VideoCommentPageParam k;
    public int l;

    @Override // X.InterfaceC1041650d6W
    public final void onUnbind() {
    }

    @Override // X.InterfaceC1041650d6W
    public final void onBind(CommentIntentionInfo commentIntentionInfo) throws Resources.NotFoundException {
        h2(null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1044430dB0(Fragment fragment, View itemView) {
        C1043750d9u c1043750d9uLIZ;
        CommentColorMode commentColorModeYk1;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = fragment;
        if (fragment != null) {
            c1043750d9uLIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZ = null;
        }
        this.i = c1043750d9uLIZ;
        CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT;
        this.j = commentColorMode;
        if (itemView.getContext() instanceof FragmentActivity) {
            Context context = itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ((FragmentActivity) context);
            if (commentColorViewModelLIZIZ != null && (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) != null) {
                commentColorMode = commentColorModeYk1;
            }
            this.j = commentColorMode;
        }
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l04);
        this.b = (NoPaddingSingleLineTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l03);
        this.d = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l01);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l02);
        this.e = remoteImageView;
        if (remoteImageView != null) {
            float specialFontScale = LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT);
            float f = specialFontScale * 24.0f;
            C1044620dBJ.LJJJZ(remoteImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            C1044620dBJ.LJJJLL(remoteImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (specialFontScale != 1.0f) {
                IMExtKt.LJIIL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (f + 32.0f) - 24.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), this.d);
            }
        }
        RemoteImageView remoteImageView2 = this.e;
        if (remoteImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView2, new ACListenerS61S0100000_24(this, 40));
        }
        DuxButton duxButton = this.d;
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS61S0100000_24(this, 41));
        }
    }

    public final void h2(CommentIntentionInfo commentIntentionInfo, Aweme aweme, String str) throws Resources.NotFoundException {
        String authorUid;
        String triggerAction;
        CommentIntentionStruct commentIntentionStruct;
        String cid;
        String enterFrom;
        String groupId;
        String authorUid2;
        String intentionButtonUrl;
        String bizType;
        String bizType2;
        CommentIntentionStruct commentIntentionStruct2;
        String groupId2;
        String authorUid3;
        String enterFrom2;
        CommentIntentionStruct commentIntentionStruct3;
        Comment comment;
        String bizType3;
        CommentIntentionStruct commentIntentionStruct4;
        String intentionButtonText;
        CommentIntentionStruct commentIntentionStruct5;
        String intentionText;
        CommentIntentionStruct commentIntentionStruct6;
        this.f = commentIntentionInfo;
        this.g = aweme;
        this.h = str;
        this.itemView.setVisibility(0);
        NoPaddingSingleLineTextView noPaddingSingleLineTextView = this.b;
        if (noPaddingSingleLineTextView != null) {
            noPaddingSingleLineTextView.setVisibility(0);
        }
        NoPaddingSingleLineTextView noPaddingSingleLineTextView2 = this.b;
        String cid2 = null;
        if (noPaddingSingleLineTextView2 != null) {
            CommentIntentionInfo commentIntentionInfo2 = this.f;
            if (commentIntentionInfo2 != null && (commentIntentionStruct6 = commentIntentionInfo2.getCommentIntentionStruct()) != null) {
                intentionText = commentIntentionStruct6.getIntentionText();
            } else {
                intentionText = null;
            }
            noPaddingSingleLineTextView2.setText(intentionText);
        }
        NoPaddingSingleLineTextView noPaddingSingleLineTextView3 = this.b;
        if (noPaddingSingleLineTextView3 != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            noPaddingSingleLineTextView3.setTextColor(CommentColorUtil.LIZ(context, R.color.TextPrimary, this.j));
        }
        DuxButton duxButton = this.d;
        if (duxButton != null) {
            CommentIntentionInfo commentIntentionInfo3 = this.f;
            if (commentIntentionInfo3 != null && (commentIntentionStruct5 = commentIntentionInfo3.getCommentIntentionStruct()) != null) {
                intentionButtonText = commentIntentionStruct5.getIntentionButtonText();
            } else {
                intentionButtonText = null;
            }
            duxButton.setText(intentionButtonText);
        }
        DuxButton duxButton2 = this.d;
        if (duxButton2 != null) {
            if (commentIntentionInfo != null && (commentIntentionStruct4 = commentIntentionInfo.getCommentIntentionStruct()) != null) {
                bizType3 = commentIntentionStruct4.getBizType();
            } else {
                bizType3 = null;
            }
            if (Intrinsics.areEqual(bizType3, "pic_challenge")) {
                duxButton2.LIZ(R.style.__res_0x7f1203b2);
                duxButton2.setStrokeWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                duxButton2.setStrokeColorResource(R.color.__res_0x7f060156);
                duxButton2.setBackgroundTintList(ContextCompat.getColorStateList(duxButton2.getContext(), R.color.transparent));
                duxButton2.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                duxButton2.setTextColor(ContextCompat.getColorStateList(duxButton2.getContext(), R.color.__res_0x7f060156));
            }
        }
        RemoteImageView remoteImageView = this.e;
        if (remoteImageView != null) {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            remoteImageView.setImageDrawable(CommentColorUtil.tintDrawable(context2, R.drawable.__res_0x7f08302a, R.color.TextPrimary, this.j));
        }
        CommentColorMode commentColorMode = this.j;
        if (commentColorMode == CommentColorMode.MODE_LIGHT) {
            FrameLayout frameLayout = this.c;
            if (frameLayout != null) {
                frameLayout.setBackgroundResource(R.drawable.__res_0x7f080872);
            }
        } else if (commentColorMode == CommentColorMode.MODE_DARK) {
            FrameLayout frameLayout2 = this.c;
            if (frameLayout2 != null) {
                frameLayout2.setBackgroundResource(R.drawable.__res_0x7f080873);
            }
        } else if (TiktokSkinHelper.isNightMode()) {
            FrameLayout frameLayout3 = this.c;
            if (frameLayout3 != null) {
                frameLayout3.setBackgroundResource(R.drawable.__res_0x7f080873);
            }
        } else {
            FrameLayout frameLayout4 = this.c;
            if (frameLayout4 != null) {
                frameLayout4.setBackgroundResource(R.drawable.__res_0x7f080872);
            }
        }
        VideoCommentPageParam videoCommentPageParam = this.k;
        if (videoCommentPageParam != null) {
            authorUid = videoCommentPageParam.getAuthorUid();
        } else {
            authorUid = null;
        }
        boolean zEquals = TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId());
        this.l = zEquals ? 1 : 0;
        VideoCommentPageParam videoCommentPageParam2 = this.k;
        Integer numValueOf = Integer.valueOf(zEquals ? 1 : 0);
        CommentIntentionInfo commentIntentionInfo4 = this.f;
        if (commentIntentionInfo4 != null) {
            triggerAction = commentIntentionInfo4.getTriggerAction();
        } else {
            triggerAction = null;
        }
        CommentIntentionInfo commentIntentionInfo5 = this.f;
        if (commentIntentionInfo5 != null) {
            commentIntentionStruct = commentIntentionInfo5.getCommentIntentionStruct();
        } else {
            commentIntentionStruct = null;
        }
        CommentIntentionInfo commentIntentionInfo6 = this.f;
        if (commentIntentionInfo6 != null && (comment = commentIntentionInfo6.getComment()) != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (videoCommentPageParam2 != null) {
            enterFrom = videoCommentPageParam2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParamIfNotNull("comment_id", cid);
        if (videoCommentPageParam2 != null) {
            groupId = videoCommentPageParam2.getGroupId();
        } else {
            groupId = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", groupId);
        if (videoCommentPageParam2 != null) {
            authorUid2 = videoCommentPageParam2.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", authorUid2);
        eventMapBuilderNewBuilder.appendParam("is_author", numValueOf);
        eventMapBuilderNewBuilder.appendParam("trigger_action", triggerAction);
        if (commentIntentionStruct != null) {
            intentionButtonUrl = commentIntentionStruct.getIntentionButtonUrl();
        } else {
            intentionButtonUrl = null;
        }
        eventMapBuilderNewBuilder.appendParam("landing_page", intentionButtonUrl);
        if (commentIntentionStruct != null) {
            bizType = commentIntentionStruct.getBizType();
        } else {
            bizType = null;
        }
        eventMapBuilderNewBuilder.appendParam("popuplink_type", bizType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_popuplink_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CmtPopupLinkStatistics", "com.ss.android.ugc.aweme.comment.statistics.CmtPopupLinkStatistics", "sendCmtPopoupLinkShowEvent", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Ljava/lang/Integer;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/CommentIntentionStruct;Ljava/lang/String;)V", ProfileManager.VERSION);
        CommentIntentionInfo commentIntentionInfo7 = this.f;
        if (commentIntentionInfo7 != null && (commentIntentionStruct3 = commentIntentionInfo7.getCommentIntentionStruct()) != null) {
            bizType2 = commentIntentionStruct3.getBizType();
        } else {
            bizType2 = null;
        }
        if (Intrinsics.areEqual(bizType2, "ecom_window")) {
            VideoCommentPageParam videoCommentPageParam3 = this.k;
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParamIfNotNull("EVENT_ORIGIN_FEATURE", "TEMAI");
            eventMapBuilderNewBuilder2.appendParamIfNotNull("store_type", "window");
            if (videoCommentPageParam3 != null) {
                groupId2 = videoCommentPageParam3.getGroupId();
            } else {
                groupId2 = null;
            }
            eventMapBuilderNewBuilder2.appendParamIfNotNull("group_id", groupId2);
            if (videoCommentPageParam3 != null) {
                authorUid3 = videoCommentPageParam3.getAuthorUid();
            } else {
                authorUid3 = null;
            }
            eventMapBuilderNewBuilder2.appendParamIfNotNull("author_id", authorUid3);
            eventMapBuilderNewBuilder2.appendParamIfNotNull("entrance_location", "video_equal_product_review_entrance");
            if (videoCommentPageParam3 != null) {
                enterFrom2 = videoCommentPageParam3.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            eventMapBuilderNewBuilder2.appendParamIfNotNull("store_source_page", enterFrom2);
            eventMapBuilderNewBuilder2.appendParamIfNotNull("store_group_type", UGCMonitor.TYPE_VIDEO);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_store_entrance", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.comment.statistics.CmtPopupLinkStatistics", "com.ss.android.ugc.aweme.comment.statistics.CmtPopupLinkStatistics", "sendShowStoreEntrance", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;)V", ProfileManager.VERSION);
        }
        Aweme aweme2 = this.g;
        if (aweme2 != null && aweme2.isAd()) {
            IAdCommentViewService iAdCommentViewServiceLJI = AdCommentViewServiceImpl.LJI();
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            Aweme aweme3 = this.g;
            CommentIntentionInfo commentIntentionInfo8 = this.f;
            if (commentIntentionInfo8 != null && (commentIntentionStruct2 = commentIntentionInfo8.getCommentIntentionStruct()) != null) {
                cid2 = commentIntentionStruct2.getCid();
            }
            iAdCommentViewServiceLJI.LJFF(context3, aweme3, cid2);
        }
    }
}
