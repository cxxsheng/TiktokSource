package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.exview.ExViewStub;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1706430uOk extends ExViewStub {
    public static final List<String> i = new ArrayList();
    public final Context a;
    public DuxImageView b;
    public DuxImageView c;
    public DuxTextView d;
    public View e;
    public String f;
    public final SessionInfo g;
    public Message h;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1a77;
    }

    public void LIZLLL(View view) {
        Message message;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.g == null || (message = this.h) == null) {
            return;
        }
        Set<String> set = C1706630uP4.LIZ;
        if (C1706630uP4.LIZIZ(message) && Intrinsics.areEqual(this.f, ProfileManager.VERSION)) {
            return;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DuxToast.showText(view.getContext(), R.string.__res_0x7f11b489);
            return;
        }
        if (Intrinsics.areEqual(this.f, "3")) {
            C1709650uTw c1709650uTw = C1706420uOj.q;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Message message2 = this.h;
            c1709650uTw.getClass();
            C1709650uTw.LIZ(message2, context);
            return;
        }
        if (Intrinsics.areEqual(this.f, "2")) {
            return;
        }
        C1708980uSr.LJIJ(message, "3");
        LJFF("dislike");
        C1709650uTw c1709650uTw2 = C1706420uOj.q;
        String conversationId = this.g.getConversationId();
        Message message3 = this.h;
        c1709650uTw2.getClass();
        C1709650uTw.LIZIZ(message3, conversationId, true);
    }

    public void LJ(View view) {
        Message message;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.g == null) {
            return;
        }
        Set<String> set = C1706630uP4.LIZ;
        if ((C1706630uP4.LIZIZ(this.h) && !Intrinsics.areEqual(this.f, "0")) || (message = this.h) == null) {
            return;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DuxToast.showText(view.getContext(), R.string.__res_0x7f11b489);
            return;
        }
        if (!Intrinsics.areEqual(this.f, ProfileManager.VERSION)) {
            C1708980uSr.LJIJ(message, ProfileManager.VERSION);
            C1709650uTw c1709650uTw = C1706420uOj.q;
            String conversationId = this.g.getConversationId();
            Message message2 = this.h;
            c1709650uTw.getClass();
            C1709650uTw.LIZIZ(message2, conversationId, false);
            LJFF("like");
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.b = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k4d);
        this.c = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k3__res_0x7f0a4b2c);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k3__res_0x7f0a4b2d);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k4a);
        DuxImageView duxImageView = this.b;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, this, 629));
        }
        View view = this.e;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 630));
        }
    }

    public final void LJFF(String str) {
        String string;
        String secSender;
        String conversationId;
        String conversationId2;
        Long lValueOf;
        SingleSessionInfo singleSessionInfo;
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        c0ff8.LIZ.LJ = "AILikeComponent-mobClick";
        Message message = this.h;
        IMUser fromUser = null;
        if (message != null) {
            string = Long.valueOf(message.getSender()).toString();
        } else {
            string = null;
        }
        c0ff8.LIZ.LIZ = string;
        Message message2 = this.h;
        if (message2 != null) {
            secSender = message2.getSecSender();
        } else {
            secSender = null;
        }
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZIZ = secSender;
        IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
        if (iMUserLJJ == null) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "chat");
        c1849320y7D.LJJIFFI("enter_method", "");
        Message message3 = this.h;
        if (message3 != null) {
            conversationId = message3.getConversationId();
        } else {
            conversationId = null;
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        Message message4 = this.h;
        if (message4 != null) {
            conversationId2 = message4.getConversationId();
        } else {
            conversationId2 = null;
        }
        c1849320y7D.LJJIFFI("ai_name", C1729700v0H.LJIIJ(this.h, iMUserLJJ, conversationId2));
        Message message5 = this.h;
        if (message5 != null) {
            lValueOf = Long.valueOf(message5.getSender());
        } else {
            lValueOf = null;
        }
        c1849320y7D.LJI(lValueOf, "ai_user_id");
        c1849320y7D.LJJIFFI("chat_type", "ai_role");
        c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, "reply");
        c1849320y7D.LJJIFFI("action_type", str);
        Map<String, String> mapBuilder = c1849320y7D.builder();
        Message message6 = this.h;
        if (message6 != null) {
            Set<String> set = C1706630uP4.LIZ;
            String conversationId3 = message6.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId3, "getConversationId(...)");
            boolean zIsSelf = message6.isSelf();
            String strValueOf = String.valueOf(message6.getMsgId());
            SessionInfo sessionInfo = this.g;
            if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null) {
                fromUser = singleSessionInfo.getFromUser();
            }
            C1706630uP4.LIZ(conversationId3, mapBuilder, zIsSelf, strValueOf, fromUser);
        }
        C1866710yZG.LJFF("ai_send_message_judge", mapBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1706430uOk(ViewStub viewStub, Context context) {
        SessionInfo sessionInfo;
        Context context2;
        super(viewStub);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.f = "0";
        if (viewStub != null && (context2 = viewStub.getContext()) != null) {
            sessionInfo = (SessionInfo) RipsDslKt.getRipsValue(context2, SessionInfo.class, null, RipsScene.ChatRoom);
        } else {
            sessionInfo = null;
        }
        this.g = sessionInfo;
    }

    public void LJI(Message msg, boolean z) {
        String uuid;
        String string;
        String secSender;
        SingleSessionInfo singleSessionInfo;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Message message = this.h;
        if (message != null && (uuid = message.getUuid()) != null) {
            ArrayList arrayList = (ArrayList) i;
            if (arrayList.contains(uuid)) {
                return;
            }
            arrayList.add(uuid);
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            c0ff8.LIZ.LJ = "AIMsgLikeView-mobShow";
            Message message2 = this.h;
            IMUser fromUser = null;
            if (message2 != null) {
                string = Long.valueOf(message2.getSender()).toString();
            } else {
                string = null;
            }
            c0ff8.LIZ.LIZ = string;
            Message message3 = this.h;
            if (message3 != null) {
                secSender = message3.getSecSender();
            } else {
                secSender = null;
            }
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZIZ = secSender;
            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
            if (iMUserLJJ != null && IMUserExtKt.LJII(iMUserLJJ)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Set<String> set = C1706630uP4.LIZ;
                String conversationId = msg.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                boolean zIsSelf = msg.isSelf();
                String strValueOf = String.valueOf(msg.getMsgId());
                SessionInfo sessionInfo = this.g;
                if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null) {
                    fromUser = singleSessionInfo.getFromUser();
                }
                C1706630uP4.LIZ(conversationId, linkedHashMap, zIsSelf, strValueOf, fromUser);
                C1866710yZG.LJFF("mp_im_ai_stream_message_bottom_upvote_downvote_button_show", linkedHashMap);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZJ(com.bytedance.im.core.model.Message r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1706430uOk.LIZJ(com.bytedance.im.core.model.Message, boolean):void");
    }
}
