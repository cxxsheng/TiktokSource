package android.ss.com.vboost;

import android.os.Bundle;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class VboostListener {

    public interface SystemListener {
        void onSystemEvent(int i, int i2, Bundle bundle);
    }

    public interface VboostApplogListener {
        void onInternalEventV3(String str, JSONObject jSONObject, String str2, String str3, String str4);
    }
}
