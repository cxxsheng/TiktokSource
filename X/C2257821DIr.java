package X;

import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData;
import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWDownlinkPacket;
import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWEventData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1DIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257821DIr {
    public PayloadItem LIZ;
    public final Object LIZIZ;
    public final UMGWDownlinkPacket LIZJ;

    public final String LIZ() {
        UMGWEventData uMGWEventData;
        List<UMGWCustomData> list;
        Object next;
        UMGWDownlinkPacket uMGWDownlinkPacket = this.LIZJ;
        if (uMGWDownlinkPacket == null || (uMGWEventData = uMGWDownlinkPacket.event_data) == null || (list = uMGWEventData.params) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals("biz_log_id", ((UMGWCustomData) next).key, true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        UMGWCustomData uMGWCustomData = (UMGWCustomData) next;
        if (uMGWCustomData == null) {
            return null;
        }
        return uMGWCustomData.value;
    }

    public C2257821DIr(Object obj, UMGWDownlinkPacket downlinkPacket) {
        Intrinsics.checkNotNullParameter(downlinkPacket, "downlinkPacket");
        this.LIZIZ = obj;
        this.LIZJ = downlinkPacket;
    }
}
