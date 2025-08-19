package X;

import com.ss.android.ugc.aweme.player.sdk.api.INetClient;
import com.ss.mediakit.net.AVMDLNetClient;
import com.ss.mediakit.net.Error;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.13UP, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13UP implements C13US {
    public final /* synthetic */ AVMDLNetClient.CompletionListener LIZ;

    public C13UP(AVMDLNetClient.CompletionListener completionListener) {
        this.LIZ = completionListener;
    }

    public final void LIZIZ(JSONObject jSONObject, INetClient.NetError netError) {
        if (netError != null) {
            this.LIZ.onCompletion(null, new Error(netError.code, "", netError.toString()));
        } else {
            this.LIZ.onCompletion(jSONObject, null);
        }
    }

    @Override // X.C13US
    public final void LIZ(JSONObject jSONObject, Map map, INetClient.NetError netError) {
        LIZIZ(jSONObject, netError);
    }
}
