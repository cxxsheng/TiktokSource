package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImShootReplyKConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0yNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1859500yNd extends AbstractC1859160yN5 {
    @Override // X.AbstractC1859160yN5
    public String LIZJ() {
        return "shoot";
    }

    @Override // X.AbstractC1859160yN5
    public final void LIZLLL() {
    }

    @Override // X.AbstractC1859160yN5
    public final void LJ() {
    }

    @Override // X.AbstractC1859160yN5
    public void LJFF(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
    }

    public int LJIIIIZZ() {
        return R.drawable.im_reply_media_shoot;
    }

    @Override // X.AbstractC1859160yN5
    public final Pair<View, ViewGroup.LayoutParams> LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImageView imageView = null;
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1a6f, null);
        if (viewInflate != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m_1_res_0x7f0a5901)) != null) {
            imageView.setImageResource(LJIIIIZZ());
            imageView.setBackgroundResource(0);
        }
        C1435805cv.LIZJ(imageView, C0FEA.LIZ(R.string.__res_0x7f113d99));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(DuxUnitExtensionKt.LJII(48.0f), DuxUnitExtensionKt.LJII(34.0f));
        layoutParams.setMarginEnd(DuxUnitExtensionKt.LJII(8.0f));
        Intrinsics.checkNotNull(viewInflate);
        return new Pair<>(viewInflate, layoutParams);
    }

    @Override // X.AbstractC1859160yN5
    public boolean LIZ(AbstractC1859050yMu baseSession, Conversation conversation, int i) {
        IMUser iMUserLJJLJLI;
        String strLJJLJ;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(baseSession, "baseSession");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (baseSession.LJJII() != 0 || !(baseSession instanceof ChatSession)) {
            return false;
        }
        ChatSession chatSession = (ChatSession) baseSession;
        if (chatSession.LJJ() != 0 || (iMUserLJJLJLI = chatSession.LJJLJLI("ShootAction")) == null || iMUserLJJLJLI.getFollowStatus() != 2) {
            return false;
        }
        IMUser iMUserLJJLJLI2 = chatSession.LJJLJLI("ShootAction");
        if (iMUserLJJLJLI2 != null && iMUserLJJLJLI2.getCommerceUserLevel() > 0) {
            return false;
        }
        User userLIZIZ = C0FQE.LIZIZ();
        if ((userLIZIZ != null && userLIZIZ.getCommerceUserLevel() > 0) || ConversationExtKt.LLD(conversation)) {
            return false;
        }
        HashMap<String, String> mapLJIIIIZZ = chatSession.LJIIIIZZ();
        if (mapLJIIIIZZ != null && (str2 = mapLJIIIIZZ.get("enter_method")) != null && str2.equals("chat_manage")) {
            return false;
        }
        HashMap<String, String> mapLJIIIIZZ2 = chatSession.LJIIIIZZ();
        if (mapLJIIIIZZ2 != null && (str = mapLJIIIIZZ2.get("enter_method")) != null && str.equals("chat_manage_recommend")) {
            return false;
        }
        Lazy lazy = TopKFriendsManager.LIZ;
        IMUser iMUserLJJLJLI3 = chatSession.LJJLJLI("ShootAction");
        if (iMUserLJJLJLI3 == null || (strLJJLJ = iMUserLJJLJLI3.getSecUid()) == null) {
            strLJJLJ = chatSession.LJJLJ();
        }
        ImShootReplyKConfigSettings.LIZ.getClass();
        if (!TopKFriendsManager.LJI(ImShootReplyKConfigSettings.LIZ(), strLJJLJ)) {
            return false;
        }
        return PlatformAbility.LIZIZ.getAvTools().LJIIZILJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJII(android.content.Context r7, com.bytedance.im.core.model.Conversation r8, X.AbstractC1859050yMu r9) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = 0
            if (r9 == 0) goto L88
            int r0 = r9.LJJ()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L88
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L74
            com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType r4 = com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType.TypeStranger
        L1b:
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession
            if (r0 == 0) goto L72
            r1 = r9
            com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession r1 = (com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession) r1
            java.lang.String r0 = "ShootAction"
            com.ss.android.ugc.aweme.im.service.model.IMUser r3 = r1.LJJLJLI(r0)
        L28:
            X.0LKR r2 = new X.0LKR
            int r0 = r4.getIntValue()
            r2.<init>(r0)
            if (r9 == 0) goto L37
            java.lang.String r5 = r9.LJIIZILJ()
        L37:
            r2.LIZLLL = r5
            java.lang.String r0 = "message"
            r2.LJI = r0
            java.lang.String r0 = "click_message"
            r2.LJII = r0
            if (r3 == 0) goto L4f
            java.lang.String r0 = r3.getUid()
            r2.LIZIZ = r0
            java.lang.String r0 = r3.getSecUid()
            r2.LIZJ = r0
        L4f:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo$Companion r1 = com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo.Companion
            com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r2.LIZ()
            r1.getClass()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r2 = com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo.Companion.LIZJ(r7, r0, r3, r8)
            if (r8 == 0) goto L8b
            java.lang.String r1 = r8.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.setConversationId(r1)
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            r0.LJJLI(r7, r2)
            return
        L72:
            r3 = r5
            goto L28
        L74:
            int r0 = r2.intValue()
            if (r0 != 0) goto L7d
            com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType r4 = com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType.TypeFriend
            goto L1b
        L7d:
            int r1 = r2.intValue()
            r0 = 20
            if (r1 != r0) goto L88
            com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType r4 = com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType.TypeGroup
            goto L1b
        L88:
            com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType r4 = com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType.TypeGroup
            goto L1b
        L8b:
            java.lang.String r0 = "发生异常"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1859500yNd.LJII(android.content.Context, com.bytedance.im.core.model.Conversation, X.0yMu):void");
    }

    @Override // X.AbstractC1859160yN5
    public void LJI(Context context, AbstractC1859050yMu abstractC1859050yMu, Conversation conversation, AvatarImageView avatarImageView, View view) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        LJII(context, conversation, abstractC1859050yMu);
    }
}
