package X;

import com.ss.android.ugc.aweme.im.compatible.ChatRoomKevaConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20548215Lx {
    @JvmStatic
    public static ChatRoomKevaConfig LIZ() {
        long jLIZLLL = C568800MCl.LIZLLL();
        if (ChatRoomKevaConfig.sInstance == null || jLIZLLL != ChatRoomKevaConfig.uid) {
            synchronized (ChatRoomKevaConfig.class) {
                if (ChatRoomKevaConfig.sInstance == null || jLIZLLL != ChatRoomKevaConfig.uid) {
                    ChatRoomKevaConfig.sInstance = new ChatRoomKevaConfig();
                }
            }
        }
        ChatRoomKevaConfig chatRoomKevaConfig = ChatRoomKevaConfig.sInstance;
        Intrinsics.checkNotNull(chatRoomKevaConfig);
        return chatRoomKevaConfig;
    }
}
