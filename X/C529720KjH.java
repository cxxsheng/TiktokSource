package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.ChatAIPetMemorySyncMessage;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529720KjH {
    public final ChatAIPetMemorySyncMessage LIZ;
    public final C02QB LIZIZ;
    public final Conversation LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final long LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;

    public C529720KjH(ChatAIPetMemorySyncMessage originMsg, SyncCMD cmd, C02QB cmdData, Conversation conversation, String groupId, long j, String str, String encryptKey, String selfUserId) {
        Intrinsics.checkNotNullParameter(originMsg, "originMsg");
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        Intrinsics.checkNotNullParameter(cmdData, "cmdData");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(encryptKey, "encryptKey");
        Intrinsics.checkNotNullParameter(selfUserId, "selfUserId");
        this.LIZ = originMsg;
        this.LIZIZ = cmdData;
        this.LIZJ = conversation;
        this.LIZLLL = groupId;
        this.LJ = j;
        this.LJFF = str;
        this.LJI = encryptKey;
        this.LJII = selfUserId;
        this.LJIIIIZZ = conversation.getConversationShortId();
        this.LJIIIZ = String.valueOf(conversation.getConversationShortId());
        this.LJIIJ = conversation.getConversationId();
        this.LJIIJJI = ConversationExtKt.LJIL(conversation);
        String UserID = originMsg.SourceDevice.UserID;
        Intrinsics.checkNotNullExpressionValue(UserID, "UserID");
        this.LJIIL = UserID;
        this.LJIILIIL = originMsg.SourceDevice.DeviceID;
        this.LJIILJJIL = TeaAgent.getServerDeviceId();
    }
}
