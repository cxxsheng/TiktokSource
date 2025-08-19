package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonMediaRecorder;
import com.lynx.canvas.KryptonMediaRecorderService;
import com.lynx.canvas.recorder.KryptonDefaultMediaRecorder;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0weM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792990weM extends KryptonMediaRecorderService {
    public final BdpAppContext LIZ;
    public final String LIZIZ;

    @Override // com.lynx.canvas.KryptonMediaRecorderService
    public final KryptonMediaRecorder createMediaRecorder() {
        return new KryptonDefaultMediaRecorder(new KryptonDefaultMediaRecorder.Delegate() { // from class: X.0weN
            @Override // com.lynx.canvas.recorder.KryptonDefaultMediaRecorder.Delegate
            public final String getVideoDirectory(String str, boolean z) {
                return "";
            }

            @Override // com.lynx.canvas.recorder.KryptonDefaultMediaRecorder.Delegate
            public final KryptonDefaultMediaRecorder.VideoFileManagementPolicy getVideoFileManagementPolicy() {
                return KryptonDefaultMediaRecorder.VideoFileManagementPolicy.FORCE_KEEP;
            }

            @Override // com.lynx.canvas.recorder.KryptonDefaultMediaRecorder.Delegate
            public final KryptonDefaultMediaRecorder.VideoPathInfo getVideoPathInfo(String str, boolean z) {
                KryptonDefaultMediaRecorder.VideoPathInfo videoPathInfo = new KryptonDefaultMediaRecorder.VideoPathInfo();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.LIZIZ);
                sb.append(File.separator);
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                sb.append(StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null));
                sb.append(".mp4");
                videoPathInfo.path = StringBuilderCache.release(sb);
                PathService pathService = (PathService) this.LIZ.LIZ.getService(PathService.class);
                String str2 = videoPathInfo.path;
                Intrinsics.checkNotNullExpressionValue(str2, "info.path");
                videoPathInfo.url = pathService.toSchemePath(str2);
                return videoPathInfo;
            }
        }, null);
    }

    public C1792990weM(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        String absolutePath = ((PathService) appContext.getService(PathService.class)).getCurrentContextTempDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "appContext.getService(Pa…extTempDir().absolutePath");
        this.LIZIZ = absolutePath;
    }
}
