package Y;

import X.C2340031Gc2;
import X.C2342951Ggk;
import com.bytedance.locallife.live.goodsshelves.bean.DrawTicketParamsInfo;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes48.dex */
public class AConsumerS29S1300000_51 implements Consumer {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS29S1300000_51 aConsumerS29S1300000_51, Object obj) {
        List<Map<String, String>> trackParamsList;
        ((C2342951Ggk) aConsumerS29S1300000_51.l1).LIZLLL(aConsumerS29S1300000_51.s0, (Map) aConsumerS29S1300000_51.l2);
        DrawTicketParamsInfo drawTicketParamsInfo = (DrawTicketParamsInfo) aConsumerS29S1300000_51.l3;
        if (drawTicketParamsInfo != null && (trackParamsList = drawTicketParamsInfo.getTrackParamsList()) != null) {
            C2342951Ggk c2342951Ggk = (C2342951Ggk) aConsumerS29S1300000_51.l1;
            Iterator<T> it = trackParamsList.iterator();
            while (it.hasNext()) {
                C2340031Gc2.LIZIZ(c2342951Ggk.a, "card", "card", "3004", "fail", "error", (Map) it.next());
            }
        }
    }

    public static final void accept$1(AConsumerS29S1300000_51 aConsumerS29S1300000_51, Object obj) {
        List<Map<String, String>> trackParamsList;
        ((C2342951Ggk) aConsumerS29S1300000_51.l1).LIZJ(aConsumerS29S1300000_51.s0, (Map) aConsumerS29S1300000_51.l2);
        DrawTicketParamsInfo drawTicketParamsInfo = (DrawTicketParamsInfo) aConsumerS29S1300000_51.l3;
        if (drawTicketParamsInfo != null && (trackParamsList = drawTicketParamsInfo.getTrackParamsList()) != null) {
            C2342951Ggk c2342951Ggk = (C2342951Ggk) aConsumerS29S1300000_51.l1;
            Iterator<T> it = trackParamsList.iterator();
            while (it.hasNext()) {
                C2340031Gc2.LIZIZ(c2342951Ggk.a, "card", "button", "3004", "fail", "error", (Map) it.next());
            }
        }
    }

    public AConsumerS29S1300000_51(C2342951Ggk c2342951Ggk, DrawTicketParamsInfo drawTicketParamsInfo, String str, Map map, int i) {
        this.$t = i;
        this.l1 = c2342951Ggk;
        this.s0 = str;
        this.l2 = map;
        this.l3 = drawTicketParamsInfo;
    }
}
