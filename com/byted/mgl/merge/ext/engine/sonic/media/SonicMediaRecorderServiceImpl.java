package com.byted.mgl.merge.ext.engine.sonic.media;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.sonic.media_recorder.RecordingVideoPath;
import com.bytedance.sonic.media_recorder.SonicMediaRecorderService;
import com.minigame.merge.miniapp.GameRecordVideoService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicMediaRecorderServiceImpl extends SonicMediaRecorderService {
    public final BdpAppContext appContext;

    @Override // com.bytedance.sonic.media_recorder.SonicMediaRecorderService
    public RecordingVideoPath getVideoPath() {
        String videoPath = ((GameRecordVideoService) this.appContext.getService(GameRecordVideoService.class)).getVideoFilePath();
        Intrinsics.checkNotNullExpressionValue(videoPath, "videoPath");
        return new RecordingVideoPath(videoPath, ((PathService) this.appContext.getService(PathService.class)).toSchemePath(videoPath));
    }

    public SonicMediaRecorderServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }
}
