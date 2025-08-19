package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0uOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1706420uOj extends AbstractC1706290uOW implements Observer<ChatRoomState> {
    public static final C1709650uTw q;
    public static final /* synthetic */ KProperty<Object>[] r;
    public final ReadOnlyProperty i;
    public final ReadOnlyProperty j;
    public final Lazy k;
    public DuxImageView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxImageView f3693m;
    public DuxTextView n;
    public View o;
    public String p;

    public final ListLogicApi LJII() {
        return (ListLogicApi) this.i.getValue(this, r[0]);
    }

    public final SessionInfo LJIIIIZZ() {
        return (SessionInfo) this.k.getValue();
    }

    @Override // X.AbstractC1706290uOW
    public final void LJ() {
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) this.j.getValue(this, r[1]);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(this);
        }
        View view = this.e;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1706420uOj.class, "listLogic", "getListLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1706420uOj.class, "chatRoomStateService", "getChatRoomStateService()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        q = new C1709650uTw();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        View view;
        if (obj != ChatRoomState.MULTI_CHOOSE && obj != ChatRoomState.REPORT) {
            if (this.f != null && (view = this.e) != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.e;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    @Override // X.AbstractC1706290uOW
    public void LIZLLL(View componentRoot) {
        Intrinsics.checkNotNullParameter(componentRoot, "componentRoot");
        this.l = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(componentRoot, R.id.k4d);
        this.f3693m = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(componentRoot, R.id.k3__res_0x7f0a4b2c);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(componentRoot, R.id.k3__res_0x7f0a4b2d);
        this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(componentRoot, R.id.k4a);
        DuxImageView duxImageView = this.l;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, this, 636));
        }
        View view = this.o;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 637));
        }
    }

    @Override // X.AbstractC1706290uOW
    public boolean LJFF(Message msg) {
        String uuid;
        int iIntValue;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) LJII().getMessageList());
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(uuid, msg.getUuid());
        Integer numLJII = C1708980uSr.LJII(msg);
        if (numLJII != null) {
            iIntValue = numLJII.intValue();
        } else {
            iIntValue = 2;
        }
        if (IMAbAIChatFoundationSetting.LIZJ().LJIIL() != 1 || !C1708980uSr.LJIIIZ(msg) || !zAreEqual || iIntValue != 2) {
            return false;
        }
        return true;
    }

    public void LJI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Message message = this.f;
        if (message == null) {
            return;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DuxToast.showText(view.getContext(), R.string.__res_0x7f11b489);
            return;
        }
        if (Intrinsics.areEqual(this.p, "3")) {
            C1709650uTw c1709650uTw = q;
            Context context = this.b.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Message message2 = this.f;
            c1709650uTw.getClass();
            C1709650uTw.LIZ(message2, context);
            return;
        }
        if (Intrinsics.areEqual(this.p, "2")) {
            return;
        }
        C1708980uSr.LJIJ(message, "3");
        LJIIJ("dislike");
        C1709650uTw c1709650uTw2 = q;
        String conversationId = LJIIIIZZ().getConversationId();
        Message message3 = this.f;
        c1709650uTw2.getClass();
        C1709650uTw.LIZIZ(message3, conversationId, true);
    }

    public void LJIIIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Message message = this.f;
        if (message == null) {
            return;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DuxToast.showText(view.getContext(), R.string.__res_0x7f11b489);
            return;
        }
        if (!Intrinsics.areEqual(this.p, ProfileManager.VERSION)) {
            C1708980uSr.LJIJ(message, ProfileManager.VERSION);
            C1709650uTw c1709650uTw = q;
            String conversationId = LJIIIIZZ().getConversationId();
            Message message2 = this.f;
            c1709650uTw.getClass();
            C1709650uTw.LIZIZ(message2, conversationId, false);
            LJIIJ("like");
        }
    }

    public final void LJIIJ(String str) {
        String string;
        String secSender;
        String conversationId;
        String conversationId2;
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        c0ff8.LIZ.LJ = "AILikeComponent-mobClick";
        Message message = this.f;
        Long lValueOf = null;
        if (message != null) {
            string = Long.valueOf(message.getSender()).toString();
        } else {
            string = null;
        }
        c0ff8.LIZ.LIZ = string;
        Message message2 = this.f;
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
        Message message3 = this.f;
        if (message3 != null) {
            conversationId = message3.getConversationId();
        } else {
            conversationId = null;
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        Message message4 = this.f;
        if (message4 != null) {
            conversationId2 = message4.getConversationId();
        } else {
            conversationId2 = null;
        }
        c1849320y7D.LJJIFFI("ai_name", C1729700v0H.LJIIJ(this.f, iMUserLJJ, conversationId2));
        Message message5 = this.f;
        if (message5 != null) {
            lValueOf = Long.valueOf(message5.getSender());
        }
        c1849320y7D.LJI(lValueOf, "ai_user_id");
        c1849320y7D.LJJIFFI("chat_type", "ai_role");
        c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, "reply");
        c1849320y7D.LJJIFFI("action_type", str);
        C1866710yZG.LJFF("ai_send_message_judge", c1849320y7D.builder());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001d  */
    @Override // X.AbstractC1706290uOW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZJ(com.bytedance.im.core.model.Message r7) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1706420uOj.LIZJ(com.bytedance.im.core.model.Message):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1706420uOj(View itemView, InjectionAware injectionAware) {
        super(R.id._4q8_res_0x7f0ac75c, itemView, injectionAware);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.i = this.c.LJIIIZ(this, ListLogicApi.class, null);
        this.j = this.c.LJI(this, ChatRoomStateServiceLogic.class, null);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 521));
        this.p = "0";
    }
}
