package com.byted.mgl.merge.ext.engine.krypton.recorder;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.lynx.canvas.KryptonMediaRecorder;
import com.lynx.canvas.KryptonMediaRecorderService;
import com.lynx.canvas.recorder.KryptonDefaultMediaRecorder;
import com.minigame.merge.miniapp.GameRecordVideoService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LynxKryptonMediaRecorderServiceImpl extends KryptonMediaRecorderService {
    public final BdpAppContext appContext;

    private final KryptonDefaultMediaRecorder.Delegate createMediaRecorderDelegate() {
        return new KryptonDefaultMediaRecorder.Delegate() { // from class: com.byted.mgl.merge.ext.engine.krypton.recorder.LynxKryptonMediaRecorderServiceImpl.createMediaRecorderDelegate.1
            @Override // com.lynx.canvas.recorder.KryptonDefaultMediaRecorder.Delegate
            public String getVideoDirectory(String mimeType, boolean z) {
                Intrinsics.checkNotNullParameter(mimeType, "mimeType");
                return "";
            }

            @Override // com.lynx.canvas.recorder.KryptonDefaultMediaRecorder.Delegate
            public KryptonDefaultMediaRecorder.VideoFileManagementPolicy getVideoFileManagementPolicy() {
                return KryptonDefaultMediaRecorder.VideoFileManagementPolicy.FORCE_KEEP;
            }

            @Override // com.lynx.canvas.recorder.KryptonDefaultMediaRecorder.Delegate
            public KryptonDefaultMediaRecorder.VideoPathInfo getVideoPathInfo(String mimeType, boolean z) {
                Intrinsics.checkNotNullParameter(mimeType, "mimeType");
                KryptonDefaultMediaRecorder.VideoPathInfo videoPathInfo = new KryptonDefaultMediaRecorder.VideoPathInfo();
                videoPathInfo.path = ((GameRecordVideoService) LynxKryptonMediaRecorderServiceImpl.this.appContext.getService(GameRecordVideoService.class)).getVideoFilePath();
                PathService pathService = (PathService) LynxKryptonMediaRecorderServiceImpl.this.appContext.getService(PathService.class);
                String str = videoPathInfo.path;
                Intrinsics.checkNotNullExpressionValue(str, "info.path");
                videoPathInfo.url = pathService.toSchemePath(str);
                return videoPathInfo;
            }
        };
    }

    @Override // com.lynx.canvas.KryptonMediaRecorderService
    public KryptonMediaRecorder createMediaRecorder() {
        return new KryptonDefaultMediaRecorder(createMediaRecorderDelegate(), null);
    }

    public LynxKryptonMediaRecorderServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }
}
