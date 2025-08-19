package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.KeyWordAnimateViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SetUpGroupInvitePasswordContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.resource.DEmojiConfig;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748710vUw extends BasicViewHolder<C573520MUp> {
    public static final /* synthetic */ int R4 = 0;
    public DmtTextView M4;
    public DmtTextView N4;
    public DmtTextView O4;
    public String P4;
    public C573520MUp Q4;

    public final void o4() {
        if (C1838840xqJ.LIZIZ.LIZJ().LJIIJ(C1723450uqC.LIZ().LJII(this.P4))) {
            C1745020vOz.LJII(this.itemView.getContext(), R.string.__res_0x7f113f12, 0, 12);
            return;
        }
        C1GP6.LIZ(new C1GP7() { // from class: X.0vWQ
            @Override // X.C1GP7
            public final void LIZLLL() {
            }

            @Override // X.C1GP7
            public final void LJ() {
            }

            @Override // X.C1GP7
            public final TimeUnit LIZJ() {
                return TimeUnit.HOURS;
            }

            @Override // X.C1GP7
            public final Long LIZ() {
                return 24L;
            }

            @Override // X.C1GP7
            public final Long LIZIZ() {
                return Long.MAX_VALUE;
            }

            @Override // X.C1GP7
            public final void onFail() {
                C1745020vOz.LJII(this.LIZ.itemView.getContext(), R.string.__res_0x7f114349, 0, 12);
            }

            @Override // X.C1GP7
            public final String getKey() {
                String conversationId;
                SessionInfo sessionInfo;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FANSGROUP_INVITE_NEW_");
                C573520MUp c573520MUp = this.LIZ.Q4;
                if (c573520MUp == null || (sessionInfo = c573520MUp.LJI) == null || (conversationId = sessionInfo.getConversationId()) == null) {
                    conversationId = "";
                }
                sb.append(conversationId);
                return StringBuilderCache.release(sb);
            }

            @Override // X.C1GP7
            public final boolean show() {
                FragmentActivity fragmentActivity;
                Boolean boolValueOf;
                int role;
                Member member;
                C1748710vUw c1748710vUw = this.LIZ;
                Context context = c1748710vUw.itemView.getContext();
                if (context != null) {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1748710vUw.P4);
                    if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (boolValueOf = Boolean.valueOf(C1839270xr0.LIZIZ.LJII(fragmentActivity, conversationLJII))) != null && !boolValueOf.booleanValue()) {
                        EnterRelationParams.V2.getClass();
                        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(4, null);
                        builderLIZ.LIZ.F = "FansGroupGuideAfterCreateViewHolder.preloadRecommendFansNoLoyal";
                        if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
                            role = member.getRole();
                        } else {
                            role = 0;
                        }
                        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
                        enterRelationParams.C = role;
                        enterRelationParams.A = c1748710vUw.P4;
                        enterRelationParams.D = 220;
                        C1754270vdu.LJFF().startRelationSelectActivity(context, enterRelationParams);
                    }
                    return false;
                }
                C1745020vOz.LJIIIIZZ(null, "操作失败", 0, 12);
                return false;
            }

            @Override // X.C1GP7
            public final void LJFF(C1GPA storageModel) {
                Intrinsics.checkNotNullParameter(storageModel, "storageModel");
            }
        });
        String str = C1848800y6N.LIZ;
        C1848800y6N.LJJJJI(this.P4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.P4;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("card_type", "loyal_fans_invite");
        C1866710yZG.LJFF("fansgroup_guide_card_show", c1849320y7D.builder());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1748710vUw(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx splitDataEx, int i, List payloads) {
        String conversationId;
        NextLiveData<InterfaceC1720860um1> nextLiveDataYk1;
        String conversationId2;
        SessionInfo sessionInfo;
        C573520MUp item = (C573520MUp) splitDataEx;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        this.Q4 = item;
        SetUpGroupInvitePasswordContent setUpGroupInvitePasswordContent = (SetUpGroupInvitePasswordContent) item.LIZIZ;
        String conversationId3 = null;
        if (setUpGroupInvitePasswordContent != null) {
            conversationId = setUpGroupInvitePasswordContent.getConversationId();
        } else {
            conversationId = null;
        }
        this.P4 = conversationId;
        this.M4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kec);
        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.keb);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ke2);
        this.O4 = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.setText(this.itemView.getContext().getString(R.string.__res_0x7f11424f));
        }
        DmtTextView dmtTextView2 = this.M4;
        if (dmtTextView2 != null) {
            C577040MdP c577040MdP = (C577040MdP) this.v2;
            if (c577040MdP != null && (sessionInfo = c577040MdP.LJI) != null) {
                conversationId2 = sessionInfo.getConversationId();
            } else {
                conversationId2 = null;
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId2);
            if (conversationLJII != null) {
                ConversationExtKt.LLIIIZ(conversationLJII);
            }
            String string = this.itemView.getContext().getString(R.string.__res_0x7f11424c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            dmtTextView2.setText(string);
        }
        DmtTextView dmtTextView3 = this.N4;
        if (dmtTextView3 != null) {
            dmtTextView3.setText(this.itemView.getContext().getString(R.string.__res_0x7f114251));
        }
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kde);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kdf);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kdg);
        C0MWH.LIZ(remoteImageView, C1754270vdu.LIZLLL().LJJIIJ(C1723450uqC.LIZ().LJII(this.P4)), "FansGroupGuideAfterCreateViewHolder");
        simpleDraweeView.setImageResource(R.drawable.im_icon_fansgroup_guide_plus);
        simpleDraweeView.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_bg_fans_group_guide_puls));
        remoteImageView.setVisibility(0);
        simpleDraweeView.setVisibility(0);
        imageView.setVisibility(8);
        DmtTextView dmtTextView4 = this.O4;
        if (dmtTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS40S0100000_2(this, 2437));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kdf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2439));
        SessionInfo sessionInfo2 = item.LJI;
        if (sessionInfo2 != null) {
            conversationId3 = sessionInfo2.getConversationId();
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ, "get(...)");
        if (C1845650y1I.LIZJ(c1754050vdYLJ, conversationId3)) {
            DEmojiConfig dEmojiConfigLJI = IMResourceManager.LJI();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            InteractiveLogicApi interactiveLogicApi = (InteractiveLogicApi) RipsDslKt.getRipsService(context, InteractiveLogicApi.class, RipsScene.ChatRoom);
            if (interactiveLogicApi != null && (dEmojiConfigLJI instanceof DEmojiConfig)) {
                interactiveLogicApi.play(new C1735980vAP(dEmojiConfigLJI));
            } else {
                KeyWordAnimateViewModel keyWordAnimateViewModelLIZ = C1714980ucX.LIZ(this.itemView.getContext());
                if (keyWordAnimateViewModelLIZ != null && (nextLiveDataYk1 = keyWordAnimateViewModelLIZ.Yk1()) != null) {
                    nextLiveDataYk1.postValue(dEmojiConfigLJI);
                }
            }
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ2, "get(...)");
            C1845650y1I.LIZLLL(c1754050vdYLJ2, conversationId3, false);
        }
    }
}
