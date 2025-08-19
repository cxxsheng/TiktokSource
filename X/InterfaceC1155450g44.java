package X;

import android.view.View;
import com.bytedance.ies.xbridge.XBridgeMethod;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0g44, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1155450g44 {
    void LIZ(JSONObject jSONObject);

    C1156400g5b LIZIZ(String str);

    void LIZJ();

    void destroy();

    View getRealView();

    void initView();

    boolean isShowing();

    void loadUrl(String str);

    void onClose();

    void onHide();

    void onOpen();

    void onShow();

    void registerXBridges(List<Class<? extends XBridgeMethod>> list);

    void sendEvent(String str, JSONObject jSONObject);

    void setGlobalProps(Map<String, ? extends Object> map);

    void updateScreenMetrics(int i, int i2);
}
