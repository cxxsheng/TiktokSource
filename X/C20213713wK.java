package X;

import android.app.Application;
import bolts.Task;
import com.bytedance.ttnet.ITTNetDepend;
import com.bytedance.ttnet.cronet.AbsCronetDependAdapter;
import com.ss.android.ugc.aweme.network.NetworkConfigBuilder;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13wK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20213713wK {
    public final Application LIZ;
    public final ITTNetDepend LIZIZ;
    public final AbsCronetDependAdapter LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Executor LJI;
    public final C20213913wM LJII;
    public final C20213813wL LJIIIIZZ;
    public final C20214013wN LJIIIZ;

    public C20213713wK(NetworkConfigBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZJ;
        this.LIZJ = builder.LIZLLL;
        this.LIZLLL = builder.LJ;
        this.LJ = builder.LJFF;
        this.LJFF = builder.LJI;
        Executor BACKGROUND_EXECUTOR = builder.LJII;
        if (BACKGROUND_EXECUTOR == null) {
            BACKGROUND_EXECUTOR = Task.BACKGROUND_EXECUTOR;
            Intrinsics.checkNotNullExpressionValue(BACKGROUND_EXECUTOR, "BACKGROUND_EXECUTOR");
        }
        this.LJI = BACKGROUND_EXECUTOR;
        this.LJII = new C20213913wM(builder);
        this.LJIIIIZZ = new C20213813wL(builder);
        this.LJIIIZ = new C20214013wN(builder);
    }
}
