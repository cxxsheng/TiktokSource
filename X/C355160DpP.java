package X;

import X.C355810DqS;
import X.InterfaceC356410DrQ;
import X.InterfaceC356520Drb;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DpP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355160DpP<STATE extends InterfaceC356410DrQ, PROPS extends C355810DqS & InterfaceC356520Drb> extends AbstractC356710Dru<STATE, PROPS> implements InterfaceC356840Ds7 {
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
    public C355160DpP(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZIZ = "NextPageEventModule";
        this.LIZJ = "next_page_event";
    }

    @Override // X.InterfaceC356840Ds7
    public void onReceivedEvent(Map<String, ? extends Object> params) {
        String str;
        Object obj;
        Object obj2;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj3 = params.get("session_params");
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        String str5 = "";
        if (str == null) {
            str = "";
        }
        Map<String, Object> mapLIZLLL = C02TR.LIZLLL(str);
        if (mapLIZLLL != null) {
            obj = mapLIZLLL.get("session_id");
        } else {
            obj = null;
        }
        if ((obj instanceof String) && obj != null && !Intrinsics.areEqual(obj, this.LIZ.LIZJ.LIZ.getSessionID())) {
            return;
        }
        if (mapLIZLLL != null) {
            obj2 = mapLIZLLL.get("node_id");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
            Object obj4 = params.get("type");
            if (obj4 instanceof String) {
                str3 = (String) obj4;
            } else {
                str3 = null;
            }
            Object obj5 = params.get("fields");
            if (!(obj5 instanceof String) || (str4 = (String) obj5) == null) {
                str4 = "";
            }
            InterfaceC355370Dpk interfaceC355370DpkLIZJ = this.LIZ.LIZLLL.LIZJ();
            if (str3 != null) {
                str5 = str3;
            }
            interfaceC355370DpkLIZJ.LJII(null, str2, str5, C02TR.LIZLLL(str4), "handleSkuPayForFixEvent");
        }
    }
}
