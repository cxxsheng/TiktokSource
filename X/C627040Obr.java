package X;

import android.content.Context;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.core.LiveCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Obr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627040Obr {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final C627090Obw LJIIIZ;
    public final Context LJIIJ;

    public C627040Obr(C627090Obw nodeContext) {
        LiveStreamBuilder liveStreamBuilder;
        int admType;
        Intrinsics.checkNotNullParameter(nodeContext, "nodeContext");
        Context context = nodeContext.LJ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "nodeContext.builder.context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "nodeContext.builder.context.applicationContext");
        this.LJIIJ = applicationContext;
        this.LIZ = "AudioDeviceModuleNode";
        this.LIZIZ = 1;
        this.LIZJ = 1;
        this.LIZLLL = "{\"ak_switch\": {\"enable_stream_decouple\": 0}}";
        this.LJIIIZ = nodeContext;
        LiveStreamBuilder liveStreamBuilder2 = nodeContext.LJ;
        if (!(liveStreamBuilder2 instanceof LiveCore.Builder)) {
            liveStreamBuilder = null;
        } else {
            liveStreamBuilder = liveStreamBuilder2;
        }
        LiveCore.Builder builder = (LiveCore.Builder) liveStreamBuilder;
        if (builder != null) {
            admType = builder.getAdmType();
        } else {
            admType = liveStreamBuilder2.getPushBase().admType;
        }
        this.LIZIZ = admType;
        this.LIZJ = nodeContext.LJ.getPushBase().admSubType;
        String str = nodeContext.LJ.getPushBase().admABConfig;
        this.LIZLLL = str != null ? str : "{\"ak_switch\": {\"enable_stream_decouple\": 0}}";
        this.LJ = nodeContext.LJ.getVideoCaptureDevice() != 3 ? 0 : 1;
        this.LJFF = nodeContext.LJ.getPushBase().enableOptimizeAudioMicObserver;
        this.LJI = nodeContext.LJ.getPushBase().enableOptimizeAudioInputStream;
        this.LJII = nodeContext.LJ.getPushBase().enableAudioConsumeAsync;
        this.LJIIIIZZ = nodeContext.LJ.getPushBase().enableADMLSBundleCrashFix;
        nodeContext.LJ.getPushBase();
        nodeContext.LJ.getPushBase();
    }
}
