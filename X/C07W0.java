package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.android.live.base.model.message.IPaidLiveDataMessage;
import com.bytedance.android.live.base.model.message.IPaidLiveTypeModifyMessage;
import com.bytedance.android.livesdkapi.depend.message.PaidLiveTypeModifyData;
import com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveTypeModifyMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.hunter.component.live.HunterLiveContainer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07W0, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07W0 implements IPaidLiveMessageListener {
    public Room a;
    public final /* synthetic */ HunterLiveContainer b;
    public final /* synthetic */ Context c;

    @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener
    public final void onPaidLiveDataMessage(IPaidLiveDataMessage iPaidLiveDataMessage) {
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IPaidLiveMessageListener.DefaultImpls.LIZ(this, iMessage);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener
    public final void onPaidLiveTypeModifyMessage(IPaidLiveTypeModifyMessage iPaidLiveTypeModifyMessage) {
        PaidLiveTypeModifyData paidLiveTypeModifyData;
        Long lValueOf;
        Long lValueOf2;
        Integer numValueOf;
        Map<String, C2556109tE> linkedHashMap;
        Integer numValueOf2;
        PaidLiveData paidLiveData;
        PaidLiveData paidLiveData2;
        Room room;
        PaidLiveData paidLiveData3;
        Map<String, C2556109tE> privilegeInfo;
        Integer numValueOf3;
        WebcastPaidLiveTypeModifyMessage webcastPaidLiveTypeModifyMessage;
        if ((iPaidLiveTypeModifyMessage instanceof WebcastPaidLiveTypeModifyMessage) && (webcastPaidLiveTypeModifyMessage = (WebcastPaidLiveTypeModifyMessage) iPaidLiveTypeModifyMessage) != null) {
            paidLiveTypeModifyData = webcastPaidLiveTypeModifyMessage.paidLiveModifyData;
        } else {
            paidLiveTypeModifyData = null;
        }
        HunterLiveContainer hunterLiveContainer = this.b;
        Context context = this.c;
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
                        numValueOf3 = Integer.valueOf(c2556109tE.c);
                    } else {
                        numValueOf3 = null;
                    }
                    privilegeInfo.remove(String.valueOf(numValueOf3));
                }
            } else {
                Room room3 = this.a;
                if (room3 == null || (paidLiveData2 = room3.paidLiveData) == null || (linkedHashMap = paidLiveData2.getPrivilegeInfo()) == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                C2556109tE c2556109tE2 = paidLiveTypeModifyData.b;
                if (c2556109tE2 != null) {
                    numValueOf2 = Integer.valueOf(c2556109tE2.c);
                } else {
                    numValueOf2 = null;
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
            hunterLiveContainer.LJIIL(null);
            DuxToast.showToast(context, "主播已切换为会员直播，请进入直播间观看", (Drawable) null);
        }
    }

    public C07W0(Context context, HunterLiveContainer hunterLiveContainer) {
        this.b = hunterLiveContainer;
        this.c = context;
    }
}
