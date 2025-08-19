package com.bytedance.android.anniex.detect;

import com.ss.ttm.player.MediaPlayer;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.anniex.detect.SnapshotPipeline", f = "DetectorConfig.kt", i = {0, 0}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO}, m = "run", n = {"this", "context"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class SnapshotPipeline$run$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SnapshotPipeline this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotPipeline$run$1(SnapshotPipeline snapshotPipeline, Continuation<? super SnapshotPipeline$run$1> continuation) {
        super(continuation);
        this.this$0 = snapshotPipeline;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
