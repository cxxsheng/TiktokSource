package Y;

import X.C0TM0;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class AObjectS112S0000000_18 implements Function1 {
    public final int $t;

    public static final Object invoke$4(AObjectS112S0000000_18 aObjectS112S0000000_18, Object obj) {
        return null;
    }

    public static final Object invoke$5(AObjectS112S0000000_18 aObjectS112S0000000_18, Object obj) {
        return null;
    }

    public static final Object invoke$7(AObjectS112S0000000_18 aObjectS112S0000000_18, Object obj) {
        return null;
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
            default:
                return null;
        }
    }

    public AObjectS112S0000000_18(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS112S0000000_18 aObjectS112S0000000_18, Object obj) {
        return Integer.valueOf(C0TM0.LIZ((SlideGenericTemplateModel) obj));
    }

    public static final Object invoke$2(AObjectS112S0000000_18 aObjectS112S0000000_18, Object obj) {
        ((EventMapBuilder) obj).appendParam("enter_from", "video_edit_page");
        return null;
    }

    public static final Object invoke$1(AObjectS112S0000000_18 aObjectS112S0000000_18, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS27S0000000_18(2));
        return callScope.onDefault(new AObjectS27S0000000_18(4));
    }

    public static final Object invoke$3(AObjectS112S0000000_18 aObjectS112S0000000_18, Object obj) {
        CallScope callScope = (CallScope) obj;
        int i = VideoPublishActivity.f12579t;
        callScope.on(2, new AObjectS27S0000000_18(1));
        return callScope.onDefault(new AObjectS27S0000000_18(3));
    }

    public static final Object invoke$6(AObjectS112S0000000_18 aObjectS112S0000000_18, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS27S0000000_18(8));
        return callScope.onDefault(new ARunnableS150S0000000_18(1));
    }
}
