package X;

import android.net.Uri;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zpD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915040zpD {
    public static final /* synthetic */ int LIZJ = 0;
    public final Uri LIZ;
    public final CubeConfig LIZIZ;

    public C1915040zpD(String originUrl, Uri uri, CubeConfig cubeConfig) {
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(cubeConfig, "cubeConfig");
        this.LIZ = uri;
        this.LIZIZ = cubeConfig;
    }
}
