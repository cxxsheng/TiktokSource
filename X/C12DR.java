package X;

import com.ss.android.ugc.aweme.plugin.xground.player.api.IResolutionInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12DR, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12DR {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final JSONObject LIZ(IResolutionInfo info) throws JSONException {
        Intrinsics.checkNotNullParameter(info, "info");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", info.getId());
        jSONObject.put("name", info.getName());
        jSONObject.put("bitRate", info.getBitRate());
        jSONObject.put("frameRate", info.getFrameRate());
        jSONObject.put("isDefaultChoice", info.isDefaultChoice());
        jSONObject.put("isEnable", info.isEnable());
        jSONObject.put("peakBitRate", info.getPeakBitRate());
        jSONObject.put("resolution", info.getResolution());
        return jSONObject;
    }
}
