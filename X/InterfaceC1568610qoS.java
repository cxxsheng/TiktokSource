package X;

import android.content.Context;
import org.json.JSONObject;

/* renamed from: X.0qoS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1568610qoS {
    void LIZ(Context context);

    void LIZIZ(C11U8 c11u8);

    void cancelDownload(JSONObject jSONObject);

    C11UI download(Context context, JSONObject jSONObject);

    void onDestroy();

    void onPause();

    void subscribe(Context context, JSONObject jSONObject);

    void unSubscribe(JSONObject jSONObject);
}
