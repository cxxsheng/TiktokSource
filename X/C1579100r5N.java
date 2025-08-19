package X;

import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.ss.ugc.live.sdk.message.data.IMessage;

/* renamed from: X.0r5N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579100r5N {
    public static final long LIZ(AbstractC1602990rhu abstractC1602990rhu) {
        CommonMessageData commonMessageData;
        if (abstractC1602990rhu != null && (commonMessageData = abstractC1602990rhu.baseMessage) != null) {
            return commonMessageData.channelId;
        }
        return 0L;
    }

    public static final long LIZIZ(IMessage iMessage) {
        AbstractC1602990rhu abstractC1602990rhu;
        CommonMessageData commonMessageData;
        if ((iMessage instanceof AbstractC1602990rhu) && (abstractC1602990rhu = (AbstractC1602990rhu) iMessage) != null && (commonMessageData = abstractC1602990rhu.baseMessage) != null) {
            return commonMessageData.channelId;
        }
        return 0L;
    }
}
