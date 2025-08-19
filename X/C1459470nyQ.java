package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.PaidLiveTicketSaleHelper;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* renamed from: X.0nyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459470nyQ<T> implements Observer {
    public static final C1459470nyQ<T> a = new C1459470nyQ<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 919040494 && key.equals("data_live_mini_app_commerce_status") && !NewCommonSlotOpt.LIZIZ() && kVData.getData() != null) {
            boolean z = LiveFlavorUtils.isDouyin;
            C1673506aA.LIZJ().LJ(ToolbarButton.TICKET_SALE_ANCHOR_MORE.extended());
            InterfaceC1459480nyR interfaceC1459480nyR = PaidLiveTicketSaleHelper.LIZIZ;
            if (interfaceC1459480nyR != null) {
                interfaceC1459480nyR.LIZ(0, null);
            }
            C1673506aA.LJFF().LJ(ToolbarButton.TICKET_SALE_ANCHOR.extended());
        }
    }
}
