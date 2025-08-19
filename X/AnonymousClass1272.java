package X;

import com.bytedance.android.gamecp.host_api.model.abtest.ClientABTestKey;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1272, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1272 {
    public final String LIZ;
    public final ClientABTestKey<?> LIZIZ;
    public final JSONObject LIZJ;

    public AnonymousClass1272(String gameId, ClientABTestKey<?> abKey, JSONObject abConfig) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        Intrinsics.checkNotNullParameter(abConfig, "abConfig");
        this.LIZ = gameId;
        this.LIZIZ = abKey;
        this.LIZJ = abConfig;
    }
}
