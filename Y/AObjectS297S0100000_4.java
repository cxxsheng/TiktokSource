package Y;

import X.C0LMC;
import X.C0LWJ;
import X.C1072730due;
import X.C1231970i3U;
import X.C20234613zh;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CommentBrowseRecordListParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public class AObjectS297S0100000_4 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$1(AObjectS297S0100000_4 aObjectS297S0100000_4, Object obj) {
        return ((BaseListFragmentPanel) aObjectS297S0100000_4.l0).lambda$onFollowFail$25((CallScope) obj);
    }

    public static final Object invoke$2(AObjectS297S0100000_4 aObjectS297S0100000_4, Object obj) {
        return ((BaseListFragmentPanel) aObjectS297S0100000_4.l0).lambda$handleVideoEvent$19((Throwable) obj);
    }

    public static final Object invoke$3(AObjectS297S0100000_4 aObjectS297S0100000_4, Object obj) {
        return BaseListFragmentPanel.lambda$handleVideoEvent$15((CommentBrowseRecordListParams) aObjectS297S0100000_4.l0, (C1072730due) obj);
    }

    public static final Object invoke$4(AObjectS297S0100000_4 aObjectS297S0100000_4, Object obj) {
        return BaseListFragmentPanel.lambda$isDouLiteSplashAdShow$4((Aweme) aObjectS297S0100000_4.l0, (CallScope) obj);
    }

    public static final Object invoke$7(AObjectS297S0100000_4 aObjectS297S0100000_4, Object obj) {
        return ((BaseListFragmentPanel) aObjectS297S0100000_4.l0).lambda$onViewCreated$6((C0LWJ) obj);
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
            default:
                return null;
        }
    }

    public AObjectS297S0100000_4(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS297S0100000_4 aObjectS297S0100000_4, Object obj) {
        ((Disposable) aObjectS297S0100000_4.l0).dispose();
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(AObjectS297S0100000_4 aObjectS297S0100000_4, Object obj) {
        ((C0LWJ) obj).LIZ = ((C0LMC) aObjectS297S0100000_4.l0).getFragment();
        return null;
    }

    public static final Object invoke$5(AObjectS297S0100000_4 aObjectS297S0100000_4, Object obj) {
        ((C0LWJ) obj).LIZ = ((C20234613zh) aObjectS297S0100000_4.l0).getFragment();
        return null;
    }

    public static final Object invoke$6(AObjectS297S0100000_4 aObjectS297S0100000_4, Object obj) {
        ((C0LWJ) obj).LIZ = ((C1231970i3U) aObjectS297S0100000_4.l0).getFragment();
        return null;
    }

    public static final Object invoke$8(AObjectS297S0100000_4 aObjectS297S0100000_4, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS484S0100000_1((FeedParam) aObjectS297S0100000_4.l0, 4));
        return callScope.onDefault(new AObjectS14S0000000_4(3));
    }

    public static final Object invoke$9(AObjectS297S0100000_4 aObjectS297S0100000_4, Object obj) {
        View view = (View) aObjectS297S0100000_4.l0;
        Float f = (Float) obj;
        if (view != null) {
            view.setVisibility(0);
            view.setAlpha(f.floatValue());
        }
        return Unit.INSTANCE;
    }
}
