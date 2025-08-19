package X;

import com.ss.android.ugc.aweme.player.sdk.api.INetClient;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.13UR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13UR implements C13US {
    public final /* synthetic */ TTVNetClient.CompletionListener LIZ;

    public C13UR(TTVNetClient.CompletionListener completionListener) {
        this.LIZ = completionListener;
    }

    public final void LIZIZ(JSONObject jSONObject, INetClient.NetError netError) {
        if (netError != null) {
            this.LIZ.onCompletion(null, new Error("", -9994, netError.toString()));
        } else {
            this.LIZ.onCompletion(jSONObject, null);
        }
    }

    @Override // X.C13US
    public final void LIZ(JSONObject jSONObject, Map map, INetClient.NetError netError) {
        LIZIZ(jSONObject, netError);
    }
}
