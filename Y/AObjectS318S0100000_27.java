package Y;

import X.C1231970i3U;
import X.C1232540i4P;
import X.C20234413zf;
import android.content.Context;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.network.Network;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.app.DeepLinkImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.application.AwemeApplicationImpl;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.feed.FeedType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.legoImp.task.TTWebViewInitTask;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;
import okhttp3.HttpUrl;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class AObjectS318S0100000_27 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$0(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        return ((DeepLinkImpl) aObjectS318S0100000_27.l0).lambda$getAppIntent$14((CallScope) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            default:
                return null;
        }
    }

    public AObjectS318S0100000_27(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$13(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        ((EventMapBuilder) obj).appendParam(CreativeMonitorExperiment.LJIILJJIL((JSONObject) aObjectS318S0100000_27.l0));
        return null;
    }

    public static final Object invoke$16(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        ThreadUtils.runOnUiThread(new ARunnableS160S0200000_27(aObjectS318S0100000_27, (Boolean) obj, 33));
        return null;
    }

    public static final Object invoke$11(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        Runnable runnable = (Runnable) aObjectS318S0100000_27.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new ARunnableS340S0100000_1(runnable, 3));
        return callScope.onDefault(new ARunnableS363S0100000_27(runnable, 70));
    }

    public static final Object invoke$12(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        ShowVideoMetricsEvent showVideoMetricsEvent = (ShowVideoMetricsEvent) aObjectS318S0100000_27.l0;
        CallScope callScope = (CallScope) obj;
        showVideoMetricsEvent.getClass();
        callScope.on(3, new ARunnableS358S0100000_22(showVideoMetricsEvent, 9));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$14(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS374S0100000_38((FragmentActivity) aObjectS318S0100000_27.l0, 4));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$15(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new ARunnableS363S0100000_27((Interceptor.Chain) aObjectS318S0100000_27.l0, 84));
        Network network = Network.LIZ;
        return callScope.onDefault(new ARunnableS155S0000000_27(71));
    }

    public static final Object invoke$17(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        C1232540i4P c1232540i4P = (C1232540i4P) aObjectS318S0100000_27.l0;
        CallScope callScope = (CallScope) obj;
        c1232540i4P.getClass();
        callScope.on(4, new ARunnableS363S0100000_27(c1232540i4P, 90));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$3(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        Runnable runnable = (Runnable) aObjectS318S0100000_27.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(1, runnable);
        callScope.on(5, runnable);
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$4(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        Aweme aweme = (Aweme) aObjectS318S0100000_27.l0;
        CallScope callScope = (CallScope) obj;
        int i = FeedType.AnonymousClass1.a;
        callScope.on(2, new ARunnableS155S0000000_27(aweme, 14));
        return callScope.onDefault(new ARunnableS155S0000000_27(15));
    }

    public static final Object invoke$5(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS358S0100000_22((BaseListFragmentPanel) aObjectS318S0100000_27.l0, 5));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$6(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS358S0100000_22((FeedItemList) aObjectS318S0100000_27.l0, 6));
        return callScope.onDefault(new ARunnableS155S0000000_27(23));
    }

    public static final Object invoke$7(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        C1231970i3U c1231970i3U = (C1231970i3U) aObjectS318S0100000_27.l0;
        CallScope callScope = (CallScope) obj;
        c1231970i3U.getClass();
        callScope.on(2, new AObjectS506S0100000_27(c1231970i3U, 1));
        return callScope.onDefault(new AObjectS35S0000000_27(11));
    }

    public static final Object invoke$8(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new ARunnableS363S0100000_27((HttpUrl.Builder) aObjectS318S0100000_27.l0, 49));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$1(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        AwemeApplicationImpl awemeApplicationImpl = (AwemeApplicationImpl) aObjectS318S0100000_27.l0;
        CallScope callScope = (CallScope) obj;
        awemeApplicationImpl.getClass();
        callScope.on(4, new ARunnableS363S0100000_27(awemeApplicationImpl, 33));
        callScope.on(6, new ARunnableS363S0100000_27(awemeApplicationImpl, 34));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$10(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        TTWebViewInitTask tTWebViewInitTask = (TTWebViewInitTask) aObjectS318S0100000_27.l0;
        CallScope callScope = (CallScope) obj;
        tTWebViewInitTask.getClass();
        callScope.on(2, new ARunnableS363S0100000_27(tTWebViewInitTask, 57));
        callScope.on(3, new ARunnableS363S0100000_27(tTWebViewInitTask, 59));
        return callScope.onDefault(new ARunnableS363S0100000_27(tTWebViewInitTask, 62));
    }

    public static final Object invoke$2(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        Context context = (Context) aObjectS318S0100000_27.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(4, new ARunnableS382S0100000_46(context, 8));
        callScope.on(5, new ARunnableS363S0100000_27(context, 31));
        callScope.on(6, new ARunnableS363S0100000_27(context, 32));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$9(AObjectS318S0100000_27 aObjectS318S0100000_27, Object obj) {
        C20234413zf c20234413zf = (C20234413zf) aObjectS318S0100000_27.l0;
        CallScope callScope = (CallScope) obj;
        int i = C20234413zf.Z;
        c20234413zf.getClass();
        callScope.on(5, new ARunnableS363S0100000_27(c20234413zf, 47));
        return callScope.onDefault(new ARunnableS155S0000000_27(34));
    }
}
