package X;

import android.content.Context;
import com.bytedance.android.gamecp.host_api.service.IBaseHostService;
import org.json.JSONObject;

/* renamed from: X.11Ok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19535511Ok extends IBaseHostService {
    boolean LJFF();

    void LJJJJJ(String str, InterfaceC19535311Oi interfaceC19535311Oi);

    void LJJJLL();

    void LLILLIZIL();

    void cancelOrder(Context context, JSONObject jSONObject);

    void initGameCenterConfig(Context context);

    void orderGame(Context context, JSONObject jSONObject);
}
