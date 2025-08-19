package com.bytedance.android.live.recharge.exchange.dialog;

import X.InterfaceC21185817oj;
import android.content.Context;
import androidx.appcompat.app.AppCompatDialog;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.recharge.model.ExchangeType;
import java.util.Map;

/* loaded from: classes39.dex */
public abstract class AbsCashExchangeDialog extends AppCompatDialog {
    public abstract void bindData(ExchangeType exchangeType, IImageModel iImageModel, long j, String str, boolean z, Map<String, String> map, InterfaceC21185817oj interfaceC21185817oj);

    public abstract void buyDiamond(long j, InterfaceC21185817oj interfaceC21185817oj);

    public AbsCashExchangeDialog(Context context, int i) {
        super(context, i);
    }
}
