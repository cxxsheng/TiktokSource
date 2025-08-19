package X;

import com.bytedance.android.livesdkapi.depend.message.wrds.OChannelSwitchRoomMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;

/* renamed from: X.0Zro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917210Zro implements IInterceptor {
    public static final C917210Zro a = new C917210Zro();

    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    public final boolean onMessage(IMessage iMessage) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainMessageInterceptor ");
        sb.append(iMessage);
        C917180Zrl.LIZ(StringBuilderCache.release(sb));
        if (iMessage instanceof OChannelSwitchRoomMessage) {
            return false;
        }
        return true;
    }
}
