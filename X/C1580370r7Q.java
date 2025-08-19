package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelInteractivityEmojiChatMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r7Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580370r7Q {
    @JvmStatic
    public static final InterfaceC1579640r6F LIZ(IMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof C1579130r5Q) {
            return new C1581110r8c((C1579130r5Q) message);
        }
        if (message instanceof C1580190r78) {
            return new C1581130r8e((C1580190r78) message);
        }
        if (message instanceof C1579370r5o) {
            return new ViewOnClickListenerC1581590r9O((C1579370r5o) message);
        }
        if (message instanceof C1580160r75) {
            return new C1581120r8d((C1580160r75) message);
        }
        if (message instanceof C1580040r6t) {
            return new ViewOnClickListenerC1581610r9Q((C1580040r6t) message);
        }
        if (message instanceof C1579470r5y) {
            return new ViewOnClickListenerC1581600r9P((C1579470r5y) message);
        }
        if (message instanceof RoomChannelInteractivityEmojiChatMessage) {
            return new C1580350r7O((RoomChannelInteractivityEmojiChatMessage) message);
        }
        return null;
    }
}
