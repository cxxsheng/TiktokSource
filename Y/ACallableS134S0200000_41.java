package Y;

import X.AbstractC20455714uG;
import X.C1754790vek;
import X.C1860240yOp;
import X.C20444814sV;
import X.C20445114sY;
import X.C20456114uK;
import X.C20456214uL;
import X.C454390Hl4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.tencent.wcdb.base.WCDBException;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;

/* loaded from: classes37.dex */
public class ACallableS134S0200000_41 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS134S0200000_41 aCallableS134S0200000_41) {
        List<C1754790vek> listAl1 = ((AbstractC20455714uG) aCallableS134S0200000_41.l0).al1((List) aCallableS134S0200000_41.l1);
        C1860240yOp.LIZIZ((List) aCallableS134S0200000_41.l1, listAl1);
        return listAl1;
    }

    public static final Object call$2(ACallableS134S0200000_41 aCallableS134S0200000_41) {
        C1754790vek c1754790vekZk1 = ((C20456214uL) aCallableS134S0200000_41.l0).Zk1((Conversation) aCallableS134S0200000_41.l1);
        C1860240yOp.LIZ((Conversation) aCallableS134S0200000_41.l1, c1754790vekZk1);
        return c1754790vekZk1;
    }

    public static final Object call$3(ACallableS134S0200000_41 aCallableS134S0200000_41) {
        C1754790vek c1754790vekZk1 = ((C20456114uK) aCallableS134S0200000_41.l0).Zk1((Conversation) aCallableS134S0200000_41.l1);
        C1860240yOp.LIZ((Conversation) aCallableS134S0200000_41.l1, c1754790vekZk1);
        return c1754790vekZk1;
    }

    public static final Object call$0(ACallableS134S0200000_41 aCallableS134S0200000_41) throws JSONException {
        int i;
        WCDBException.Level level = ((WCDBException) aCallableS134S0200000_41.l0).level;
        if (level == null) {
            i = -1;
        } else {
            i = C20445114sY.LIZ[level.ordinal()];
        }
        if (i != 1 && i != 2) {
            IMModuleTag iMModuleTag = IMModuleTag.WCDB2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WCDB2-contact notice msg=");
            sb.append(((WCDBException) aCallableS134S0200000_41.l0).toStringForLog());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        } else {
            IMModuleTag iMModuleTag2 = IMModuleTag.WCDB2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("WCDB2-contact error Exception=");
            sb2.append(((WCDBException) aCallableS134S0200000_41.l0).toStringForLog());
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            C454390Hl4.LIZ("operation", ProfileManager.VERSION, null, ((WCDBException) aCallableS134S0200000_41.l0).toStringForLog(), ((C20444814sV) aCallableS134S0200000_41.l1).LIZIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS134S0200000_41(Object obj, AbstractC20455714uG abstractC20455714uG, List<Conversation> list) {
        this.$t = list;
        this.l0 = obj;
        this.l1 = abstractC20455714uG;
    }
}
