package X;

import android.text.SpannableString;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.ChatMessage;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATA, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATA {
    public static final /* synthetic */ int LIZ = 0;

    public static CharSequence LIZ(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        SpannableString spannableString = new SpannableString(str);
        C1585130rF6.LJFF(spannableString, (int) (C1621630sBy.LJJIIZ() * i));
        return spannableString;
    }

    public static void LIZIZ(ChatMessage chatMessage, DataCenter dataCenter) {
        IMessageManager value;
        C267290ASu.LIZ("insert real time message manager");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (value = roomContextLIZLLL.LJIIL().getValue()) != null) {
            value.insertMessage(chatMessage, true);
        }
    }
}
