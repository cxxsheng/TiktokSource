package X;

import X.C355810DqS;
import X.InterfaceC356410DrQ;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355150DpO<STATE extends InterfaceC356410DrQ, PROPS extends C355810DqS> extends AbstractC356710Dru<STATE, PROPS> implements InterfaceC356840Ds7 {
    public Map<String, ? extends Object> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    @Override // X.AbstractC356710Dru
    public final String LJII() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC356840Ds7
    public final String getEventName() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC356710Dru
    public final void LJIIZILJ() {
        Map<String, ? extends Object> map;
        String str;
        Map<String, ? extends Object> map2 = this.LIZIZ;
        if (map2 != null) {
            Object obj = map2.get("fields");
            if (obj instanceof Map) {
                map = (Map) obj;
            } else {
                map = null;
            }
            Object obj2 = map2.get("type");
            if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
                str = "";
            }
            String strLJJIFFI = ((InterfaceC356410DrQ) this.LIZ.LIZ).LJJIFFI();
            if (strLJJIFFI != null) {
                this.LIZ.LIZLLL.LIZJ().LJII(null, strLJJIFFI, str, map, "handleAsyncEvent");
                this.LIZIZ = null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C355150DpO(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZJ = "TradeEventAsyncModule";
        this.LIZLLL = "buynow_trade_event_async";
    }

    @Override // X.InterfaceC356840Ds7
    public void onReceivedEvent(Map<String, ? extends Object> params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("unique_session_id");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (!C02TR.LIZJ(str) && !Intrinsics.areEqual(str, this.LIZ.LIZJ.LIZ.getSessionID())) {
            return;
        }
        this.LIZIZ = params;
    }
}
