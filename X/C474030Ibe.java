package X;

import android.os.Looper;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapp.debug.remote.RemoteDebugNetwork;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ibe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474030Ibe extends RemoteDebugNetwork {
    public final TransmitHandler LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C474030Ibe(BdpAppContext context, Looper looper) {
        super(context, looper);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(looper, "looper");
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "MiniGameRemoteDebugNetwork_<init>_mHandler");
        this.LIZ = transmitHandler;
    }
}
