package X;

import android.view.SurfaceView;
import android.view.View;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BGD, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BGD extends DetailFeedAnimConfig {
    public final Aweme LIZ;
    public final View LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final SurfaceView LJI;
    public final boolean LJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BGD(Aweme aweme, View viewToAnim, boolean z, boolean z2, boolean z3, boolean z4, SurfaceView surfaceView, boolean z5, int i) {
        super(0);
        z = (i & 4) != 0 ? true : z;
        z2 = (i & 8) != 0 ? true : z2;
        z3 = (i & 16) != 0 ? true : z3;
        z4 = (i & 32) != 0 ? true : z4;
        surfaceView = (i & 64) != 0 ? null : surfaceView;
        z5 = (i & 128) != 0 ? false : z5;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewToAnim, "viewToAnim");
        this.LIZ = aweme;
        this.LIZIZ = viewToAnim;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = surfaceView;
        this.LJII = z5;
    }
}
