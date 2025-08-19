package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.broadcastgame.api.model.GameType;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.ss.android.http.legacy.client.HttpResponseException;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0niV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449600niV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Throwable th, JSONObject extra) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (th == null) {
            return;
        }
        String message = th.getMessage();
        if (message != null && message.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            BaseMonitor.LJIILJJIL(extra, "error_msg", th.toString());
        } else {
            BaseMonitor.LJIILJJIL(extra, "error_msg", th.getMessage());
        }
        if (th instanceof CustomApiServerException) {
            BaseMonitor.LJIILIIL(extra, "error_code", r3.getErrorCode());
            BaseMonitor.LJIILJJIL(extra, "log_id", ((CustomApiServerException) th).getXTtLogId());
        } else {
            if (th instanceof HttpResponseException) {
                BaseMonitor.LJIILIIL(extra, "error_code", ((HttpResponseException) th).getStatusCode());
                return;
            }
            if (th instanceof ApiException) {
                BaseMonitor.LJIILIIL(extra, "error_code", ((ApiException) th).getErrorCode());
            } else if (th instanceof NetworkErrorException) {
                BaseMonitor.LJIILIIL(extra, "error_code", ((NetworkErrorException) th).statusCode);
            } else {
                BaseMonitor.LJIILIIL(extra, "error_code", -1L);
            }
        }
    }

    public static void LIZIZ(JSONObject extra, C1464280o6B c1464280o6B, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (c1464280o6B == null) {
            return;
        }
        BaseMonitor.LJIILIIL(extra, "game_id", c1464280o6B.LJIILL());
        if (!z) {
            BaseMonitor.LJIILJJIL(extra, "game_name", c1464280o6B.LJIILLIIL());
        }
        String strLIZIZ = c1464280o6B.LIZIZ();
        if ((!TextUtils.isEmpty(strLIZIZ)) && strLIZIZ != null) {
            BaseMonitor.LJIILJJIL(extra, Constants.APP_ID, strLIZIZ);
            BaseMonitor.LJIILJJIL(extra, "app_name", c1464280o6B.LJIILLIIL());
        }
        if (c1464280o6B.LJIIZILJ() == GameType.WMiniGame.getValue()) {
            BaseMonitor.LJIILIIL(extra, "wtimor_game_mode", c1464280o6B.LJIILJJIL());
        }
        BaseMonitor.LJIILIIL(extra, "game_type", c1464280o6B.LJIIZILJ());
    }
}
