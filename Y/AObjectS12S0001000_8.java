package Y;

import X.C0F5S;
import X.C385010EwS;
import X.C388590F5i;
import com.bytedance.kmp.play_feedback.ui.PlayerFeedbackDialogKt;
import com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl.CommonSubscribeManagePageComposeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class AObjectS12S0001000_8 implements Function2 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS12S0001000_8(int i, int i2) {
        this.$t = i2;
        this.i0 = i;
    }

    public static final Object invoke$0(AObjectS12S0001000_8 aObjectS12S0001000_8, Object obj, Object obj2) {
        int i = aObjectS12S0001000_8.i0;
        ((Integer) obj2).intValue();
        PlayerFeedbackDialogKt.LIZ((C0F5S) obj, C385010EwS.LIZ(i | 1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS12S0001000_8 aObjectS12S0001000_8, Object obj, Object obj2) {
        int i = aObjectS12S0001000_8.i0;
        ((Integer) obj2).intValue();
        PlayerFeedbackDialogKt.LIZJ((C0F5S) obj, C385010EwS.LIZ(i | 1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS12S0001000_8 aObjectS12S0001000_8, Object obj, Object obj2) {
        int i = aObjectS12S0001000_8.i0;
        ((Integer) obj2).intValue();
        CommonSubscribeManagePageComposeKt.LIZIZ((C0F5S) obj, C385010EwS.LIZ(i | 1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS12S0001000_8 aObjectS12S0001000_8, Object obj, Object obj2) {
        int i = aObjectS12S0001000_8.i0;
        ((Integer) obj2).intValue();
        C388590F5i.LIZIZ((C0F5S) obj, C385010EwS.LIZ(i | 1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS12S0001000_8 aObjectS12S0001000_8, Object obj, Object obj2) {
        int i = aObjectS12S0001000_8.i0;
        ((Integer) obj2).intValue();
        C388590F5i.LIZ((C0F5S) obj, C385010EwS.LIZ(i | 1));
        return Unit.INSTANCE;
    }
}
