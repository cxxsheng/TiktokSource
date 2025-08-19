package X;

import android.net.Uri;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformMiniAppDebugger;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o7d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465180o7d {
    public static int LIZ(String schema) {
        String versionType;
        Intrinsics.checkNotNullParameter(schema, "schema");
        PluginType.Companion.getClass();
        if (C1431240nEt.LIZ(schema) == PluginType.LYNX && C1431250nEu.LIZ(schema)) {
            return 1;
        }
        LiveSchemaInfo liveSchemaInfo = LiveSchemaInfo.Companion.parse(schema);
        if (liveSchemaInfo != null) {
            versionType = liveSchemaInfo.getVersionType();
        } else {
            versionType = null;
        }
        if (!Intrinsics.areEqual(versionType, "preview")) {
            if (C1431240nEt.LIZ(schema) == PluginType.MINI_APP) {
                if (!OpenPlatformMiniAppDebugger.Companion.LIZIZ(schema)) {
                    if (schema.length() != 0) {
                        Uri uri = Uri.parse(schema);
                        if (Intrinsics.areEqual(uri.getHost(), "microapp")) {
                            if (Intrinsics.areEqual(uri.getQueryParameter("version_type"), "latest") || Intrinsics.areEqual(uri.getQueryParameter("version_type"), "audit") || Intrinsics.areEqual(uri.getQueryParameter("version_type"), "preview")) {
                                return 2;
                            }
                            return 0;
                        }
                        return 0;
                    }
                    return 0;
                }
                return 2;
            }
            return 0;
        }
        return 2;
    }
}
