package X;

import android.view.View;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.reply.manager.PictureSwitchManager;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uxs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728210uxs implements IRequestListener<Message> {
    public final /* synthetic */ PictureSwitchManager a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Message c;
    public final /* synthetic */ Message d;

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError iMError) {
        PictureSwitchManager.Companion.LIZ();
        this.a.LJ("goToDetailStep2 query quoteMsg onFailure", false);
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(Message message) {
        Message message2 = message;
        PictureSwitchManager.Companion.LIZ();
        PictureSwitchManager pictureSwitchManager = this.a;
        View view = this.b;
        Message message3 = this.c;
        if (message2 == null) {
            message2 = this.d;
        }
        pictureSwitchManager.getClass();
        Message messageM589clone = message3.m589clone();
        Intrinsics.checkNotNullExpressionValue(messageM589clone, "clone(...)");
        messageM589clone.setMsgId(message2.getMsgId());
        messageM589clone.setCreatedAt(message3.getCreatedAt() + 10);
        messageM589clone.setUuid(UUID.randomUUID().toString());
        messageM589clone.setMsgType(message2.getMsgType());
        messageM589clone.setMsgStatus(message2.getMsgStatus());
        messageM589clone.setSender(message2.getSender());
        messageM589clone.setSecSender(message2.getSecSender());
        messageM589clone.setContent(message2.getContent());
        messageM589clone.setConversationId(message3.getConversationId());
        messageM589clone.setConversationShortId(message3.getConversationShortId());
        Map<String, String> ext = messageM589clone.getExt();
        Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
        ext.put("s:pic_for_pic_acked", "true");
        HashMap map = new HashMap();
        map.putAll(message3.getLocalExt());
        map.put("a:pic_for_pic", ProfileManager.VERSION);
        map.put("check_quote_pfp_message", ProfileManager.VERSION);
        messageM589clone.setLocalExt(map);
        messageM589clone.putLocalCache(10001, pictureSwitchManager.e);
        messageM589clone.putLocalCache(10006, pictureSwitchManager.f);
        messageM589clone.putLocalCache(BuildConfig.VERSION_CODE, pictureSwitchManager.g);
        messageM589clone.putLocalCache(10003, message2.getContent());
        messageM589clone.putLocalCache(10004, message2);
        messageM589clone.putLocalCache(10005, message3);
        if (pictureSwitchManager.i) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            String strValueOf = String.valueOf(messageM589clone.getMsgId());
            GroupSessionInfo groupSessionInfo = new GroupSessionInfo();
            String conversationId = message3.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            groupSessionInfo.setConversationId(conversationId);
            groupSessionInfo.setChatType(3);
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            C1732450v4i c1732450v4i = new C1732450v4i();
            c1732450v4i.LIZIZ = true;
            iChatRoomServiceLIZIZ.LJJJJJL(view, messageM589clone, strValueOf, false, null, groupSessionInfo, listEmptyList, null, false, c1732450v4i);
        } else {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = message2.getSecSender();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "switchpic-queryIMUser";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS257S0300000_34(view, messageM589clone, message3, 27));
        }
        this.a.LJ("goToDetailStep2 query quoteMsg onSuccess", false);
    }

    public C1728210uxs(PictureSwitchManager pictureSwitchManager, View view, Message message, Message message2) {
        this.a = pictureSwitchManager;
        this.b = view;
        this.c = message;
        this.d = message2;
    }
}
