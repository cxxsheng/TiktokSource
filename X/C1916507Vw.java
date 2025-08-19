package X;

import com.bytedance.android.live.base.model.message.IPaidLiveDataMessage;
import com.bytedance.android.live.base.model.message.IPaidLiveTypeModifyMessage;
import com.bytedance.android.livesdkapi.depend.message.PaidLiveTypeModifyData;
import com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveTypeModifyMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewPaidLiveWidget;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1916507Vw implements IPaidLiveMessageListener {
    public Room a;
    public final /* synthetic */ LivePreviewPaidLiveWidget b;

    @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener
    public final void onPaidLiveDataMessage(IPaidLiveDataMessage iPaidLiveDataMessage) {
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IPaidLiveMessageListener.DefaultImpls.LIZ(this, iMessage);
    }

    public C1916507Vw(LivePreviewPaidLiveWidget livePreviewPaidLiveWidget) {
        this.b = livePreviewPaidLiveWidget;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener
    public final void onPaidLiveTypeModifyMessage(IPaidLiveTypeModifyMessage iPaidLiveTypeModifyMessage) {
        PaidLiveTypeModifyData paidLiveTypeModifyData;
        Long lValueOf;
        Long lValueOf2;
        Integer numValueOf;
        Map<String, C2556109tE> linkedHashMap;
        PaidLiveData paidLiveData;
        PaidLiveData paidLiveData2;
        Room room;
        PaidLiveData paidLiveData3;
        Map<String, C2556109tE> privilegeInfo;
        WebcastPaidLiveTypeModifyMessage webcastPaidLiveTypeModifyMessage;
        Integer numValueOf2 = null;
        if ((iPaidLiveTypeModifyMessage instanceof WebcastPaidLiveTypeModifyMessage) && (webcastPaidLiveTypeModifyMessage = (WebcastPaidLiveTypeModifyMessage) iPaidLiveTypeModifyMessage) != null) {
            paidLiveTypeModifyData = webcastPaidLiveTypeModifyMessage.paidLiveModifyData;
        } else {
            paidLiveTypeModifyData = null;
        }
        LivePreviewPaidLiveWidget livePreviewPaidLiveWidget = this.b;
        if (paidLiveTypeModifyData != null) {
            lValueOf = Long.valueOf(paidLiveTypeModifyData.a);
        } else {
            lValueOf = null;
        }
        Room room2 = this.a;
        if (room2 != null) {
            lValueOf2 = Long.valueOf(room2.getId());
        } else {
            lValueOf2 = null;
        }
        if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
            return;
        }
        if (paidLiveTypeModifyData != null) {
            numValueOf = Integer.valueOf(paidLiveTypeModifyData.c);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() != 1 && numValueOf.intValue() != 2) {
                if (numValueOf.intValue() == 3 && (room = this.a) != null && (paidLiveData3 = room.paidLiveData) != null && (privilegeInfo = paidLiveData3.getPrivilegeInfo()) != null) {
                    C2556109tE c2556109tE = paidLiveTypeModifyData.b;
                    if (c2556109tE != null) {
                        numValueOf2 = Integer.valueOf(c2556109tE.c);
                    }
                    privilegeInfo.remove(String.valueOf(numValueOf2));
                }
            } else {
                Room room3 = this.a;
                if (room3 == null || (paidLiveData2 = room3.paidLiveData) == null || (linkedHashMap = paidLiveData2.getPrivilegeInfo()) == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                C2556109tE c2556109tE2 = paidLiveTypeModifyData.b;
                if (c2556109tE2 != null) {
                    numValueOf2 = Integer.valueOf(c2556109tE2.c);
                }
                linkedHashMap.put(String.valueOf(numValueOf2), paidLiveTypeModifyData.b);
                Room room4 = this.a;
                if (room4 != null && (paidLiveData = room4.paidLiveData) != null) {
                    paidLiveData.setPrivilegeInfo(linkedHashMap);
                }
            }
        }
        Room room5 = this.a;
        if (room5 != null && room5.isPaidSubscribeRoom()) {
            livePreviewPaidLiveWidget.zi("onPaidLiveTypeModifyMessage");
        }
    }
}
