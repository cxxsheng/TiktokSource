package X;

import com.bytedance.ieslivestreamsdk.log.LiveStreamLogService;
import com.bytedance.ieslivestreamsdk.manager.IESScene;
import com.bytedance.ieslivestreamsdk.pipeline.IESLiveBasePipeline;
import com.ss.avframework.engine.VeLivePusherNode;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Oc1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627140Oc1 extends IESLiveBasePipeline {
    public C627660Ocr LJI;
    public C627050Obs LJII;
    public C627120Obz LJIIIIZZ;
    public VeLivePusherNode LJIIIZ;
    public C627130Oc0 LJIIJ;
    public IESScene LJIIJJI;
    public final LiveStreamLogService LJIIL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C627140Oc1(LiveStreamBuilder builder, C627060Obt listenerManager, String sdkParams, LiveStreamLogService liveStreamLogService) {
        super(builder, listenerManager, sdkParams, liveStreamLogService);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(listenerManager, "listenerManager");
        Intrinsics.checkNotNullParameter(sdkParams, "sdkParams");
        this.LJIIL = liveStreamLogService;
        this.LJIIJJI = IESScene.SCREEN_NORMAL;
    }
}
