package X;

import android.net.Uri;
import bytedance.io.BdMediaFileSystem;
import com.bytedance.android.gamecp.host_api.cloudgame.CGDownloadMediaType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PMF, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PMF {
    public final Uri LIZ(CGDownloadMediaType mediaType, String name) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(name, "name");
        int i = C0PIB.LIZ[mediaType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return BdMediaFileSystem.createImageUri(C1621630sBy.LJI(), name);
        }
        return BdMediaFileSystem.LIZJ(C1621630sBy.LJI(), name);
    }
}
