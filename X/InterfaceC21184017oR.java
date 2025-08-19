package X;

import com.android.ttcjpaysdk.base.service.IHostApi;
import com.android.ttcjpaysdk.base.service.IPayLifecycle;
import com.android.ttcjpaysdk.base.service.ITTCJPayComponent;
import org.json.JSONObject;

/* renamed from: X.17oR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21184017oR extends AnonymousClass0782 {
    ITTCJPayComponent LIZ(String str);

    JSONObject LJFF(String str);

    JSONObject LJIILIIL();

    void LJIJJ(String str, JSONObject jSONObject);

    boolean LJJIJIL(JSONObject jSONObject);

    ITTCJPayComponent LJJJJ(IPayLifecycle iPayLifecycle, IHostApi iHostApi);

    void LJJLI(String str, ITTCJPayComponent iTTCJPayComponent);

    void release(String str);
}
