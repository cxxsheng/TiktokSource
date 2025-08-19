package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.CommentControlInfo;
import com.ss.android.ugc.aweme.comment.model.CommentControlTipsModel;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041930d6y extends RecyclerView.ViewHolder implements InterfaceC1041650d6W<CommentControlTipsModel> {
    public final DuxTextView a;
    public final ImageView b;
    public final CommentColorMode c;
    public CommentControlInfo d;
    public CommentControlTipsModel e;
    public Drawable f;
    public VideoCommentPageParam g;

    @Override // X.InterfaceC1041650d6W
    public final void onUnbind() {
        CommentControlTipsModel commentControlTipsModel = this.e;
        if (commentControlTipsModel != null) {
            commentControlTipsModel.setShowInList(false);
        }
    }

    public final void j2() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable drawableTintDrawable = CommentColorUtil.tintDrawable(context, R.drawable.__res_0x7f08300e, R.color.__res_0x7f060198, this.c);
        this.f = drawableTintDrawable;
        this.b.setImageDrawable(drawableTintDrawable);
    }

    @Override // X.InterfaceC1041650d6W
    public final /* bridge */ /* synthetic */ void onBind(CommentControlTipsModel commentControlTipsModel) {
        i2(null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1041930d6y(ViewGroup viewGroup) throws Throwable {
        CommentColorMode commentColorModeYk1;
        View itemView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0488, viewGroup, false);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super(itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0l1_res_0x7f0aad49);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0lb_res_0x7f0aad2f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = imageView;
        CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT;
        this.c = commentColorMode;
        if (itemView.getContext() instanceof FragmentActivity) {
            Context context = itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ((FragmentActivity) context);
            if (commentColorViewModelLIZIZ != null && (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) != null) {
                commentColorMode = commentColorModeYk1;
            }
            this.c = commentColorMode;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1608));
    }

    public final void h2(String str) {
        Integer msgType;
        String enterFrom;
        String groupId;
        String authorUid;
        VideoCommentPageParam videoCommentPageParam = this.g;
        CommentControlInfo commentControlInfo = this.d;
        String authorUid2 = null;
        if (commentControlInfo != null) {
            msgType = commentControlInfo.getMsgType();
        } else {
            msgType = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (videoCommentPageParam != null) {
            enterFrom = videoCommentPageParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", enterFrom);
        if (videoCommentPageParam != null) {
            groupId = videoCommentPageParam.getGroupId();
        } else {
            groupId = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", groupId);
        if (videoCommentPageParam != null) {
            authorUid = videoCommentPageParam.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", authorUid);
        if (videoCommentPageParam != null) {
            authorUid2 = videoCommentPageParam.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C10W6.LJJ(authorUid2) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("msg_type", msgType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("author_limit_cmt_warning_toast", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CmtControlActionStatistics", "com.ss.android.ugc.aweme.comment.statistics.CmtControlActionStatistics", "sendCmtControlDialogShowEvent", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Ljava/lang/String;Ljava/lang/Integer;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(com.ss.android.ugc.aweme.comment.model.CommentControlTipsModel r7) {
        /*
            r6 = this;
            r2 = 0
            if (r7 == 0) goto Ldf
            com.ss.android.ugc.aweme.comment.model.CommentControlInfo r0 = r7.getCmtControlInfo()
        L7:
            r6.d = r0
            com.bytedance.dux.text.DuxTextView r0 = r6.a
            r5 = 0
            r0.setVisibility(r5)
            com.bytedance.dux.text.DuxTextView r1 = r6.a
            if (r7 == 0) goto Ldc
            com.ss.android.ugc.aweme.comment.model.CommentControlInfo r0 = r7.getCmtControlInfo()
            if (r0 == 0) goto Ldc
            java.lang.String r0 = r0.getControlText()
        L1d:
            r1.setText(r0)
            com.bytedance.dux.text.DuxTextView r4 = r6.a
            android.view.View r0 = r6.itemView
            android.content.Context r3 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r1 = 2131100056(0x7f060198, float:1.7812483E38)
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = r6.c
            int r0 = com.ss.android.ugc.aweme.comment.util.CommentColorUtil.LIZ(r3, r1, r0)
            r4.setTextColor(r0)
            android.widget.ImageView r0 = r6.b
            r0.setVisibility(r5)
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = r6.c
            boolean r0 = X.C1041280d5v.LIZLLL(r0)
            if (r0 == 0) goto Laf
            com.ss.android.ugc.aweme.comment.model.CommentControlInfo r0 = r6.d
            if (r0 == 0) goto Ld9
            java.lang.String r1 = r0.getControlIconDark()
        L4e:
            r5 = 1
            if (r1 == 0) goto L57
            int r0 = r1.length()
            if (r0 != 0) goto L5a
        L57:
            r6.j2()
        L5a:
            java.lang.String r0 = com.ss.android.ugc.aweme.base.FrescoHelper.getImageFilePath(r1)
            if (r0 == 0) goto L99
            int r0 = r0.length()
            if (r0 == 0) goto L99
            java.lang.String r1 = com.ss.android.ugc.aweme.base.FrescoHelper.getImageFilePath(r1)
            java.lang.String r0 = "getImageFilePath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r1)
            android.graphics.drawable.Drawable r1 = X.C2293861Ejl.LIZ(r0)
            r6.f = r1
            android.widget.ImageView r0 = r6.b
            r0.setImageDrawable(r1)
        L7e:
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r1 = r6.g
            com.ss.android.ugc.aweme.comment.model.CommentControlInfo r0 = r6.d
            if (r0 == 0) goto L88
            java.lang.Integer r2 = r0.getMsgType()
        L88:
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.String r0 = "show"
            X.C1031240cpj.LIZIZ(r1, r0, r2, r3)
            r6.e = r7
            if (r7 == 0) goto L98
            r7.setShowInList(r5)
        L98:
            return
        L99:
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r1)
            android.view.View r0 = r6.itemView
            android.content.Context r0 = r0.getContext()
            r1.with(r0)
            X.0d70 r0 = new X.0d70
            r0.<init>()
            r1.loadBitmap(r0)
            goto L7e
        Laf:
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = r6.c
            boolean r0 = X.C1041280d5v.LJ(r0)
            if (r0 == 0) goto Lc0
            com.ss.android.ugc.aweme.comment.model.CommentControlInfo r0 = r6.d
            if (r0 == 0) goto Ld9
            java.lang.String r1 = r0.getControlIconLight()
            goto L4e
        Lc0:
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto Lcf
            com.ss.android.ugc.aweme.comment.model.CommentControlInfo r0 = r6.d
            if (r0 == 0) goto Ld9
            java.lang.String r1 = r0.getControlIconDark()
            goto L4e
        Lcf:
            com.ss.android.ugc.aweme.comment.model.CommentControlInfo r0 = r6.d
            if (r0 == 0) goto Ld9
            java.lang.String r1 = r0.getControlIconLight()
            goto L4e
        Ld9:
            r1 = r2
            goto L4e
        Ldc:
            r0 = r2
            goto L1d
        Ldf:
            r0 = r2
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1041930d6y.i2(com.ss.android.ugc.aweme.comment.model.CommentControlTipsModel):void");
    }
}
