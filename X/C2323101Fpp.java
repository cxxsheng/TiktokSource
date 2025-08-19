package X;

import com.bytedance.ies.bullet.core.IBulletPerfClient;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Fpp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323101Fpp extends IBulletPerfClient.Base {
    @Override // com.bytedance.ies.bullet.core.IBulletPerfClient.Base, com.bytedance.ies.bullet.core.IBulletPerfClient
    public final void onSetup(JSONObject engineMetrics, JSONObject bulletMetrics) {
        Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
        Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
    }
}
