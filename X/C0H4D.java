package X;

import com.ss.ttvideoengine.utils.Error;
import org.json.JSONObject;

/* renamed from: X.0H4D, reason: invalid class name */
/* loaded from: classes3.dex */
public interface C0H4D {
    void onCancelled();

    void onCompletion(JSONObject jSONObject, Error error);

    void onRetry(Error error);
}
