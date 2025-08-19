package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.clientai.ClientAiPredictResult;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0TIU, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TIU {
    public static final String LIZ = String.valueOf(AppContextManager.INSTANCE.getAppId());

    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0TIT c0tit = C0TIT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicPreloadManager ==> ");
        sb.append(msg);
        ToolsLogUtil.i(c0tit, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZIZ(final String scene, final String creationId, final String shootWay, final Function2 callback) {
        final String str = "video_edit_page";
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload music scene: ");
        sb.append(scene);
        LIZ(StringBuilderCache.release(sb));
        PTYTaskData pTYTaskData = new PTYTaskData(new JSONObject());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(false, "edit_music_click_predict", 1.0f);
        IPitayaCore core = PitayaCoreFactory.getCore(LIZ);
        if (core.isReady()) {
            core.runTask("tools_music_predict", pTYTaskData, pTYTaskConfig, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.pitaya.music.MusicPreloadManager$predictPreloadMusic$1
                /* JADX WARN: Removed duplicated region for block: B:47:0x0100 A[PHI: r13
                  0x0100: PHI (r13v4 java.lang.String) = (r13v2 java.lang.String), (r13v5 java.lang.String) binds: [B:46:0x00fe, B:44:0x00fb] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onResult(boolean r22, com.bytedance.pitaya.api.bean.PTYError r23, com.bytedance.pitaya.api.bean.PTYTaskData r24, com.bytedance.pitaya.api.bean.PTYPackageInfo r25) {
                    /*
                        Method dump skipped, instructions count: 312
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pitaya.music.MusicPreloadManager$predictPreloadMusic$1.onResult(boolean, com.bytedance.pitaya.api.bean.PTYError, com.bytedance.pitaya.api.bean.PTYTaskData, com.bytedance.pitaya.api.bean.PTYPackageInfo):void");
                }
            });
            return;
        }
        LIZ("pitaya is not ready return false");
        callback.invoke(Boolean.FALSE, new ClientAiPredictResult(false, "", "", "", -111, 0L, creationId, "video_edit_page", shootWay));
    }
}
