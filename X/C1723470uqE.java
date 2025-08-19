package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.model.JoinFansGroupContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uqE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723470uqE extends ViewModel implements InterfaceC1725570utc {
    public static final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);

    @Override // X.InterfaceC1725570utc
    public final int getPriority() {
        return 5;
    }

    @Override // X.InterfaceC1725570utc
    public final boolean yC(C09DI params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return false;
    }

    @Override // X.InterfaceC1725570utc
    public final void Jx0(C09DI params, C09DG callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JoinFansGroupContent joinFansGroupContent = new JoinFansGroupContent();
        joinFansGroupContent.setType(11000);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(params.LIZ.getConversationId());
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(conversationLJII);
        builderLIZ.msgType(9996);
        builderLIZ.content(GsonUtil.LJIIL(joinFansGroupContent));
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(5);
        C1736770vBg.LIZ(messageBuild, null, null, null);
        String conversationId = params.LIZ.getConversationId();
        SimpleDateFormat simpleDateFormat = a;
        long time = simpleDateFormat.parse(simpleDateFormat.format(new Date(System.currentTimeMillis()))).getTime();
        IMKevaConfig.Companion.getClass();
        Keva uidKeva = C1750190vXK.LIZ().getUidKeva();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("INVITE_FANS_CARD_FOR_GROUP_OWNER_");
        sb.append(conversationId);
        uidKeva.storeLong(StringBuilderCache.release(sb), time);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("recordShowFreq：INVITE_FANS_CARD_FOR_GROUP_OWNER_");
        sb2.append(conversationId);
        sb2.append("， ");
        sb2.append(time);
        IMLog.i(StringBuilderCache.release(sb2));
        String conversationId2 = params.LIZ.getConversationId();
        Keva uidKeva2 = C1750190vXK.LIZ().getUidKeva();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("INVITE_FANS_CARD_FOR_GROUP_OWNER_UNCLICK_COUNT_");
        sb3.append(conversationId2);
        int i = uidKeva2.getInt(StringBuilderCache.release(sb3), 0);
        Keva uidKeva3 = C1750190vXK.LIZ().getUidKeva();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("INVITE_FANS_CARD_FOR_GROUP_OWNER_UNCLICK_COUNT_");
        sb4.append(conversationId2);
        uidKeva3.storeInt(StringBuilderCache.release(sb4), i + 1);
    }
}
