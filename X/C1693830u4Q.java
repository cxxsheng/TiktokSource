package X;

import com.bytedance.android.livesdkapi.depend.message.EntertainmentPaidData;
import com.bytedance.android.livesdkapi.depend.message.EntertainmentPaidDataMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0u4Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693830u4Q implements OnMessageListener {
    public static final C1693830u4Q a = new C1693830u4Q();

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Integer numValueOf;
        Integer numValueOf2;
        if (iMessage instanceof EntertainmentPaidDataMessage) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage -> rightType:");
            EntertainmentPaidDataMessage entertainmentPaidDataMessage = (EntertainmentPaidDataMessage) iMessage;
            EntertainmentPaidData entertainmentPaidData = entertainmentPaidDataMessage.entertainmentPaidData;
            Integer numValueOf3 = null;
            if (entertainmentPaidData != null) {
                numValueOf = Integer.valueOf(entertainmentPaidData.rightType);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", businessType:");
            EntertainmentPaidData entertainmentPaidData2 = entertainmentPaidDataMessage.entertainmentPaidData;
            if (entertainmentPaidData2 != null) {
                numValueOf2 = Integer.valueOf(entertainmentPaidData2.businessType);
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            sb.append(", paymentOrderType:");
            EntertainmentPaidData entertainmentPaidData3 = entertainmentPaidDataMessage.entertainmentPaidData;
            if (entertainmentPaidData3 != null) {
                numValueOf3 = Integer.valueOf(entertainmentPaidData3.paymentOrderType);
            }
            sb.append(numValueOf3);
            ALog.i("ServerPaidDataMessageChannel", StringBuilderCache.release(sb));
            List<InterfaceC1694000u4h> list = ServerPaidDataMessageChannel.LIZJ;
            if (!list.isEmpty()) {
                ((InterfaceC1694000u4h) CollectionsKt___CollectionsKt.last((List) list)).LIZ(entertainmentPaidDataMessage);
            }
        }
    }
}
