package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sDv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1622840sDv {
    public final Context LIZ;
    public final MiddlewareRoomContext LIZIZ;
    public final IRoom LIZJ;
    public final DataCenter LIZLLL;

    public abstract AbstractC1622840sDv LIZIZ();

    public final C1606520rnb<C969290bDo> LIZJ() {
        InterfaceC1622450sDI interfaceC1622450sDIUd;
        C1606520rnb<C969290bDo> c1606520rnbLIZJ;
        C1817706xQ c1817706xQ = InterfaceC1622060sCf.LLJIJIL;
        MiddlewareRoomContext middlewareRoomContext = this.LIZIZ;
        DataCenter dataCenter = this.LIZLLL;
        c1817706xQ.getClass();
        InterfaceC1622060sCf interfaceC1622060sCfLIZ = C1817706xQ.LIZ(middlewareRoomContext, dataCenter);
        if (interfaceC1622060sCfLIZ != null && (interfaceC1622450sDIUd = interfaceC1622060sCfLIZ.Ud()) != null && (c1606520rnbLIZJ = interfaceC1622450sDIUd.LIZJ()) != null) {
            return c1606520rnbLIZJ;
        }
        return null;
    }

    public final boolean LIZLLL() {
        Boolean bool;
        DataCenter dataCenter = this.LIZLLL;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final <T extends AbstractC1622840sDv> T LIZ(Function1<? super T, Unit> afterPs) {
        Intrinsics.checkNotNullParameter(afterPs, "afterPs");
        AbstractC1622840sDv abstractC1622840sDvLIZIZ = LIZIZ();
        Intrinsics.checkNotNull(abstractC1622840sDvLIZIZ, "null cannot be cast to non-null type T of com.bytedance.android.livesdk.arch.data.CommonTbDataPsContext.copy");
        afterPs.invoke(abstractC1622840sDvLIZIZ);
        return abstractC1622840sDvLIZIZ;
    }

    public AbstractC1622840sDv(Context context, MiddlewareRoomContext middlewareRoomContext, IRoom iRoom, DataCenter dataCenter) {
        this.LIZ = context;
        this.LIZIZ = middlewareRoomContext;
        this.LIZJ = iRoom;
        this.LIZLLL = dataCenter;
    }
}
