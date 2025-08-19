package Y;

import X.AbstractC2296211EnY;
import X.C1ESG;
import X.C2296231Ena;
import X.InterfaceC2296241Enb;
import android.content.DialogInterface;
import com.bytedance.kmp.touch_infra.commonsubscibe.platform.landscape.CommonSubscribeLandscapePanel;
import com.ss.android.ugc.aweme.base.widget.bottomsheet.core.BottomSheetPanelDialog;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class ADListenerS728S0100000_49 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    public static final void onDismiss$3(ADListenerS728S0100000_49 aDListenerS728S0100000_49, DialogInterface dialogInterface) {
        CommonSubscribeLandscapePanel.onCreate$lambda$4((CommonSubscribeLandscapePanel) aDListenerS728S0100000_49.l0, dialogInterface);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
        }
    }

    public ADListenerS728S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS728S0100000_49 aDListenerS728S0100000_49, DialogInterface dialogInterface) {
        BottomSheetPanelDialog bottomSheetPanelDialog = (BottomSheetPanelDialog) aDListenerS728S0100000_49.l0;
        Iterator<T> it = bottomSheetPanelDialog.stateChangeListeners.iterator();
        while (it.hasNext()) {
            ((C1ESG) it.next()).onDismiss(bottomSheetPanelDialog.closeType);
        }
    }

    public static final void onDismiss$1(ADListenerS728S0100000_49 aDListenerS728S0100000_49, DialogInterface dialogInterface) {
        com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelDialog bottomSheetPanelDialog = (com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelDialog) aDListenerS728S0100000_49.l0;
        Iterator<T> it = bottomSheetPanelDialog.stateChangeListeners.iterator();
        while (it.hasNext()) {
            ((C1ESG) it.next()).onDismiss(bottomSheetPanelDialog.closeType);
        }
    }

    public static final void onDismiss$2(ADListenerS728S0100000_49 aDListenerS728S0100000_49, DialogInterface dialogInterface) {
        InterfaceC2296241Enb interfaceC2296241Enb = ((AbstractC2296211EnY) aDListenerS728S0100000_49.l0).d;
        if (interfaceC2296241Enb != null) {
            C2296231Ena c2296231Ena = (C2296231Ena) interfaceC2296241Enb;
            AbstractC2296211EnY abstractC2296211EnY = c2296231Ena.LIZ;
            if (!abstractC2296211EnY.g && abstractC2296211EnY.LJFF().LIZ != null) {
                c2296231Ena.LIZ.LJFF().LIZ.onCancel();
            }
        }
    }
}
