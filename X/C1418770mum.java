package X;

import android.webkit.WebView;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0mum, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1418770mum implements TTCJPayObserver {
    public final InterfaceC1417890mtM LIZ;

    @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
    public final void onMonitor(String str, int i, JSONObject jSONObject) {
    }

    @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
    public final void onWebViewInit(WeakReference<WebView> weakReference) {
    }

    public C1418770mum(InterfaceC1417890mtM interfaceC1417890mtM) {
        this.LIZ = interfaceC1417890mtM;
    }

    @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
    public final void onPayCallback(TTCJPayResult tTCJPayResult) {
        InterfaceC1417890mtM interfaceC1417890mtM;
        if (tTCJPayResult != null && (interfaceC1417890mtM = this.LIZ) != null) {
            interfaceC1417890mtM.LIZ(new C1417880mtL(tTCJPayResult.getCallBackInfo(), tTCJPayResult.getCode()));
        }
    }

    @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
    public void onEvent(String str, Map<String, String> map) {
        InterfaceC1417890mtM interfaceC1417890mtM = this.LIZ;
        if (interfaceC1417890mtM != null) {
            interfaceC1417890mtM.onEvent(str, map);
        } else {
            if (str == null || map == null) {
                return;
            }
            C21063217Nz.LIZIZ(str, map);
        }
    }
}
