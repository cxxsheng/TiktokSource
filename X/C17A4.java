package X;

import com.bytedance.android.live.revlink.impl.behavior.PkPanelType;
import com.bytedance.android.livesdk.link.model.ILeadInfo;
import com.bytedance.android.livesdk.revenue.toolbar.BubbleOpenLocalPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17A4, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17A4 {
    public final C17A9 LIZ;
    public final C17A1 LIZIZ;

    public final void LIZ(ILeadInfo iLeadInfo) {
        BubbleOpenLocalPanel bubbleOpenLocalPanel;
        if (iLeadInfo == null) {
            return;
        }
        C17A9 c17a9 = this.LIZ;
        String bubbleText = iLeadInfo.getBubbleText();
        C17AG c17ag = PkPanelType.Companion;
        Integer numValueOf = Integer.valueOf(iLeadInfo.getBubblePanel());
        c17ag.getClass();
        PkPanelType pkPanelTypeLIZ = C17AG.LIZ(numValueOf);
        if (pkPanelTypeLIZ == PkPanelType.PK) {
            bubbleOpenLocalPanel = BubbleOpenLocalPanel.PkPanel;
        } else if (pkPanelTypeLIZ == PkPanelType.Anchor) {
            bubbleOpenLocalPanel = BubbleOpenLocalPanel.LinkPanel;
        } else {
            bubbleOpenLocalPanel = null;
        }
        c17a9.LIZIZ(new C1933507b0(bubbleText, null, null, 0, null, null, 0, 0, null, 0, bubbleOpenLocalPanel, null, null, null, 15358));
    }

    public C17A4(C17A9 button, C17A1 buttonHelper) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(buttonHelper, "buttonHelper");
        this.LIZ = button;
        this.LIZIZ = buttonHelper;
    }
}
