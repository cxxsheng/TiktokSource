package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.BaseGuideUseLunaDialogComment;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogComment;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AtD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2197801AtD extends BaseAdapter<BaseGuideUseLunaDialogComment> {
    public Function2<? super DialogTouchArea, ? super String, Unit> x = null;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final boolean isShowFooter() {
        return false;
    }

    public C2197801AtD(int i) {
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (this.mItems.get(i) instanceof GuideUseLunaDialogComment) {
            return 3;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context = null;
        if (i == 3) {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d241a, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C2197811AtE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x);
        }
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d241c, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.1AtF
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, int r9) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof X.C2197811AtE
            if (r0 == 0) goto La6
            X.1AtE r8 = (X.C2197811AtE) r8
            java.util.List<T> r0 = r7.mItems
            java.lang.Object r6 = r0.get(r9)
            boolean r1 = r6 instanceof com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogComment
            r0 = 0
            if (r1 == 0) goto La9
            com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogComment r6 = (com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogComment) r6
            if (r6 != 0) goto L1c
        L15:
            android.view.View r2 = r8.itemView
            r1 = 8
            r2.setVisibility(r1)
        L1c:
            com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView r2 = r8.c
            if (r2 == 0) goto L3d
            if (r6 == 0) goto L3a
            com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogUser r1 = r6.getUserInfo()
            if (r1 == 0) goto L3a
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r1.getAvatarThumb()
            if (r1 == 0) goto L3a
            java.util.List r1 = r1.getUrlList()
            if (r1 == 0) goto L3a
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            java.lang.String r0 = (java.lang.String) r0
        L3a:
            r2.setImageURI(r0)
        L3d:
            android.widget.TextView r1 = r8.d
            java.lang.String r5 = ""
            if (r1 == 0) goto L54
            if (r6 == 0) goto La7
            com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogUser r0 = r6.getUserInfo()
            if (r0 == 0) goto La7
            java.lang.String r0 = r0.getNickName()
            if (r0 == 0) goto La7
        L51:
            r1.setText(r0)
        L54:
            if (r6 == 0) goto L78
            java.lang.Long r0 = r6.getCreatedTime()
            if (r0 == 0) goto L78
            long r2 = r0.longValue()
            android.widget.TextView r1 = r8.e
            if (r1 == 0) goto L68
            r0 = 0
            r1.setVisibility(r0)
        L68:
            android.widget.TextView r4 = r8.e
            if (r4 == 0) goto L78
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 * r0
            r0 = 5
            java.lang.String r0 = X.C21754619yH.LIZ(r0, r2)
            r4.setText(r0)
        L78:
            com.ss.android.ugc.aweme.view.CommentTextView r1 = r8.f
            if (r1 == 0) goto L98
            if (r6 == 0) goto L85
            java.lang.String r0 = r6.getContent()
            if (r0 == 0) goto L85
            r5 = r0
        L85:
            r1.setText(r5)
            X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.comment.services.CommentService r2 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
            com.ss.android.ugc.aweme.view.CommentTextView r1 = r8.f
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = com.ss.android.ugc.aweme.comment.constants.CommentColorMode.MODE_DARK
            r2.LLFII(r1, r0)
        L98:
            android.view.View r2 = r8.b
            if (r2 == 0) goto La6
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 1928(0x788, float:2.702E-42)
            r1.<init>(r8, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        La6:
            return
        La7:
            r0 = r5
            goto L51
        La9:
            r6 = r0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2197801AtD.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
