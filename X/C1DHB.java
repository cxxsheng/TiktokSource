package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.IOUtils;
import com.bytedance.android.livesdk.config.LIVE_MESSAGE_ZSTD_COMPRESS_ENABLE;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistribution;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.message.model.MD5;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DHB, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DHB {
    public static final C1DHB LIZ = new C1DHB();
    public static int LIZIZ = -1;
    public static byte[] LIZJ;
    public static String LIZLLL;
    public static boolean LJ;

    public static boolean LJ() {
        byte[] bArr;
        if (!LJ) {
            return false;
        }
        Boolean value = LIVE_MESSAGE_ZSTD_COMPRESS_ENABLE.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!value.booleanValue() || LIZIZ <= 0 || (bArr = LIZJ) == null || bArr.length == 0) {
            return false;
        }
        return true;
    }

    public static void LIZ() throws JSONException, NoSuchAlgorithmException, NumberFormatException, IOException {
        JsonObject asJsonObject;
        byte[] byteArray;
        boolean z;
        boolean z2;
        String str;
        LiveResourcesDistribution liveResourcesDistribution = LiveResourcesDistribution.INSTANCE;
        InputStream inputStream = liveResourcesDistribution.getInputStream("zstd_dict_model_conf.json", "live_im_push_compress_zstd_dict");
        byte[] bArr = null;
        if (inputStream != null) {
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            if (!(inputStreamReader instanceof BufferedReader)) {
                inputStreamReader = new BufferedReader(inputStreamReader, 8192);
            }
            asJsonObject = C0E5W.LIZLLL.parse(inputStreamReader).getAsJsonObject();
        } else {
            asJsonObject = null;
        }
        int i = -1;
        if (asJsonObject == null) {
            LIZLLL(-1, "zstd model not download", false);
            return;
        }
        String asString = asJsonObject.get("zstd_dict_version").getAsString();
        if (asString != null) {
            i = Integer.parseInt(asString);
        }
        LIZIZ = i;
        LIZLLL = asJsonObject.get("zstd_dict_md5").getAsString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read zstd config, dict version: ");
        sb.append(LIZIZ);
        sb.append(", md5: ");
        sb.append(LIZLLL);
        C1DGN.LIZ(StringBuilderCache.release(sb));
        InputStream inputStream2 = liveResourcesDistribution.getInputStream("zstd_dict_model.zstd", "live_im_push_compress_zstd_dict");
        if (inputStream2 != null) {
            byteArray = IOUtils.toByteArray(inputStream2);
        } else {
            byteArray = null;
        }
        String strHexdigest = MD5.hexdigest(byteArray);
        if (strHexdigest != null && strHexdigest.length() != 0 && TextUtils.equals(LIZLLL, strHexdigest)) {
            z = true;
        } else {
            z = false;
        }
        if (LIZIZ > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                C1DGN.LIZ("check zstd dict md5 success, zstd dict load");
                LIZLLL(LIZIZ, "success", true);
                bArr = byteArray;
                LIZJ = bArr;
            }
            str = "version illegal";
        } else {
            str = "md5 not match";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("check zstd dict md5 failed, zstd dict illegal due to ");
        sb2.append(str);
        C1DGN.LIZ(StringBuilderCache.release(sb2));
        LIZLLL(LIZIZ, str, false);
        LIZJ(str, null);
        LIZJ = bArr;
    }

    public static void LIZJ(String str, Throwable th) throws JSONException {
        String message;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (th != null && (message = th.getMessage()) != null) {
            jSONObject3.put("cause", message);
        }
        LiveTracingMonitor.LJ("ttlive_message_zstd_init_status_error", LiveTracingMonitor.EventModule.LIVE_MESSAGE, jSONObject, jSONObject2, jSONObject3);
    }

    public static void LIZLLL(int i, String str, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", z);
        jSONObject.put("zstd_dict_version", i);
        jSONObject.put("hint", str);
        LiveTracingMonitor.LJ("ttlive_message_zstd_init_status_all", LiveTracingMonitor.EventModule.LIVE_MESSAGE, jSONObject, new JSONObject(), new JSONObject());
    }

    public static void LIZIZ(String which, String reason, Throwable th) throws JSONException {
        String message;
        Intrinsics.checkNotNullParameter(which, "which");
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("which", which);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        jSONObject.put("is_oom", th instanceof OutOfMemoryError);
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (th != null && (message = th.getMessage()) != null) {
            jSONObject3.put("cause", message);
        }
        LiveTracingMonitor.LJ("ttlive_message_decompress_status_error", LiveTracingMonitor.EventModule.LIVE_MESSAGE, jSONObject, jSONObject2, jSONObject3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message ");
        sb.append(which);
        sb.append(" decompress failed due to ");
        sb.append(reason);
        String info = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(info, "info");
        if (th != null) {
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LJ("LiveMessageTracer", info, th);
        } else {
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LIZLLL("LiveMessageTracer", info);
        }
    }
}
