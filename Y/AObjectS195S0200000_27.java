package Y;

import X.C1231970i3U;
import android.content.Context;
import android.net.Uri;
import com.bytedance.ug.sdk.luckydog.api.model.DeepLinkType;
import com.ss.android.ugc.aweme.app.DeepLinkImpl;
import com.ss.android.ugc.aweme.application.AwemeApplicationImpl;
import com.ss.android.ugc.aweme.legoImp.task.PreloadInstanceTask;
import com.ss.android.ugc.aweme.legoImp.task.SharePreferencePreloadTask;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes21.dex */
public class AObjectS195S0200000_27 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$0(AObjectS195S0200000_27 aObjectS195S0200000_27, Object obj) {
        return DeepLinkImpl.lambda$handleLuckyDeepLink$9((Uri) aObjectS195S0200000_27.l0, (DeepLinkType) aObjectS195S0200000_27.l1, (CallScope) obj);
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
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS195S0200000_27 aObjectS195S0200000_27, Object obj) {
        AwemeApplicationImpl awemeApplicationImpl = (AwemeApplicationImpl) aObjectS195S0200000_27.l0;
        Context context = (Context) aObjectS195S0200000_27.l1;
        CallScope callScope = (CallScope) obj;
        awemeApplicationImpl.getClass();
        callScope.on(5, new ARunnableS160S0200000_27(awemeApplicationImpl, context, 6));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$2(AObjectS195S0200000_27 aObjectS195S0200000_27, Object obj) {
        C1231970i3U c1231970i3U = (C1231970i3U) aObjectS195S0200000_27.l0;
        List list = (List) aObjectS195S0200000_27.l1;
        CallScope callScope = (CallScope) obj;
        c1231970i3U.getClass();
        callScope.on(2, new ARunnableS160S0200000_27(c1231970i3U, list, 11));
        return callScope.onDefault(new ARunnableS155S0000000_27(31));
    }

    public static final Object invoke$3(AObjectS195S0200000_27 aObjectS195S0200000_27, Object obj) {
        C1231970i3U c1231970i3U = (C1231970i3U) aObjectS195S0200000_27.l0;
        List list = (List) aObjectS195S0200000_27.l1;
        CallScope callScope = (CallScope) obj;
        c1231970i3U.getClass();
        callScope.on(2, new ARunnableS160S0200000_27(c1231970i3U, list, 13));
        return callScope.onDefault(new ARunnableS155S0000000_27(31));
    }

    public static final Object invoke$4(AObjectS195S0200000_27 aObjectS195S0200000_27, Object obj) {
        SharePreferencePreloadTask sharePreferencePreloadTask = (SharePreferencePreloadTask) aObjectS195S0200000_27.l0;
        Context context = (Context) aObjectS195S0200000_27.l1;
        CallScope callScope = (CallScope) obj;
        sharePreferencePreloadTask.getClass();
        callScope.on(4, new ARunnableS160S0200000_27(sharePreferencePreloadTask, context, 16));
        callScope.on(6, new ARunnableS363S0100000_27(sharePreferencePreloadTask, context, 58));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$5(AObjectS195S0200000_27 aObjectS195S0200000_27, Object obj) {
        PreloadInstanceTask preloadInstanceTask = (PreloadInstanceTask) aObjectS195S0200000_27.l0;
        Context context = (Context) aObjectS195S0200000_27.l1;
        CallScope callScope = (CallScope) obj;
        preloadInstanceTask.getClass();
        callScope.on(4, new ARunnableS147S0000000_10(11));
        callScope.on(6, new ARunnableS147S0000000_10(11));
        return callScope.onDefault(new ARunnableS160S0200000_27(preloadInstanceTask, context, 17));
    }

    public static final Object invoke$6(AObjectS195S0200000_27 aObjectS195S0200000_27, Object obj) {
        PreloadInstanceTask.FeedFamiliarFragmentPreload feedFamiliarFragmentPreload = (PreloadInstanceTask.FeedFamiliarFragmentPreload) aObjectS195S0200000_27.l0;
        Context context = (Context) aObjectS195S0200000_27.l1;
        CallScope callScope = (CallScope) obj;
        callScope.on(4, new ARunnableS147S0000000_10(11));
        return callScope.onDefault(new ARunnableS160S0200000_27(feedFamiliarFragmentPreload, context, 18));
    }

    public AObjectS195S0200000_27(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
