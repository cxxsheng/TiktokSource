package X;

import android.content.Context;
import android.content.Intent;
import androidx.core.app.JobIntentService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameExtractorHelper;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadService;
import com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadTask;

/* renamed from: X.0TVB, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TVB {
    public static void LIZ(Context context, String str, String str2, String str3, Object obj, long j) {
        if ((obj instanceof VideoPublishEditModel) && C732750Shy.LIZ()) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) obj;
            C545560LLb c545560LLb = C545560LLb.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PostPublishTrigger start audioPath=");
            sb.append(videoPublishEditModel.mEncodedAudioOutputFile);
            c545560LLb.LJIIJ(StringBuilderCache.release(sb));
            if (UploadFrameExtractorHelper.LJII(videoPublishEditModel)) {
                UploadFrameMonitorHelper.LJ(obj, new C0TV7(context));
                OriginalSoundUploadTask originalSoundUploadTask = new OriginalSoundUploadTask(str, str2, str3, videoPublishEditModel.mEncodedAudioOutputFile, j);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PostPublishTrigger model.mEncodedAudioOutputFile=");
                sb2.append(videoPublishEditModel.mEncodedAudioOutputFile);
                c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
                C0TVX.LIZ(context).LIZIZ(originalSoundUploadTask);
            } else {
                c545560LLb.LJIIJ("PostPublishTrigger uploadAudioNeeded<0 upload audio finish");
            }
            try {
                Intent intent = new Intent();
                intent.putExtra("aweme_id_key", str);
                JobIntentService.LIZIZ(context, OriginalSoundUploadService.class, 3008, intent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pos11", "tri", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C0GHI.LIZIZ, e);
            }
        }
    }
}
