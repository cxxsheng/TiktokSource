package com.byted.mgl.merge.service.api.permission;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public interface OnMiniGameAuthorizeEventListener {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void onAuthorizeFail(int i, String str);

    void onAuthorizeRejectResult(int i, String str);

    void onAuthorizeSuccess(boolean z, Map<String, Boolean> map);

    void onDialogClick(int i);

    void onDialogMobEvent(String str, JSONObject jSONObject);

    void onDialogProtocolClick(String str);

    void onDialogShow();

    public static final class DefaultImpls {
        public static void onAuthorizeRejectResult(OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener, int i, String str) {
        }

        public static void onDialogClick(OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener, int i) {
        }

        public static void onDialogMobEvent(OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener, String event, JSONObject params) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(params, "params");
        }

        public static void onDialogProtocolClick(OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener, String schema) {
            Intrinsics.checkNotNullParameter(schema, "schema");
        }

        public static void onDialogShow(OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener) {
        }

        public static /* synthetic */ void onAuthorizeRejectResult$default(OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener, int i, String str, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    str = null;
                }
                onMiniGameAuthorizeEventListener.onAuthorizeRejectResult(i, str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAuthorizeRejectResult");
        }
    }
}
