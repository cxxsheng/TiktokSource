package X;

import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaChecker;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465170o7c {
    public static final boolean LIZ(String schema, String appId) {
        String appId2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (LiveSchemaChecker.INSTANCE.checkBdpSum(schema) != LiveSchemaInfo.BdpsumCheckResult.NORMAL) {
            LiveSchemaInfo liveSchemaInfo = LiveSchemaInfo.Companion.parse(schema);
            if (liveSchemaInfo != null) {
                appId2 = liveSchemaInfo.getAppId();
            } else {
                appId2 = null;
            }
            if (!Intrinsics.areEqual(appId2, appId)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
