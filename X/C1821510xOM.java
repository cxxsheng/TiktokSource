package X;

import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.android.xr.xrsdk_api.model.XrExternalUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xOM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821510xOM {
    public final long LIZ;
    public final String LIZIZ;
    public C1828450xZY LIZJ;
    public CallerState LIZLLL;
    public RecordState LJ;
    public CameraState LJFF;
    public final XrExternalUserInfo LJI;
    public final int LJII;

    static {
        new Object() { // from class: X.0xFP
        };
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{imUid = ");
        sb.append(this.LIZ);
        sb.append(", secondUid = ");
        sb.append(this.LIZIZ);
        sb.append(", textureView = ");
        sb.append(this.LIZJ);
        sb.append(",\n state = ");
        sb.append(this.LIZLLL);
        sb.append(", recordState = ");
        sb.append(this.LJ);
        sb.append(", cameraState = ");
        sb.append(this.LJFF);
        sb.append(", type = ");
        sb.append(this.LJII);
        sb.append(", displayInfo = ");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1821510xOM(long j, String str, C1828450xZY c1828450xZY, CallerState state, RecordState recordState, CameraState cameraState, XrExternalUserInfo xrExternalUserInfo) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(recordState, "recordState");
        Intrinsics.checkNotNullParameter(cameraState, "cameraState");
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = c1828450xZY;
        this.LIZLLL = state;
        this.LJ = recordState;
        this.LJFF = cameraState;
        this.LJI = xrExternalUserInfo;
        this.LJII = 1;
    }
}
