package X;

import android.os.Handler;
import com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule;
import com.bytedance.ieslivestreamsdk.log.LiveStreamLogService;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.utils.NodeShare;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Obw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627090Obw {
    public AudioDeviceModule LIZ;
    public com.ss.avframework.engine.AudioDeviceModule LIZIZ;
    public LiveStreamLogService LIZJ;
    public Handler LIZLLL;
    public final LiveStreamBuilder LJ;
    public final C627060Obt LJFF;
    public final NodeShare LJI;

    public C627090Obw(LiveStreamBuilder builder, C627060Obt listenerManager, NodeShare nodeShare) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(listenerManager, "listenerManager");
        Intrinsics.checkNotNullParameter(nodeShare, "nodeShare");
        this.LJ = builder;
        this.LJFF = listenerManager;
        this.LJI = nodeShare;
    }
}
