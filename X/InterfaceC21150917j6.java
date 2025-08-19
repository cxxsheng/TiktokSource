package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.recharge.model.ExchangeType;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.17j6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21150917j6 extends InterfaceC1458510nws {
    void EA();

    boolean Kx0();

    void fN(Context context, ExchangeType exchangeType, IImageModel iImageModel, long j, Map<String, String> map, InterfaceC21185817oj interfaceC21185817oj);

    InterfaceC1648280ssx getCashExchangeDelegate(View view, List list, TextView textView, Function1 function1, int i, Context context);
}
