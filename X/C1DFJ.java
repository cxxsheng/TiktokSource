package X;

import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DFJ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DFJ {
    @JvmStatic
    public static final PayloadItem LIZIZ(LiveWsMessage liveWsMessage) {
        ArrayList arrayList = new ArrayList();
        List<LiveWsMessage.MsgHeader> list = liveWsMessage.e;
        if (list != null) {
            for (LiveWsMessage.MsgHeader msgHeader : list) {
                arrayList.add(new C1603020rhx(msgHeader.a, msgHeader.b));
            }
        }
        return new PayloadItem(liveWsMessage.c, liveWsMessage.d, liveWsMessage.g, liveWsMessage.f, liveWsMessage.LIZ(), arrayList, liveWsMessage.b, liveWsMessage.a);
    }

    public static IMessage LIZ(IMessageManager iMessageManager, String messageMethod) {
        IMessage newestWRDSMessage;
        IWRDSMessageManager iWRDSMessageManager;
        Intrinsics.checkNotNullParameter(iMessageManager, "<this>");
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        if ((iMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager) != null) {
            newestWRDSMessage = iWRDSMessageManager.getNewestWRDSMessage(messageMethod, (String) null);
        } else {
            newestWRDSMessage = null;
        }
        if (!(newestWRDSMessage instanceof IMessage)) {
            return null;
        }
        return newestWRDSMessage;
    }
}
