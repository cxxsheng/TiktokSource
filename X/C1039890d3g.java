package X;

import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.UserNameComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0d3g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039890d3g extends AbstractC1040350d4Q<C1039910d3i> {
    public SmartCircleImageView LJI;
    public Comment LJII;
    public View LJIIIIZZ;
    public final C1039920d3j LJIIIZ = new AbstractC1033910cu2() { // from class: X.0d3j
        @Override // X.AbstractC1033910cu2
        public final void LIZLLL(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.a.LJJI(view);
        }
    };

    public final SmartCircleImageView LJJ() {
        SmartCircleImageView smartCircleImageView = this.LJI;
        if (smartCircleImageView != null) {
            return smartCircleImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    @Override // X.AbstractC1040350d4Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.InterfaceC961310b0w r9) {
        /*
            r8 = this;
            X.0d3i r9 = (X.C1039910d3i) r9
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            S extends X.0b0w r4 = r8.LIZLLL
            X.0d3i r4 = (X.C1039910d3i) r4
            r3 = 0
            if (r4 == 0) goto Lbf
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r4.LIZ
        L10:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r9.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L8e
            com.ss.android.ugc.aweme.base.model.UrlModel r7 = r9.LIZ
            if (r7 == 0) goto Lbc
            java.util.List r0 = r7.getUrlList()
        L20:
            r6 = 1
            r5 = 0
            if (r0 == 0) goto Lb1
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb1
            boolean r0 = X.AnonymousClass0178.LIZ()
            if (r0 == 0) goto La8
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r8)
            if (r0 == 0) goto La6
            java.lang.String r2 = r0.LJJIIJ()
        L3a:
            java.lang.String r1 = "offline_mode"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.equals$default(r2, r1, r5, r0, r3)
            if (r0 == 0) goto La8
            X.08hE r0 = X.C2227308hI.LIZ(r7)
            com.bytedance.lighten.core.LightenImageRequestBuilder r2 = com.bytedance.lighten.core.Lighten.load(r0)
            com.bytedance.lighten.core.CacheChoice r0 = com.bytedance.lighten.core.CacheChoice.CUSTOM
            r2.LJJIJ = r0
            java.lang.String r0 = "offline_comment_image"
            r2.LJJJJI = r0
        L53:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
        L56:
            r0 = 100
            int[] r7 = X.C10K4.LIZ(r0)
            com.ss.android.ugc.aweme.comment.model.CommentMediaLoadSliHelper r0 = com.ss.android.ugc.aweme.comment.model.CommentMediaLoadSliHelper.INSTANCE
            r0.getClass()
            com.ss.android.ugc.aweme.comment.model.MediaSliMobDetector r1 = com.ss.android.ugc.aweme.comment.model.CommentMediaLoadSliHelper.LIZ()
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r8.LJII
            if (r0 == 0) goto La4
            java.lang.String r0 = r0.getCid()
        L6d:
            r1.LIZLLL(r0)
            r2.LIZLLL(r7)
            r2.resize(r5, r5)
            r2.LJJIZ = r6
            java.lang.String r0 = "comment_avatar"
            r2.callerId(r0)
            X.0d3l r0 = new X.0d3l
            r0.<init>()
            r2.LJJJJJ = r0
            com.bytedance.lighten.loader.SmartCircleImageView r0 = r8.LJJ()
            r2.into(r0)
            r2.display()
        L8e:
            if (r4 == 0) goto L92
            java.lang.String r3 = r4.LIZIZ
        L92:
            java.lang.String r0 = r9.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto La3
            com.bytedance.lighten.loader.SmartCircleImageView r1 = r8.LJJ()
            java.lang.String r0 = r9.LIZIZ
            r1.setContentDescription(r0)
        La3:
            return
        La4:
            r0 = r3
            goto L6d
        La6:
            r2 = r3
            goto L3a
        La8:
            X.08hE r0 = X.C2227308hI.LIZ(r7)
            com.bytedance.lighten.core.LightenImageRequestBuilder r2 = com.bytedance.lighten.core.Lighten.load(r0)
            goto L53
        Lb1:
            r0 = 2131241113(0x7f082899, float:1.809858E38)
            com.bytedance.lighten.core.LightenImageRequestBuilder r2 = com.bytedance.lighten.core.Lighten.load(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            goto L56
        Lbc:
            r0 = r3
            goto L20
        Lbf:
            r1 = r3
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1039890d3g.LJIILL(X.0b0w):void");
    }

    public final void LJJI(View view) {
        boolean z;
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        CommentRoot<?> commentRootLJJIII;
        CommentRoot<?> commentRootLJJIII2;
        VideoCommentPageParam videoCommentPageParamLJJIIZI2;
        String strLJJIIJ;
        Comment comment = this.LJII;
        if (comment != null && !comment.getBlockAvatar()) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1051350dMA commentTrackNode = null;
        if (z) {
            if (SettingsManager.getInstance().getIntValue("ai_clone_comment_guide_settings", 1) != 1 && C1039590d3C.LIZ(this.LJII) && C1039590d3C.LIZJ(this.LJII)) {
                VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ != null) {
                    Comment comment2 = this.LJII;
                    VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
                    if (vHSharedDataComponentLIZIZ2 != null) {
                        strLJJIIJ = vHSharedDataComponentLIZIZ2.LJJIIJ();
                    } else {
                        strLJJIIJ = null;
                    }
                    vHSharedDataComponentLIZIZ.LJJIJIIJI(view, comment2, new C1039440d2x(1, true, strLJJIIJ));
                }
            } else {
                VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ3 != null) {
                    Comment comment3 = this.LJII;
                    List<Integer> list = VHSharedDataComponent.LJIILJJIL;
                    vHSharedDataComponentLIZIZ3.LJJIJIIJIL(view, comment3, 1, "click_comment_head", true, C1039470d30.LJFF(LJIIJJI()));
                }
            }
        }
        Comment comment4 = this.LJII;
        VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ4 != null) {
            videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ4.LJJIIZI();
        } else {
            videoCommentPageParamLJJIIZI = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ5 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ5 != null) {
            commentRootLJJIII = vHSharedDataComponentLIZIZ5.LJJIII();
        } else {
            commentRootLJJIII = null;
        }
        C1035680cwt.LIZ(comment4, videoCommentPageParamLJJIIZI, commentRootLJJIII, "user_info");
        String strLIZ = C0O3W.LIZ(LJIIL());
        VHSharedDataComponent vHSharedDataComponentLIZIZ6 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ6 != null) {
            commentRootLJJIII2 = vHSharedDataComponentLIZIZ6.LJJIII();
        } else {
            commentRootLJJIII2 = null;
        }
        C1041850d6q c1041850d6q = new C1041850d6q("cell_avatar_tap", strLIZ, commentRootLJJIII2, this.LJII, true, 96);
        VHSharedDataComponent vHSharedDataComponentLIZIZ7 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ7 != null && (videoCommentPageParamLJJIIZI2 = vHSharedDataComponentLIZIZ7.LJJIIZI()) != null) {
            commentTrackNode = videoCommentPageParamLJJIIZI2.getCommentTrackNode();
        }
        C1041840d6p.LIZ(c1041850d6q, commentTrackNode);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        if (r2 == null) goto L20;
     */
    @Override // X.AbstractC1040350d4Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC961310b0w LJIJJ(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.comment.model.CommentItemViewState
            r3 = 0
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r7 = (com.ss.android.ugc.aweme.comment.model.CommentItemViewState) r7
            if (r7 == 0) goto L37
            com.ss.android.ugc.aweme.comment.model.Comment r4 = r7.getComment()
        Ld:
            r6.LJII = r4
            if (r4 == 0) goto L34
            com.ss.android.ugc.aweme.profile.model.User r2 = r4.getUser()
            r1 = 1
            if (r2 == 0) goto L34
            boolean r0 = r2.isAdFake()
            if (r0 != r1) goto L39
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r6)
            if (r0 == 0) goto L35
            java.lang.String r0 = r0.LJJIIJZLJL()
        L28:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1039460d2z.LIZ(r0)
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.profile.model.User r2 = r0.getAuthor()
        L32:
            if (r2 != 0) goto L39
        L34:
            return r3
        L35:
            r0 = r3
            goto L28
        L37:
            r4 = r3
            goto Ld
        L39:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r2.getAvatarThumb()
            boolean r0 = X.C10W6.LJIL(r2)
            if (r0 == 0) goto L58
            if (r4 == 0) goto L91
            int r1 = r4.getServiceId()
            r0 = 1201(0x4b1, float:1.683E-42)
            if (r1 == r0) goto L58
            int r1 = r4.getCommentType()
            r0 = 309(0x135, float:4.33E-43)
            if (r1 != r0) goto L91
        L58:
            java.lang.Class<com.ss.android.ugc.aweme.comment.adapter.vh.components.UserNameComponent> r0 = com.ss.android.ugc.aweme.comment.adapter.vh.components.UserNameComponent.class
            X.0d4Q r0 = r6.LJIIIIZZ(r0)
            java.lang.String r4 = ""
            if (r0 == 0) goto L6c
            S extends X.0b0w r0 = r0.LIZLLL
            X.0d2t r0 = (X.C1039400d2t) r0
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.LIZ
            if (r0 != 0) goto L6d
        L6c:
            r0 = r4
        L6d:
            X.0d3i r3 = new X.0d3i
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r0)
            android.content.Context r1 = r6.LJIIIZ()
            if (r1 == 0) goto L86
            r0 = 2131823280(0x7f110ab0, float:1.9279355E38)
            java.lang.String r0 = r1.getString(r0)
            if (r0 == 0) goto L86
            r4 = r0
        L86:
            r2.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.<init>(r5, r0)
            return r3
        L91:
            com.ss.android.ugc.aweme.profile.model.User r0 = X.C10W6.LIZJ()
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r0.getAvatarThumb()
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1039890d3g.LJIJJ(java.lang.Object, java.lang.Object):X.0b0w");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        int paddingStart;
        RoundingParams roundingParams;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SmartCircleImageView smartCircleImageView = (SmartCircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(smartCircleImageView, "<set-?>");
        this.LJI = smartCircleImageView;
        GenericDraweeHierarchy hierarchy = LJJ().getHierarchy();
        if (hierarchy != null && (roundingParams = hierarchy.getRoundingParams()) != null) {
            roundingParams.setBorderWidth(Constants.LIZIZ);
            roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.const_lSecondary));
        }
        if (CommentListQualityOptExp.LIZIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJ(), new ACListenerS40S0100000_2(this, 1607));
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LJJ(), this.LJIIIZ);
        }
        C564520LyJ.LIZIZ(R.string.__res_0x7f11016c, LJJ());
        List<Integer> list = VHSharedDataComponent.LJIILJJIL;
        if (C1039470d30.LIZJ(holder)) {
            LJJ().setPlaceholderImage(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.BGInputReverse)));
            ViewGroup.LayoutParams layoutParams = LJJ().getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = itemView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0701e4);
            }
            ViewGroup.LayoutParams layoutParams2 = LJJ().getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = itemView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0701e4);
            }
            if (C1038390d1G.LJ(this)) {
                LJJ().setPlaceholderImage(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060040)));
            } else if (C1038390d1G.LIZLLL(this)) {
                LJJ().setPlaceholderImage(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060080)));
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k46);
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        int i = 0;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            paddingStart = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getPaddingStart();
        } else {
            paddingStart = 0;
        }
        UserNameComponent userNameComponent = (UserNameComponent) LJIIIIZZ(UserNameComponent.class);
        if (userNameComponent != null) {
            TextView textView = userNameComponent.LJI;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView = null;
            }
            ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                i = ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin;
            }
        }
        float f = 1;
        C1065250dia.LIZ(LJJ(), paddingStart, i, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}
