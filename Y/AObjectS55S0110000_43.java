package Y;

import com.bytedance.android.live.revlink.impl.behavior.ToolbarPkIdleHolder;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.MultiLinkAnchorMicDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.PkAnchorMicDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes39.dex */
public class AObjectS55S0110000_43 implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    public static final Object invoke$0(AObjectS55S0110000_43 aObjectS55S0110000_43) {
        return PkAnchorMicDialog.onCreate$lambda$5$lambda$4((PkAnchorMicDialog) aObjectS55S0110000_43.l0, aObjectS55S0110000_43.z1);
    }

    public static final Object invoke$1(AObjectS55S0110000_43 aObjectS55S0110000_43) {
        return PkAnchorMicDialog.onCreate$lambda$12$lambda$11((PkAnchorMicDialog) aObjectS55S0110000_43.l0, aObjectS55S0110000_43.z1);
    }

    public static final Object invoke$2(AObjectS55S0110000_43 aObjectS55S0110000_43) {
        return PkAnchorMicDialog.tryQueryUser$lambda$20$lambda$18$lambda$17(aObjectS55S0110000_43.z1, (PkAnchorMicDialog) aObjectS55S0110000_43.l0);
    }

    public static final Object invoke$3(AObjectS55S0110000_43 aObjectS55S0110000_43) {
        return MultiLinkAnchorMicDialog.tryQueryUser$lambda$23$lambda$21$lambda$20((MultiLinkAnchorMicDialog) aObjectS55S0110000_43.l0, aObjectS55S0110000_43.z1);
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
            default:
                return null;
        }
    }

    public static final Object invoke$4(AObjectS55S0110000_43 aObjectS55S0110000_43) {
        ToolbarPkIdleHolder.PkIconStatus pkIconStatus;
        ToolbarPkIdleHolder toolbarPkIdleHolder = (ToolbarPkIdleHolder) aObjectS55S0110000_43.l0;
        if (aObjectS55S0110000_43.z1) {
            pkIconStatus = ToolbarPkIdleHolder.PkIconStatus.ANIMATING_PASS_LEAD;
        } else {
            pkIconStatus = ToolbarPkIdleHolder.PkIconStatus.ANIMATING;
        }
        toolbarPkIdleHolder.LJFF = pkIconStatus;
        return Unit.INSTANCE;
    }

    public AObjectS55S0110000_43(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }

    public AObjectS55S0110000_43(PkAnchorMicDialog pkAnchorMicDialog, boolean z, int i) {
        this.$t = i;
        switch (i) {
            case 0:
            case 1:
                this.l0 = pkAnchorMicDialog;
                this.z1 = z;
                break;
            default:
                this.z1 = z;
                this.l0 = pkAnchorMicDialog;
                break;
        }
    }
}
