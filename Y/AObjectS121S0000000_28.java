package Y;

import X.C2249061Cth;
import android.view.View;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.widget.MarqueeView;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class AObjectS121S0000000_28 implements Function1 {
    public final int $t;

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

    public AObjectS121S0000000_28(int i) {
        this.$t = i;
    }

    public static final Object invoke$7(AObjectS121S0000000_28 aObjectS121S0000000_28, Object obj) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(AObjectS121S0000000_28 aObjectS121S0000000_28, Object obj) {
        ((EventMapBuilder) obj).appendParam("enter_from", "download_video");
        return null;
    }

    public static final Object invoke$2(AObjectS121S0000000_28 aObjectS121S0000000_28, Object obj) {
        View view = (View) obj;
        if (view != null) {
            ((MarqueeView) view).LIZ();
            return null;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS121S0000000_28 aObjectS121S0000000_28, Object obj) {
        View view = (View) obj;
        if (view != null) {
            ((MarqueeView) view).LIZJ();
            return null;
        }
        return null;
    }

    public static final Object invoke$0(AObjectS121S0000000_28 aObjectS121S0000000_28, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS36S0000000_28(0));
        return callScope.onDefault(new AObjectS36S0000000_28(1));
    }

    public static final Object invoke$1(AObjectS121S0000000_28 aObjectS121S0000000_28, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS36S0000000_28(9));
        return callScope.onDefault(new AObjectS36S0000000_28(10));
    }

    public static final Object invoke$4(AObjectS121S0000000_28 aObjectS121S0000000_28, Object obj) {
        IExternalService iExternalService = (IExternalService) obj;
        C2249061Cth.LIZ(iExternalService.classnameService().getVideoRecordPermissionActivityClass(), "aweme://studio/task/create");
        C2249061Cth.LIZ(iExternalService.classnameService().getVideoRecordPermissionActivityClass(), "aweme://studio/create");
        return null;
    }

    public static final Object invoke$5(AObjectS121S0000000_28 aObjectS121S0000000_28, Object obj) {
        ((EffectPlatformBuilder) obj).setRegion(IExternalService.Companion.getOrDefault().infoService().getRegion(3));
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS121S0000000_28 aObjectS121S0000000_28, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(4, new AObjectS36S0000000_28(11));
        return callScope.onDefault(new AObjectS36S0000000_28(12));
    }

    public static final Object invoke$8(AObjectS121S0000000_28 aObjectS121S0000000_28, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS36S0000000_28(13));
        return callScope.onDefault(new AObjectS36S0000000_28(14));
    }

    public static final Object invoke$9(AObjectS121S0000000_28 aObjectS121S0000000_28, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS36S0000000_28(15));
        return callScope.onDefault(new AObjectS36S0000000_28(16));
    }
}
