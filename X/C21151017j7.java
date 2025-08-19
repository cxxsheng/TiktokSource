package X;

import Y.ADListenerS723S0100000_43;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.recharge.exchange.dialog.AbsCashExchangeDialog;
import com.bytedance.android.live.recharge.model.ExchangeType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17j7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21151017j7 {
    public AbsCashExchangeDialog LIZ;

    public C21151017j7(AbsCashExchangeDialog absCashExchangeDialog) {
        this.LIZ = absCashExchangeDialog;
        if (absCashExchangeDialog != null) {
            absCashExchangeDialog.setCancelable(false);
            absCashExchangeDialog.setCanceledOnTouchOutside(false);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(absCashExchangeDialog, new ADListenerS723S0100000_43(this, 7));
        }
    }

    public final void LIZ(ExchangeType type, IImageModel iImageModel, long j, String str, boolean z, Map<String, String> extraMap, InterfaceC21185817oj interfaceC21185817oj) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        AbsCashExchangeDialog absCashExchangeDialog = this.LIZ;
        if (absCashExchangeDialog != null) {
            absCashExchangeDialog.bindData(type, iImageModel, j, str, z, extraMap, interfaceC21185817oj);
        }
    }
}
