package Y;

import X.AbstractC20793016Ib;
import X.C20234613zh;
import X.C21629719e8;
import android.os.Handler;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes21.dex */
public class AObjectS177S0300000_27 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS177S0300000_27 aObjectS177S0300000_27, Object obj) {
        C20234613zh c20234613zh = (C20234613zh) aObjectS177S0300000_27.l0;
        Handler handler = (Handler) aObjectS177S0300000_27.l1;
        AbstractFeedAdapter abstractFeedAdapter = (AbstractFeedAdapter) aObjectS177S0300000_27.l2;
        CallScope callScope = (CallScope) obj;
        c20234613zh.getClass();
        callScope.on(4, new ARunnableS160S0200000_27(handler, abstractFeedAdapter, 10));
        return callScope.onDefault(new ARunnableS83S0300000_27(c20234613zh, abstractFeedAdapter, handler, 2));
    }

    public static final Object invoke$1(AObjectS177S0300000_27 aObjectS177S0300000_27, Object obj) {
        final C21629719e8 c21629719e8 = (C21629719e8) aObjectS177S0300000_27.l0;
        final Aweme aweme = (Aweme) aObjectS177S0300000_27.l1;
        final AbstractC20793016Ib abstractC20793016Ib = (AbstractC20793016Ib) aObjectS177S0300000_27.l2;
        CallScope callScope = (CallScope) obj;
        c21629719e8.getClass();
        callScope.on(3, new Runnable() { // from class: X.0LPH
            @Override // java.lang.Runnable
            public final void run() {
                C21629719e8 c21629719e82 = c21629719e8;
                Aweme aweme2 = aweme;
                AbstractC20793016Ib abstractC20793016Ib2 = abstractC20793016Ib;
                c21629719e82.getClass();
                if ("other".equals(aweme2.getSlideMethod())) {
                    if ("others_homepage".equals(c21629719e82.a.param.getEventType()) || "personal_homepage".equals(c21629719e82.a.param.getEventType())) {
                        abstractC20793016Ib2.LIZLLL("enter_method", "click");
                    }
                }
            }
        });
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public AObjectS177S0300000_27(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj3;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
