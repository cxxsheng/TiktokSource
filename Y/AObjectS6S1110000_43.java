package Y;

import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.MultiLinkAnchorMicDialog;
import kotlin.jvm.functions.Function0;

/* loaded from: classes39.dex */
public class AObjectS6S1110000_43 implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    public static final Object invoke$0(AObjectS6S1110000_43 aObjectS6S1110000_43) {
        return MultiLinkAnchorMicDialog.onCreate$lambda$5$lambda$4((MultiLinkAnchorMicDialog) aObjectS6S1110000_43.l1, aObjectS6S1110000_43.z2, aObjectS6S1110000_43.s0);
    }

    public static final Object invoke$1(AObjectS6S1110000_43 aObjectS6S1110000_43) {
        return MultiLinkAnchorMicDialog.onCreate$lambda$14$lambda$13((MultiLinkAnchorMicDialog) aObjectS6S1110000_43.l1, aObjectS6S1110000_43.z2, aObjectS6S1110000_43.s0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public AObjectS6S1110000_43(MultiLinkAnchorMicDialog multiLinkAnchorMicDialog, boolean z, String str, int i) {
        this.$t = i;
        this.l1 = multiLinkAnchorMicDialog;
        this.z2 = z;
        this.s0 = str;
    }
}
