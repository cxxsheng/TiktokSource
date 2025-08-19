package X;

import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.vesdk.VEWatermarkParam;
import com.ss.android.vesdk.settings.VideoInvisibleWatermarkSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IAF, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IAF {
    public final C1IAC LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Float LIZLLL;
    public final C289190BFa LJ;
    public final VEWatermarkParam LJFF;
    public final SynthetiseResult LJI;
    public final VideoInvisibleWatermarkSettings LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;

    public C1IAF(C1IAC source, String workspace, boolean z, Float f, VEWatermarkParam vEWatermarkParam, SynthetiseResult synthetiseResult, VideoInvisibleWatermarkSettings videoInvisibleWatermarkSettings, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(synthetiseResult, "synthetiseResult");
        this.LIZ = source;
        this.LIZIZ = workspace;
        this.LIZJ = z;
        this.LIZLLL = f;
        this.LJ = null;
        this.LJFF = vEWatermarkParam;
        this.LJI = synthetiseResult;
        this.LJII = videoInvisibleWatermarkSettings;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = z3;
    }
}
