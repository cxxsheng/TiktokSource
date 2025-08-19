package Y;

import X.AbstractC20793016Ib;
import android.net.Uri;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.legoImp.task.LogLaunchModeTask;
import com.ss.android.ugc.legou.shopping.api.IMallLaunchInfoService;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes21.dex */
public class AObjectS65S1200000_27 implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static final Object invoke$0(AObjectS65S1200000_27 aObjectS65S1200000_27, Object obj) {
        final LogLaunchModeTask logLaunchModeTask = (LogLaunchModeTask) aObjectS65S1200000_27.l1;
        final Uri uri = (Uri) aObjectS65S1200000_27.l2;
        final String str = aObjectS65S1200000_27.s0;
        CallScope callScope = (CallScope) obj;
        logLaunchModeTask.getClass();
        callScope.on(5, new Runnable() { // from class: X.0j4H
            @Override // java.lang.Runnable
            public final void run() {
                LogLaunchModeTask logLaunchModeTask2 = logLaunchModeTask;
                Uri uri2 = uri;
                String str2 = str;
                logLaunchModeTask2.getClass();
                IMallLaunchInfoService iMallLaunchInfoService = (IMallLaunchInfoService) ServiceManager.get().getService(IMallLaunchInfoService.class);
                if (iMallLaunchInfoService != null) {
                    iMallLaunchInfoService.initLaunchInfo(uri2, str2, logLaunchModeTask2.c);
                }
            }
        });
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$1(AObjectS65S1200000_27 aObjectS65S1200000_27, Object obj) {
        final Aweme aweme = (Aweme) aObjectS65S1200000_27.l1;
        final String str = aObjectS65S1200000_27.s0;
        final AbstractC20793016Ib abstractC20793016Ib = (AbstractC20793016Ib) aObjectS65S1200000_27.l2;
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new Runnable() { // from class: X.0LPI
            @Override // java.lang.Runnable
            public final void run() {
                Aweme aweme2 = aweme;
                String str2 = str;
                AbstractC20793016Ib abstractC20793016Ib2 = abstractC20793016Ib;
                if ("other".equals(aweme2.getSlideMethod())) {
                    if ("others_homepage".equals(str2) || "personal_homepage".equals(str2)) {
                        abstractC20793016Ib2.LIZLLL("enter_method", "click");
                    }
                }
            }
        });
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public AObjectS65S1200000_27(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
