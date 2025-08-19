package com.bytedance.android.ad.sheo.api;

import com.bytedance.android.ad.sheo.SHCreateDSLViewCallback;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface ISHEngine {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void createDSLViewWithTemplateData(String str, SHCreateDSLViewCallback sHCreateDSLViewCallback);

    void createDSLViewWithTemplateUrl(String str, SHCreateDSLViewCallback sHCreateDSLViewCallback);

    boolean isDestroyed();

    void release();

    void sendEvent(String str, JSONObject jSONObject);

    void updateLayout(float f, float f2, int i, int i2);

    public static final class DefaultImpls {
        public static /* synthetic */ void sendEvent$default(ISHEngine iSHEngine, String str, JSONObject jSONObject, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    jSONObject = null;
                }
                iSHEngine.sendEvent(str, jSONObject);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendEvent");
        }
    }
}
