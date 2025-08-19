package Y;

import X.C1862007Ax;
import X.C1862107Ay;
import X.InterfaceC1473450oKy;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarMoreDialog;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AObjectS102S0000000_3 implements Function1 {
    public final int $t;

    public static final Object invoke$0(AObjectS102S0000000_3 aObjectS102S0000000_3, Object obj) {
        return AnchorPortraitInteractionFragment.lambda$isDylite$5((CallScope) obj);
    }

    public static final Object invoke$1(AObjectS102S0000000_3 aObjectS102S0000000_3, Object obj) {
        return AbsAudienceInteractionFragment.lambda$isDylite$2((CallScope) obj);
    }

    public static final Object invoke$2(AObjectS102S0000000_3 aObjectS102S0000000_3, Object obj) {
        return LiveToolbarMoreDialog.lambda$adaptiveToolbarsDisable$2((ExtendedToolbarButton) obj);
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

    public AObjectS102S0000000_3(int i) {
        this.$t = i;
    }

    public static final Object invoke$3(AObjectS102S0000000_3 aObjectS102S0000000_3, Object obj) {
        ((InterfaceC1473450oKy) obj).unlock(C1862007Ax.class);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS102S0000000_3 aObjectS102S0000000_3, Object obj) {
        InterfaceC1473450oKy interfaceC1473450oKy = (InterfaceC1473450oKy) obj;
        interfaceC1473450oKy.ld(C1862007Ax.class);
        interfaceC1473450oKy.W4();
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS102S0000000_3 aObjectS102S0000000_3, Object obj) {
        ((InterfaceC1473450oKy) obj).unlock(C1862107Ay.class);
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS102S0000000_3 aObjectS102S0000000_3, Object obj) {
        InterfaceC1473450oKy interfaceC1473450oKy = (InterfaceC1473450oKy) obj;
        interfaceC1473450oKy.ld(C1862107Ay.class);
        interfaceC1473450oKy.W4();
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS102S0000000_3 aObjectS102S0000000_3, Object obj) {
        Optional it = (Optional) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ();
    }
}
