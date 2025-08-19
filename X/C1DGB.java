package X;

import com.bytedance.android.livesdk.interactivity.service.uplink.FrontierTransformConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.data.PayloadItemType;
import com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.1DGB, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DGB implements C1DHX, OnWSPayloadListener {
    public C1DFY a;

    @Override // X.C1DHX
    public final void LIZJ() {
        this.a = null;
    }

    @Override // X.C1DHX
    public final boolean LIZLLL() {
        return true;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener
    public final void onWSConnected() {
        C1DFY c1dfy = this.a;
        if (c1dfy != null) {
            c1dfy.onWSConnected();
        }
    }

    @Override // X.C1DHX
    public final boolean isWSConnected() {
        return MessagePlatform.LIZ().isWSConnected();
    }

    @Override // X.C1DHX
    public final void LJFF(C1DFY c1dfy) {
        this.a = c1dfy;
        MessagePlatform.LIZ().setOnWSPayloadListener(this);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener
    public final void onWSDisconnected(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1DFY c1dfy = this.a;
        if (c1dfy != null) {
            c1dfy.onWSDisconnected("bytelink ws disconnect");
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener
    public final void onWSPayload(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        C1DFY c1dfy = this.a;
        if (c1dfy == null) {
            return;
        }
        try {
            if (Intrinsics.areEqual(payloadItem.getPayloadType(), PayloadItemType.PAYLOAD_TYPE_UPLINK.getType())) {
                C1DGN.LIZ("bytelink ws uplink packet received");
                c1dfy.LJ(payloadItem);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.upl3.UplinkWSDependWithByteLink", "onWSPayload", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C1DHX
    public final void LIZIZ(PayloadItem payloadItem) {
        Object next;
        int iIntValue;
        int defaultValue;
        String str;
        String str2;
        Integer intOrNull;
        List<C1603020rhx> headers = payloadItem.getHeaders();
        Intrinsics.checkNotNullExpressionValue(headers, "getHeaders(...)");
        Iterator<T> it = headers.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1603020rhx) next).LIZ, "im_uplink_service_id")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1603020rhx c1603020rhx = (C1603020rhx) next;
        if (c1603020rhx != null && (str2 = c1603020rhx.LIZIZ) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        ArrayList arrayList = new ArrayList();
        List<C1603020rhx> headers2 = payloadItem.getHeaders();
        if (headers2 != null) {
            for (C1603020rhx c1603020rhx2 : headers2) {
                String str3 = c1603020rhx2.LIZ;
                if (str3 != null && str3.length() != 0 && (str = c1603020rhx2.LIZIZ) != null && str.length() != 0) {
                    arrayList.add(c1603020rhx2);
                }
            }
        }
        FrontierTransformConfig frontierTransformConfig = C1DGD.LIZ;
        Integer num = frontierTransformConfig.getConfigMap().get(Integer.valueOf(iIntValue));
        if (num != null) {
            defaultValue = num.intValue();
        } else {
            defaultValue = frontierTransformConfig.getDefaultValue();
        }
        MessagePlatform.LIZ().sendWSPayload(new PayloadItem(defaultValue, 1, payloadItem.getPayloadType(), payloadItem.getPayloadEncoding(), payloadItem.getPayload(), arrayList, payloadItem.getLogId(), payloadItem.getSeqId()));
    }
}
