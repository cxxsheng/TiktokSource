package Y;

import X.AbstractC21124617er;
import X.C171K;
import X.C17MI;
import X.C17NL;
import X.C17NM;
import X.C17NN;
import X.C21092317Ze;
import X.C21223317um;
import android.view.View;
import com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus;
import com.bytedance.android.live.revlink.impl.pk.feedview.FeedPkLynxWidget;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* loaded from: classes39.dex */
public class AObjectS472S0200000_43 implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public AObjectS472S0200000_43(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }

    public static final Object invoke$2(AObjectS472S0200000_43 aObjectS472S0200000_43, Object obj, Object obj2, Object obj3) {
        BehaviorSubject behaviorSubject = (BehaviorSubject) aObjectS472S0200000_43.l0;
        AbstractC21124617er abstractC21124617er = (AbstractC21124617er) aObjectS472S0200000_43.l1;
        UIHandleStatus.HybridStatus.HybridStatusType hybridStatusType = UIHandleStatus.HybridStatus.HybridStatusType.LOAD_FAILED;
        abstractC21124617er.getClass();
        behaviorSubject.onNext(AbstractC21124617er.LIZ(hybridStatusType, (String) obj3));
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS472S0200000_43 aObjectS472S0200000_43, Object obj, Object obj2, Object obj3) {
        C17NM c17nm = (C17NM) aObjectS472S0200000_43.l0;
        C17NL c17nl = (C17NL) aObjectS472S0200000_43.l1;
        String str = (String) obj3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loading fallback failed: url=");
        sb.append(c17nm.LIZ);
        sb.append(", reason=");
        sb.append(str);
        C21223317um.LIZJ(4, "ShareViewCard", StringBuilderCache.release(sb), null);
        if (str == null) {
            str = "unknown error";
        }
        C17NN c17nn = c17nm.LIZJ;
        if (c17nn != null) {
            c17nn.LIZIZ(str);
        }
        c17nl.getClass();
        C17NL.LIZIZ(c17nm, str);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS472S0200000_43 aObjectS472S0200000_43, Object obj, Object obj2, Object obj3) {
        Function0 function0 = (Function0) aObjectS472S0200000_43.l0;
        C21092317Ze c21092317Ze = (C21092317Ze) aObjectS472S0200000_43.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load centerService failed, reason: ");
        sb.append((String) obj3);
        C21223317um.LIZJ(4, "DynamicCenterServiceManager", StringBuilderCache.release(sb), null);
        if (function0 != null) {
            function0.invoke();
        }
        c21092317Ze.LIZLLL();
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS472S0200000_43 aObjectS472S0200000_43, Object obj, Object obj2, Object obj3) {
        FeedPkLynxWidget feedPkLynxWidget = (FeedPkLynxWidget) aObjectS472S0200000_43.l0;
        C171K c171k = (C171K) aObjectS472S0200000_43.l1;
        View view = (View) obj;
        feedPkLynxWidget.n.remove(c171k.LJIILJJIL());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c171k.LJIILJJIL());
        sb.append(" lynx load error errMsg = ");
        sb.append((String) obj3);
        C21223317um.LIZJ(4, "FeedPkLynxWidget", StringBuilderCache.release(sb), null);
        C17MI c17miRemove = feedPkLynxWidget.i.remove(c171k.LJIILJJIL());
        if (c17miRemove != null) {
            c17miRemove.dispose();
        }
        feedPkLynxWidget.j.remove(c171k.LJIILJJIL());
        feedPkLynxWidget.LJJ(c171k, feedPkLynxWidget.a, view);
        return Unit.INSTANCE;
    }
}
