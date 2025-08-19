package X;

import android.content.Context;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.sync.v4.protocal.BsyncProtocol;
import com.ss.android.ug.bus.IUgBusService;

/* renamed from: X.14ZB, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14ZB extends IUgBusService {
    WsChannelMsg LJIIJ(Context context, BsyncProtocol bsyncProtocol);

    BsyncProtocol LJJ(byte[] bArr);

    byte[] LJJIJL(BsyncProtocol bsyncProtocol);
}
