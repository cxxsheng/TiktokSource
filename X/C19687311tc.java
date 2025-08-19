package X;

import com.bytedance.android.gamecp.business.gamedetail.base.model.VideoRotation;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19687311tc {
    public final String LIZ;
    public final int LIZIZ;
    public final VideoRotation LIZJ;
    public boolean LIZLLL;
    public final GameImageBundler LJ;

    public C19687311tc(String url, int i, VideoRotation rotation, boolean z, GameImageBundler gameImageBundler, int i2) {
        z = (i2 & 8) != 0 ? false : z;
        gameImageBundler = (i2 & 16) != 0 ? null : gameImageBundler;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        this.LIZ = url;
        this.LIZIZ = i;
        this.LIZJ = rotation;
        this.LIZLLL = z;
        this.LJ = gameImageBundler;
    }
}
