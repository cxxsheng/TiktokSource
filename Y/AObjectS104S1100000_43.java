package Y;

import X.C17W6;
import X.C20936116pY;
import X.C21123917ek;
import X.InterfaceC21124217en;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.MultiLinkAnchorMicDialog;
import com.bytedance.android.live.revlink.link.biz.audiencecomponent.MultiAudienceOtherComponent;
import io.reactivex.Observable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS104S1100000_43 implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    public static final Object invoke$2(AObjectS104S1100000_43 aObjectS104S1100000_43) {
        return MultiLinkAnchorMicDialog.onCreate$lambda$18$lambda$17((MultiLinkAnchorMicDialog) aObjectS104S1100000_43.l1, aObjectS104S1100000_43.s0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static final Object invoke$4(AObjectS104S1100000_43 aObjectS104S1100000_43) {
        C17W6 c17w6 = (C17W6) aObjectS104S1100000_43.l1;
        c17w6.a.Fn(aObjectS104S1100000_43.s0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS104S1100000_43 aObjectS104S1100000_43) {
        ((UnexpectedFrameMonitor) aObjectS104S1100000_43.l1).LJIJ(aObjectS104S1100000_43.s0, "leaveMsg");
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS104S1100000_43 aObjectS104S1100000_43) {
        C20936116pY c20936116pY = (C20936116pY) aObjectS104S1100000_43.l1;
        c20936116pY.LIZIZ.c2().LJJ(c20936116pY.LIZ, aObjectS104S1100000_43.s0, c20936116pY.LIZIZ.LLLLLL());
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS104S1100000_43 aObjectS104S1100000_43) {
        MultiAudienceOtherComponent multiAudienceOtherComponent = (MultiAudienceOtherComponent) aObjectS104S1100000_43.l1;
        String str = aObjectS104S1100000_43.s0;
        if (!multiAudienceOtherComponent.q) {
            return Unit.INSTANCE;
        }
        if (str.length() == 0) {
            multiAudienceOtherComponent.g.LIZIZ.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS104S1100000_43 aObjectS104S1100000_43) {
        C21123917ek c21123917ek = (C21123917ek) aObjectS104S1100000_43.l1;
        String str = aObjectS104S1100000_43.s0;
        InterfaceC21124217en interfaceC21124217enLIZIZ = c21123917ek.LIZIZ(str);
        if (interfaceC21124217enLIZIZ != null) {
            Observable observableJust = Observable.just(TuplesKt.to(str, interfaceC21124217enLIZIZ));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
            return observableJust;
        }
        Observable observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty()");
        return observableEmpty;
    }

    public AObjectS104S1100000_43(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
