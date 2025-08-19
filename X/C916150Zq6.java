package X;

import com.bytedance.android.livesdkapi.depend.model.live.StreamCutPosition;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916150Zq6 {
    public final StreamCutPosition LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public C916150Zq6(StreamCutPosition streamCutPosition, boolean z, String resolution, boolean z2, boolean z3, int i) {
        streamCutPosition = (i & 1) != 0 ? null : streamCutPosition;
        z = (i & 2) != 0 ? false : z;
        resolution = (i & 4) != 0 ? "" : resolution;
        z2 = (i & 8) != 0 ? false : z2;
        z3 = (i & 16) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        this.LIZ = streamCutPosition;
        this.LIZIZ = z;
        this.LIZJ = resolution;
        this.LIZLLL = z2;
        this.LJ = z3;
    }
}
