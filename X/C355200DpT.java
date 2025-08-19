package X;

import X.C355810DqS;
import X.InterfaceC354840Dot;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355200DpT<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> extends AbstractC356710Dru<STATE, PROPS> implements InterfaceC356840Ds7 {
    public final String LIZIZ;
    public final String LIZJ;

    @Override // X.AbstractC356710Dru
    public final String LJII() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC356840Ds7
    public final String getEventName() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C355200DpT(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZIZ = "TradeTrackProxyModule";
        this.LIZJ = "buynow_trade_track_proxy";
    }

    @Override // X.InterfaceC356840Ds7
    public void onReceivedEvent(Map<String, ? extends Object> params) {
        String str;
        Map<String, ? extends Object> mapEmptyMap;
        String str2;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("unique_session_id");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        Object obj2 = params.get("eventName");
        if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
            str3 = str2;
        }
        if (!C02TR.LIZJ(str) && !Intrinsics.areEqual(str, this.LIZ.LIZJ.LIZ.getSessionID())) {
            return;
        }
        Object obj3 = params.get("params");
        if (!(obj3 instanceof Map) || (mapEmptyMap = (Map) obj3) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        this.LIZ.LIZLLL.LIZ().LIZ(str3, mapEmptyMap);
    }
}
