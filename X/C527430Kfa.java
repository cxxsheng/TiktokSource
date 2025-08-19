package X;

import com.ss.android.ugc.aweme.feed.danmaku.pendant.RemoteResource;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kfa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527430Kfa {
    public final File LIZ;

    public C527430Kfa(File storageDirFile) {
        Intrinsics.checkNotNullParameter(storageDirFile, "storageDirFile");
        this.LIZ = storageDirFile;
    }

    public final File LIZ(RemoteResource remoteResource) {
        Intrinsics.checkNotNullParameter(remoteResource, "remoteResource");
        String url = remoteResource.LIZ;
        Intrinsics.checkNotNullParameter(url, "url");
        return new File(this.LIZ, Md5Utils.hexDigest(url));
    }
}
