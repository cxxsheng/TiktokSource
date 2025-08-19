package X;

import Y.ACallableS25S0110000_13;
import Y.ATListenerS620S0100000_13;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultChatRoomFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.IIMChatRoomFlavorService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.ABLongArticle;
import com.ss.android.ugc.aweme.im.abtest.IMVideoPlayCacheOnCardClick;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgCardClickMissingFix;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemusicsimple.ShareMusicSimpleCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharepoi.SharePoiCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.AtFriendInteractContent;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgDetailActivity;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.file.service.DefaultFileStrategyService;
import com.ss.android.ugc.aweme.im.sdk.chat.file.service.IFileStrategyService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HotspotCommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMusicContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0McB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC576280McB implements InterfaceC576230Mc6 {
    public final int a;
    public final int b;
    public ViewGroup c;
    public View d;
    public InterfaceC576170Mc0 e;
    public final Context f;
    public RefMsgHint g;
    public final ViewOnTouchListenerC1745780vQD h;

    public boolean LIZJ() {
        return true;
    }

    public boolean LIZLLL() {
        return true;
    }

    public boolean LJI() {
        return true;
    }

    public void LJIIIZ() {
    }

    public int LJIIJJI() {
        return 0;
    }

    public C571770MNw LJIIL() {
        return null;
    }

    public int LJIILJJIL(boolean z) {
        return z ? 8388613 : 8388611;
    }

    public void LJIILL() {
        this.g = null;
    }

    public void LJIILLIIL(Boolean bool) {
    }

    public void LJIIZILJ(Boolean bool, Integer num) {
    }

    public void LJIJ(C1853250yDY event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public int LJIJI(boolean z) {
        return z ? 8388613 : 8388611;
    }

    public int LJIIJ() {
        InterfaceC576230Mc6.LJIIL.getClass();
        return C576220Mc5.LIZIZ;
    }

    public void LJFF() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.f), this.b, this.c, false);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ATListenerS620S0100000_13(this, 0));
        }
    }

    public boolean LJII() {
        View contentView;
        InterfaceC576170Mc0 interfaceC576170Mc0;
        InterfaceC576170Mc0 interfaceC576170Mc02 = this.e;
        if (interfaceC576170Mc02 == null || (contentView = interfaceC576170Mc02.getContentView()) == null || (interfaceC576170Mc0 = this.e) == null) {
            return false;
        }
        return interfaceC576170Mc0.handleContentLongClick(contentView);
    }

    public void LJIIIIZZ() {
        Message currentMsg;
        Context context = this.f;
        final RefMsgHint refMsgHint = this.g;
        Intrinsics.checkNotNullParameter(context, "context");
        if (refMsgHint != null && (currentMsg = refMsgHint.getCurrentMsg()) != null && C576650Mcm.LIZ(refMsgHint)) {
            String conversationId = currentMsg.getConversationId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(currentMsg.getUuid());
            sb.append('_');
            sb.append(refMsgHint.getRefMsgId());
            String strRelease = StringBuilderCache.release(sb);
            WeakHashMap<Context, Map<String, Set<String>>> weakHashMap = C576790Md0.LIZ;
            Intrinsics.checkNotNull(conversationId);
            if (!C576310McE.LIZIZ(weakHashMap, context, conversationId, strRelease)) {
                C576310McE.LIZ(weakHashMap, context, conversationId, strRelease);
                C1745320vPT.LIZ().LJFF(refMsgHint.getRefMsgId(), C1723450uqC.LIZ().LJII(conversationId), new IRequestListener<Message>() { // from class: X.0McJ
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("RefMsg Detail Error ");
                        sb2.append(iMError);
                        IMLog.e("IMPunishFoldMob", StringBuilderCache.release(sb2));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message) {
                        Message message2 = message;
                        if (message2 != null) {
                            ImTask.callInBackground("IMPunishFoldMob_tryMobRiskMessageShow", new ACallableS25S0110000_13(message2, C577270Mdm.LJFF(refMsgHint), 3));
                        }
                    }
                });
            }
        }
    }

    public void LJIILIIL() {
        final Message currentMsg;
        InterfaceC576170Mc0 interfaceC576170Mc0;
        final View contentView;
        InterfaceC576170Mc0 interfaceC576170Mc02;
        final SessionInfo sessionInfo;
        ReferenceInfo referenceInfo;
        Long l;
        final List listEmptyList;
        View contentView2;
        Context context;
        FragmentActivity fragmentActivity;
        InterfaceC576170Mc0 interfaceC576170Mc03 = this.e;
        if (interfaceC576170Mc03 != null && (currentMsg = interfaceC576170Mc03.getCurrentMsg()) != null && (interfaceC576170Mc0 = this.e) != null && (contentView = interfaceC576170Mc0.getContentView()) != null && (interfaceC576170Mc02 = this.e) != null && (sessionInfo = interfaceC576170Mc02.getSessionInfo()) != null && (referenceInfo = currentMsg.getReferenceInfo()) != null && (l = referenceInfo.referenced_message_id) != null) {
            long jLongValue = l.longValue();
            C576700Mcr c576700Mcr = C576700Mcr.LIZ;
            ReferenceInfo referenceInfo2 = currentMsg.getReferenceInfo();
            c576700Mcr.getClass();
            if (C576700Mcr.LJ(referenceInfo2)) {
                return;
            }
            Context context2 = contentView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            final AdapterController adapterController = (AdapterController) InjectionViewModelKt.LIZIZ(context2, "DelegateAdapter");
            final MessageCardRequestManager messageCardRequestManager = null;
            List listLJIILLIIL = null;
            messageCardRequestManager = null;
            messageCardRequestManager = null;
            if (MsgExtKt.LIZIZ(currentMsg)) {
                C574830MZq c574830MZq = C574830MZq.LIZ;
                Context context3 = contentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                Activity activityLIZIZ = IMExtensionsKt.LIZIZ(context3);
                if (activityLIZIZ instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activityLIZIZ;
                } else {
                    fragmentActivity = null;
                }
                RefMsgHint refMsgHint = this.g;
                if (adapterController != null) {
                    listLJIILLIIL = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY);
                }
                c574830MZq.getClass();
                C574830MZq.LIZ(fragmentActivity, sessionInfo, currentMsg, refMsgHint, listLJIILLIIL);
            } else {
                InterfaceC576170Mc0 interfaceC576170Mc04 = this.e;
                if (interfaceC576170Mc04 != null && (contentView2 = interfaceC576170Mc04.getContentView()) != null && (context = contentView2.getContext()) != null) {
                    messageCardRequestManager = (MessageCardRequestManager) InjectionViewModelKt.LIZIZ(context, "message_card_request_manager");
                }
                String conversationId = currentMsg.getConversationId();
                Context context4 = contentView.getContext();
                Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                final FragmentActivity fragmentActivity2 = (FragmentActivity) context4;
                Context context5 = contentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                final AbstractC1714740uc9 abstractC1714740uc9 = (AbstractC1714740uc9) InjectionViewModelKt.LIZIZ(context5, "message_model");
                if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (fragmentActivity2 != null && abstractC1714740uc9 != null && listEmptyList != null && adapterController != null) {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                    if (conversationLJII != null && conversationLJII.isThreadChat() && conversationLJII.getRootMessageId() == jLongValue) {
                        conversationLJII = C1723450uqC.LIZ().LJI(Long.valueOf(conversationLJII.getRootConversationShortId()));
                    }
                    C1745320vPT.LIZ().LJFF(jLongValue, conversationLJII, new IRequestListener<Message>() { // from class: X.0MZx
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            C1745020vOz.LJFF(fragmentActivity2, R.string.__res_0x7f114846);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("RefMsg Detail Error ");
                            sb.append(iMError.toString());
                            IMLog.e("ClickUtils", StringBuilderCache.release(sb));
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Message message) {
                            IFileStrategyService iFileStrategyServiceLIZ;
                            String orderNo;
                            ChapterShareContent chapterShareContent;
                            HotspotCommentShareContent hotspotCommentShareContent;
                            CommentShareContent commentShareContent;
                            String commentId;
                            Message message2 = message;
                            if (message2 != null && !CommonExtKt.LJJJLL(message2) && !message2.isRecalled()) {
                                Object obj = C581660Mkr.LIZ;
                                C1724700usD.LJIILLIIL("show_quote_detail", sessionInfo.isGroupChat(), sessionInfo.getConversationId(), message2, "");
                                if (message2.getMsgType() == 7) {
                                    TextContent textContent = (TextContent) C576640Mcl.LIZ(message2);
                                    C1732430v4g.LJIIJJI(message2, textContent, textContent.getText(), contentView, message2.getMsgType());
                                    return;
                                }
                                if (C1729600v07.LJJJJ(message2)) {
                                    BaseContent baseContentLIZ = C576640Mcl.LIZ(message2);
                                    if (baseContentLIZ instanceof StoryVideoContent) {
                                        View view = contentView;
                                        C1732430v4g.LJIIJ(view, baseContentLIZ, message2, view, true, listEmptyList, abstractC1714740uc9, sessionInfo);
                                        return;
                                    } else {
                                        if (!(baseContentLIZ instanceof TextContent)) {
                                            return;
                                        }
                                        TextContent textContent2 = (TextContent) baseContentLIZ;
                                        C1732430v4g.LJIIJJI(message2, textContent2, textContent2.getText(), contentView, 7);
                                        return;
                                    }
                                }
                                if (C1729600v07.LJJJIL(message2)) {
                                    C576640Mcl.LIZ(message2);
                                    C1732430v4g.LJIIIIZZ(message2, contentView, true, listEmptyList, abstractC1714740uc9, sessionInfo);
                                    return;
                                }
                                if (message2.getMsgType() == 2) {
                                    C576640Mcl.LIZ(message2);
                                    C1732430v4g.LJIIIIZZ(message2, contentView, true, listEmptyList, abstractC1714740uc9, sessionInfo);
                                    return;
                                }
                                if (message2.getMsgType() == 8 || message2.getMsgType() == 77 || message2.getMsgType() == 12 || (ABLongArticle.LIZ() && message2.getMsgType() == 168)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(message2.getIndex());
                                    sb.append("");
                                    String strRelease = StringBuilderCache.release(sb);
                                    Bundle bundle = new Bundle();
                                    BaseContent baseContentLIZ2 = C576640Mcl.LIZ(message2);
                                    if (baseContentLIZ2 instanceof SharePhotosContent) {
                                        SharePhotosContent sharePhotosContent = (SharePhotosContent) baseContentLIZ2;
                                        if (sharePhotosContent.getImageCount() > 1) {
                                            strRelease = sharePhotosContent.getItemId();
                                            UrlModel coverUrlV2 = sharePhotosContent.getCoverUrlV2();
                                            if (coverUrlV2 != null && coverUrlV2.getUrlList() != null && !coverUrlV2.getUrlList().isEmpty()) {
                                                bundle.putSerializable("cover_model_url", coverUrlV2);
                                            }
                                        }
                                    }
                                    if (C1847680y4Z.LIZIZ.LJII(Integer.valueOf(message2.getMsgType()), null) && IMVideoPlayCacheOnCardClick.LIZ()) {
                                        PlatformAbility.LIZIZ.getCommonFeed().LJIJJLI(message2, "click_RefMsg");
                                    }
                                    View view2 = contentView;
                                    AbstractC1714740uc9 abstractC1714740uc92 = abstractC1714740uc9;
                                    SessionInfo sessionInfo2 = sessionInfo;
                                    C1732430v4g.LJFF(view2, message2, strRelease, false, abstractC1714740uc92, sessionInfo2, listEmptyList, bundle, false, false, C1732430v4g.LIZJ(message2, sessionInfo2.getEnterFromForMob(), "click_RefAweme"));
                                    return;
                                }
                                if (message2.getMsgType() != 5 && message2.getMsgType() != 51) {
                                    if (message2.getMsgType() == 31) {
                                        AtFriendInteractContent atFriendInteractContent = (AtFriendInteractContent) C576640Mcl.LIZ(message2);
                                        C1732430v4g.LJIIJJI(message2, atFriendInteractContent, atFriendInteractContent.getText(), contentView, 7);
                                        return;
                                    }
                                    if (message2.getMsgType() == 24) {
                                        C1732430v4g.LJII((ShareMiniAppContent) C576640Mcl.LIZ(message2), sessionInfo, contentView, currentMsg);
                                        return;
                                    }
                                    int i = 0;
                                    if (message2.getMsgType() == 105) {
                                        final Message message3 = currentMsg;
                                        SessionInfo sessionInfo3 = sessionInfo;
                                        View view3 = contentView;
                                        AbstractC1714740uc9 messageModel = abstractC1714740uc9;
                                        List messageList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY);
                                        Intrinsics.checkNotNullParameter(message3, "<this>");
                                        Intrinsics.checkNotNullParameter(messageModel, "messageModel");
                                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                                        if (((Boolean) ImRefMsgCardClickMissingFix.LIZ.getValue()).booleanValue()) {
                                            C1724700usD.LJIILL(message3, message2);
                                        }
                                        if (sessionInfo3 == null || view3 == null) {
                                            return;
                                        }
                                        if (!C1732790v5G.LJIIIIZZ(message2)) {
                                            ToastUtils.showToast(view3.getContext(), C0FEA.LIZ(R.string.__res_0x7f113d38));
                                            C574910MZy.LIZJ(message3, "aweme_invalid");
                                            return;
                                        }
                                        if (!message3.isRecalled() && !message3.isDeleted()) {
                                            if (!message2.isRecalled() && !message2.isDeleted()) {
                                                if (IMVideoPlayCacheOnCardClick.LIZ()) {
                                                    PlatformAbility.LIZIZ.getCommonFeed().LJIJJLI(message3, "click_RefComment");
                                                }
                                                BaseContent baseContentLIZ3 = C576640Mcl.LIZ(message2);
                                                if (baseContentLIZ3 instanceof CommentShareContent) {
                                                    commentShareContent = (CommentShareContent) baseContentLIZ3;
                                                } else {
                                                    commentShareContent = null;
                                                }
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append(Long.valueOf(message2.getIndex()));
                                                sb2.append("");
                                                String strRelease2 = StringBuilderCache.release(sb2);
                                                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(message2);
                                                Bundle bundle2 = new Bundle();
                                                if (commentShareContent != null) {
                                                    commentId = commentShareContent.getCommentId();
                                                } else {
                                                    commentId = null;
                                                }
                                                bundle2.putString("cid", commentId);
                                                bundle2.putInt("comment_list_tab", 1);
                                                PlatformAbility.LIZIZ.getDetailFeed().LJFF();
                                                if (CommonExtKt.LJIL(message2)) {
                                                    i = 1;
                                                }
                                                bundle2.putInt("comment_unvisible", i ^ 1);
                                                C1732450v4i c1732450v4i = new C1732450v4i();
                                                c1732450v4i.LIZJ = new InterfaceC1732470v4k() { // from class: X.0MZz
                                                    @Override // X.InterfaceC1732470v4k
                                                    public final void onFailed(String reason) {
                                                        Intrinsics.checkNotNullParameter(reason, "reason");
                                                        C574910MZy.LIZJ(message3, reason);
                                                    }
                                                };
                                                C1732430v4g.LJFF(view3, message2, strRelease2, false, messageModel, sessionInfo3, listMutableListOf, bundle2, false, false, c1732450v4i);
                                                return;
                                            }
                                            C574910MZy.LIZJ(message3, "recalled_or_deleted");
                                            return;
                                        }
                                        C574910MZy.LIZJ(message3, "recalled_or_deleted");
                                        return;
                                    }
                                    if (message2.getMsgType() == 120) {
                                        Message message4 = currentMsg;
                                        SessionInfo sessionInfo4 = sessionInfo;
                                        View view4 = contentView;
                                        Intrinsics.checkNotNullParameter(message4, "<this>");
                                        if (sessionInfo4 == null || view4 == null) {
                                            return;
                                        }
                                        if (!CommonExtKt.LJIL(message2)) {
                                            ToastUtils.showToast(view4.getContext(), C0FEA.LIZ(R.string.__res_0x7f113d38));
                                            return;
                                        }
                                        if (message4.isRecalled() || message4.isDeleted() || message2.isRecalled() || message2.isDeleted()) {
                                            return;
                                        }
                                        BaseContent baseContentLIZ4 = C576640Mcl.LIZ(message2);
                                        if (!(baseContentLIZ4 instanceof HotspotCommentShareContent) || (hotspotCommentShareContent = (HotspotCommentShareContent) baseContentLIZ4) == null) {
                                            return;
                                        }
                                        C571670MNm.LIZ(hotspotCommentShareContent);
                                        return;
                                    }
                                    if (message2.getMsgType() == 154) {
                                        Message message5 = currentMsg;
                                        SessionInfo sessionInfo5 = sessionInfo;
                                        View view5 = contentView;
                                        AbstractC1714740uc9 messageModel2 = abstractC1714740uc9;
                                        List messageList2 = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY);
                                        Intrinsics.checkNotNullParameter(message5, "<this>");
                                        Intrinsics.checkNotNullParameter(messageModel2, "messageModel");
                                        Intrinsics.checkNotNullParameter(messageList2, "messageList");
                                        if (sessionInfo5 == null || view5 == null) {
                                            return;
                                        }
                                        if (!C1732790v5G.LJIIIIZZ(message2)) {
                                            ToastUtils.showToast(view5.getContext(), C0FEA.LIZ(R.string.__res_0x7f114452));
                                            return;
                                        }
                                        if (message5.isRecalled() || message5.isDeleted() || message2.isRecalled() || message2.isDeleted()) {
                                            return;
                                        }
                                        BaseContent baseContentLIZ5 = C576640Mcl.LIZ(message2);
                                        if (!(baseContentLIZ5 instanceof ChapterShareContent) || (chapterShareContent = (ChapterShareContent) baseContentLIZ5) == null) {
                                            return;
                                        }
                                        C572060MOz.LIZJ(message2, sessionInfo5, view5, chapterShareContent, messageModel2, messageList2);
                                        return;
                                    }
                                    if (message2.getMsgType() == 83) {
                                        RefContent refContent = (RefContent) C576640Mcl.LIZ(message2);
                                        C1732430v4g.LJIIJJI(message2, refContent, refContent.getText(), contentView, message2.getMsgType());
                                        return;
                                    }
                                    if (message2.getMsgType() == 152) {
                                        GroupChainsContent groupChainsContent = (GroupChainsContent) C576640Mcl.LIZ(message2);
                                        C1732430v4g.LJIIJJI(message2, groupChainsContent, C581720Mkx.LJ(groupChainsContent, -1), contentView, message2.getMsgType());
                                        return;
                                    }
                                    if (message2.getMsgType() == 104 && !C539450Kyy.LIZJ(message2)) {
                                        TextContent textContent3 = (TextContent) C576640Mcl.LIZ(message2);
                                        IMOnceViewMsgHelper.LJII(message2);
                                        C1732430v4g.LJIIJJI(message2, textContent3, textContent3.getText(), contentView, message2.getMsgType());
                                        return;
                                    }
                                    if (message2.getMsgType() == 108) {
                                        ShareCloseFriendContent shareCloseFriendContent = (ShareCloseFriendContent) C576640Mcl.LIZ(message2);
                                        if (shareCloseFriendContent == null) {
                                            return;
                                        }
                                        IIMChatRoomFlavorService iIMChatRoomFlavorServiceLIZLLL = DefaultChatRoomFlavorService.LIZLLL();
                                        String itemId = shareCloseFriendContent.getItemId();
                                        shareCloseFriendContent.getItemId();
                                        iIMChatRoomFlavorServiceLIZLLL.LIZ(itemId, null);
                                        return;
                                    }
                                    if (message2.getMsgType() == 110) {
                                        BaseContent baseContentLIZ6 = C576640Mcl.LIZ(message2);
                                        if (!(baseContentLIZ6 instanceof ImBulletViewContent)) {
                                            return;
                                        }
                                        Message message6 = currentMsg;
                                        ImBulletViewContent imBulletViewContent = (ImBulletViewContent) baseContentLIZ6;
                                        View view6 = contentView;
                                        SessionInfo sessionInfo6 = sessionInfo;
                                        if (C0IRJ.LIZIZ && imBulletViewContent.getItemId() != null) {
                                            if (C1847680y4Z.LIZIZ.LJII(Integer.valueOf(message2.getMsgType()), imBulletViewContent) && IMVideoPlayCacheOnCardClick.LIZ()) {
                                                PlatformAbility.LIZIZ.getCommonFeed().LJIJJLI(message2, "click_RefBulletMsg");
                                            }
                                            C1724700usD.LJIILL(message6, message2);
                                            C1732430v4g.LJFF(view6, message2, imBulletViewContent.getItemId(), false, null, sessionInfo6, Arrays.asList(message2), null, false, false, C1732430v4g.LIZJ(message2, sessionInfo6.getEnterFromForMob(), "click_RefBulletMsg"));
                                            return;
                                        }
                                        String schema = imBulletViewContent.getSchema();
                                        if (PlatformAbility.LIZIZ.getShare().isMarkTimeShareReceiverEnable() && imBulletViewContent.getAwemeInfo() != null && imBulletViewContent.getAwemeInfo().getShareWithTime() != null && imBulletViewContent.getAwemeInfo().getShareWithTime().intValue() > 0) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(schema);
                                            sb3.append("&share_with_timestamp=");
                                            sb3.append(imBulletViewContent.getAwemeInfo().getShareWithTime());
                                            schema = StringBuilderCache.release(sb3);
                                        }
                                        if (schema == null || schema.isEmpty()) {
                                            return;
                                        }
                                        C1726060uuP.LIZJ(schema, "share_bullet", "smart_router");
                                        return;
                                    }
                                    if (message2.getMsgType() == 118) {
                                        C1732430v4g.LJI(message2, (ExchangeAnswerContent) C576640Mcl.LIZ(message2), "answer_detail", "chat");
                                        return;
                                    }
                                    if (message2.getMsgType() == 117) {
                                        C1732430v4g.LJIIIZ((ShareLongVideoContent) C576640Mcl.LIZ(message2));
                                        return;
                                    }
                                    if (C1729600v07.LJJJJJL(message2)) {
                                        BaseContent baseContentLIZ7 = C576640Mcl.LIZ(message2);
                                        if ((baseContentLIZ7 instanceof TransferContent) && (contentView.getContext() instanceof FragmentActivity)) {
                                            String orderNo2 = ((TransferContent) baseContentLIZ7).getOrderNo();
                                            if (orderNo2 == null) {
                                                return;
                                            }
                                            PlatformAbility.LIZIZ.getAwemeFund().LIZLLL((FragmentActivity) contentView.getContext(), message2, orderNo2);
                                            return;
                                        }
                                        if (!(baseContentLIZ7 instanceof GroupSplitBillContent) || !(contentView.getContext() instanceof FragmentActivity) || (orderNo = ((GroupSplitBillContent) baseContentLIZ7).getOrderNo()) == null) {
                                            return;
                                        }
                                        PlatformAbility.LIZIZ.getAwemeFund().LJ((FragmentActivity) contentView.getContext(), message2, orderNo);
                                        return;
                                    }
                                    if (message2.getMsgType() != 141 && message2.getMsgType() != 153) {
                                        if (message2.getMsgType() == 25) {
                                            if (!C231900oE.LIZ) {
                                                return;
                                            }
                                            BaseContent baseContentLIZ8 = C576640Mcl.LIZ(message2);
                                            int i2 = C571300MMb.U4;
                                            C0MN8.LIZ(message2, baseContentLIZ8, null);
                                            return;
                                        }
                                        if (message2.getMsgType() == 150) {
                                            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFileStrategyService.class, false);
                                            if (serviceFromMap != null) {
                                                iFileStrategyServiceLIZ = (IFileStrategyService) serviceFromMap;
                                            } else {
                                                iFileStrategyServiceLIZ = DefaultFileStrategyService.LIZ();
                                            }
                                            if (iFileStrategyServiceLIZ.supportFileFuction()) {
                                                C536190Kti.LIZ(null, contentView.getContext(), message2);
                                                return;
                                            } else {
                                                C1745020vOz.LJFF(fragmentActivity2, R.string.__res_0x7f1145f8);
                                                return;
                                            }
                                        }
                                        if (ImRefMsgUIOptExp.LIZ() && message2.getMsgType() == 87) {
                                            PlatformAbility.LIZIZ.getDsp().LIZJ(message2, C576640Mcl.LIZ(message2), contentView.getContext());
                                            return;
                                        }
                                        if (message2.getMsgType() == 22) {
                                            BaseContent baseContentLIZ9 = C576640Mcl.LIZ(message2);
                                            if (!(baseContentLIZ9 instanceof ShareMusicContent)) {
                                                return;
                                            }
                                            ShareMusicSimpleCellUI.jumpToMusicDetail((ShareMusicContent) baseContentLIZ9, sessionInfo);
                                            return;
                                        }
                                        if (message2.getMsgType() == 502) {
                                            PlatformAbility.LIZIZ.getLocation().LIZ(contentView.getContext(), C576640Mcl.LIZ(message2), "click_ref_msg");
                                            return;
                                        }
                                        if (message2.getMsgType() == 20) {
                                            BaseContent baseContentLIZ10 = C576640Mcl.LIZ(message2);
                                            if (!(baseContentLIZ10 instanceof SharePoiContent)) {
                                                return;
                                            }
                                            SharePoiCellUI.Companion.getClass();
                                            C570480MIx.LIZ(messageCardRequestManager, message2, sessionInfo, (SharePoiContent) baseContentLIZ10);
                                            return;
                                        }
                                        if (message2.getMsgType() != 167) {
                                            return;
                                        }
                                        BaseContent baseContentLIZ11 = C576640Mcl.LIZ(message2);
                                        if (!(baseContentLIZ11 instanceof CommentPageReplyContent)) {
                                            return;
                                        }
                                        String jumpUrl = ((CommentPageReplyContent) baseContentLIZ11).getJumpUrl();
                                        if (TextUtils.isEmpty(jumpUrl)) {
                                            return;
                                        }
                                        SmartRouter.buildRoute(contentView.getContext(), jumpUrl).open();
                                        return;
                                    }
                                    BaseContent baseContentLIZ12 = C576640Mcl.LIZ(message2);
                                    if (!(baseContentLIZ12 instanceof ShootTogetherContent)) {
                                        return;
                                    }
                                    ShootTogetherContent shootTogetherContent = (ShootTogetherContent) baseContentLIZ12;
                                    View view7 = contentView;
                                    List list = listEmptyList;
                                    AbstractC1714740uc9 abstractC1714740uc93 = abstractC1714740uc9;
                                    SessionInfo sessionInfo7 = sessionInfo;
                                    if (shootTogetherContent.getMixPhotosStatus() == null || !ShootTogetherHelper.LIZ.LIZ(message2, shootTogetherContent.getMixPhotosStatus())) {
                                        return;
                                    }
                                    if (sessionInfo7 != null && sessionInfo7.isThreadRoot()) {
                                        return;
                                    }
                                    if (shootTogetherContent.getMixPhotosStatus().intValue() == 3) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("");
                                        sb4.append(message2.getMsgId());
                                        C1732430v4g.LJ(view7, message2, StringBuilderCache.release(sb4), false, abstractC1714740uc93, sessionInfo7, list, null);
                                        return;
                                    }
                                    if (shootTogetherContent instanceof NewShootTogetherContent) {
                                        C1726060uuP.LIZJ(Uri.parse("//im/activity/chat_mix_photo_detail").buildUpon().appendQueryParameter("cid", sessionInfo7.getConversationId()).appendQueryParameter("message_id", String.valueOf(message2.getMsgId())).appendQueryParameter("enter_from", "chat").appendQueryParameter("enter_method", "click_ref_group_photo_card").appendQueryParameter("to_new_photo_detail", ProfileManager.VERSION).build().toString(), "shoot_together_initial", "smart_router");
                                        return;
                                    } else if (shootTogetherContent.getMixPhotosStatus().intValue() == 0) {
                                        PlatformAbility.LIZIZ.getShoot().LIZIZ(message2);
                                        return;
                                    } else {
                                        if (shootTogetherContent.getMixPhotosStatus().intValue() != 2) {
                                            return;
                                        }
                                        C1726060uuP.LIZJ(Uri.parse("//im/activity/chat_mix_photo").buildUpon().appendQueryParameter("cid", sessionInfo7.getConversationId()).appendQueryParameter("enter_from", "chat").appendQueryParameter("enter_method", "click_ref_group_photo_card").appendQueryParameter("show_launch_directly", ProfileManager.VERSION).build().toString(), "shoot_together_initial", "smart_router");
                                        return;
                                    }
                                }
                                EmojiContent emojiContent = (EmojiContent) C576640Mcl.LIZ(message2);
                                if (emojiContent.getType() == 505) {
                                    View view8 = contentView;
                                    int type = emojiContent.getType();
                                    Intent intent = new Intent(view8.getContext(), (Class<?>) RefMsgDetailActivity.class);
                                    Bundle bundle3 = new Bundle();
                                    intent.putExtra("key_msg_type", type);
                                    intent.putExtras(bundle3);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(view8.getContext(), intent);
                                    return;
                                }
                                View view9 = contentView;
                                int msgType = message2.getMsgType();
                                Intent intent2 = new Intent(view9.getContext(), (Class<?>) RefMsgDetailActivity.class);
                                Bundle bundle4 = new Bundle();
                                intent2.putExtra("key_emoji_width", emojiContent.getWidth());
                                intent2.putExtra("key_emoji_height", emojiContent.getHeight());
                                intent2.putExtra("key_emoji_type", emojiContent.getImageType());
                                bundle4.putSerializable("key_emoji_remote_url", emojiContent.getUrl());
                                if (emojiContent.getSpecialResourceType() != 5) {
                                    bundle4.putSerializable("key_emoji_local_url", emojiContent.getLocalUrl(message2));
                                }
                                intent2.putExtra("key_msg_type", msgType);
                                intent2.putExtra("key_content_type", emojiContent.getType());
                                intent2.putExtras(bundle4);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(view9.getContext(), intent2);
                            }
                        }
                    });
                }
            }
            C576790Md0.LJIIJ(this.f, this.g);
        }
    }

    public boolean LIZIZ(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null) {
            return interfaceC576170Mc0.doubleTap(e);
        }
        return false;
    }

    public String LJ(Message message) {
        String refMsgUid;
        String refMsgSecUid;
        boolean z;
        C581270MkE c581270MkEStyleConfigOverlay;
        C580020MiD c580020MiD;
        Intrinsics.checkNotNullParameter(message, "message");
        RefMsgHint refMsgHint = this.g;
        if (refMsgHint != null) {
            refMsgUid = refMsgHint.getRefMsgUid();
        } else {
            refMsgUid = null;
        }
        RefMsgHint refMsgHint2 = this.g;
        if (refMsgHint2 != null) {
            refMsgSecUid = refMsgHint2.getRefMsgSecUid();
        } else {
            refMsgSecUid = null;
        }
        if ((refMsgUid == null || refMsgUid.length() == 0) && (refMsgSecUid == null || refMsgSecUid.length() == 0)) {
            C576020Mbl.LIZ("refMsgUid and RefMsgSecUid is NullOrEmpty when updateTips!");
            return C0FEA.LIZ(R.string.__res_0x7f114ae9);
        }
        RefMsgHint refMsgHint3 = this.g;
        if (refMsgHint3 == null) {
            return null;
        }
        if (MessageExtKt.LJI(message)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0FEA.LIZ(R.string.__res_0x7f114864));
            sb.append(' ');
            message.getConversationId();
            sb.append(C1729700v0H.LJ(refMsgHint3));
            return StringBuilderCache.release(sb);
        }
        String conversationId = message.getConversationId();
        int conversationType = message.getConversationType();
        boolean zIsSelf = message.isSelf();
        String strValueOf = String.valueOf(message.getSender());
        String refMsgUid2 = refMsgHint3.getRefMsgUid();
        String refMsgSecUid2 = refMsgHint3.getRefMsgSecUid();
        Integer numValueOf = Integer.valueOf(refMsgHint3.getRefMsgType());
        BaseContent refMsgContent = refMsgHint3.getRefMsgContent();
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null && (c581270MkEStyleConfigOverlay = interfaceC576170Mc0.styleConfigOverlay()) != null && (c580020MiD = c581270MkEStyleConfigOverlay.LIZJ) != null && c580020MiD.LIZLLL.invoke(refMsgHint3.getRefMsgUid()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return C1729600v07.LJI(conversationId, conversationType, zIsSelf, strValueOf, refMsgUid2, refMsgSecUid2, numValueOf, refMsgContent, z, MessageExtKt.LJI(message));
    }

    public void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        this.g = refMsgHint;
    }

    public AbstractC576280McB(ViewGroup parentView, int i, int i2) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = i;
        this.b = i2;
        this.c = parentView;
        Context context = parentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.f = context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        this.h = new ViewOnTouchListenerC1745780vQD((Activity) context, new InterfaceC1745750vQA() { // from class: X.0McG
            @Override // X.InterfaceC1745750vQA
            public final void LIZ(MotionEvent motionEvent) {
                this.LIZ.LJII();
            }

            @Override // X.InterfaceC1745750vQA
            public final void LIZIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.LJIILIIL();
            }

            @Override // X.InterfaceC1745750vQA
            public void onDeliverEvent(MotionEvent motionEvent) {
                InterfaceC576170Mc0 interfaceC576170Mc0 = this.LIZ.e;
                if (interfaceC576170Mc0 != null) {
                    interfaceC576170Mc0.onDeliverEvent(motionEvent);
                }
            }

            @Override // X.InterfaceC1745750vQA
            public final void onDoubleClick(MotionEvent currentDownEvent) {
                Intrinsics.checkNotNullParameter(currentDownEvent, "currentDownEvent");
                this.LIZ.LIZIZ(currentDownEvent);
            }
        });
    }
}
