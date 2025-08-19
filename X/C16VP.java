package X;

import android.content.Context;
import org.json.JSONObject;

/* renamed from: X.16VP, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16VP {
    void addDebugData(String str, String str2, String str3, String str4, Object obj);

    void autoConnect(Context context, JSONObject jSONObject);

    void clearDebugData();

    boolean getEnterDebugEnable();

    JSONObject getParams(String str);

    boolean isPPEEnable();

    void showLiveLifeDebugDialogFragment(Context context, String str);
}
