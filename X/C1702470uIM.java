package X;

import Y.ACListenerS46S0200000_34;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMessageReplyServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uIM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1702470uIM extends ExViewStub {
    public View a;
    public Message b;
    public final GroupMessageReplyServiceLogic c;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1ba2;
    }

    public C1702470uIM(ViewStub viewStub) {
        GroupMessageReplyServiceLogic groupMessageReplyServiceLogic;
        Context context;
        Context context2;
        super(viewStub);
        if (viewStub != null && (context2 = viewStub.getContext()) != null) {
            groupMessageReplyServiceLogic = (GroupMessageReplyServiceLogic) RipsDslKt.getRipsService(context2, GroupMessageReplyServiceLogic.class, RipsScene.ChatRoom);
        } else {
            groupMessageReplyServiceLogic = null;
        }
        this.c = groupMessageReplyServiceLogic;
        if (viewStub != null && (context = viewStub.getContext()) != null) {
            RipsDslKt.getRipsService(context, GroupSilentServiceLogic.class, RipsScene.ChatRoom);
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.lay);
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1720800ulv.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.v2m);
        View view = this.a;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS46S0200000_34(this, parentView, 8));
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        Message message = this.b;
        if (message != null) {
            String conversationId = message.getConversationId();
            Map<String, Set<Long>> map = C320220Ca9.LIZIZ;
            Set<Long> linkedHashSet = (Set) ((LinkedHashMap) map).get(conversationId);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
                map.put(conversationId, linkedHashSet);
            }
            if (!linkedHashSet.contains(Long.valueOf(message.getMsgId()))) {
                linkedHashSet.add(Long.valueOf(message.getMsgId()));
                String str = C1848800y6N.LIZ;
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", "chat");
                C1866710yZG.LJFF("show_group_ai_reply_button", c1849320y7D.builder());
            }
        }
    }
}
