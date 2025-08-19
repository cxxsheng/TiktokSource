package X;

import android.content.Context;
import android.content.Intent;
import androidx.core.app.JobIntentService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameExtractorHelper;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadService;
import com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TVA, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TVA {
    public static void LIZ(final Context context, String str, String str2, Object obj, long j) {
        int i;
        if ((obj instanceof CreationData) && C732750Shy.LIZ()) {
            C545560LLb c545560LLb = C545560LLb.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PostPublishTrigger start audioPath=");
            sb.append(((CreationData) obj).getSafeData().getEncodedAudioOutputFile());
            c545560LLb.LJIIJ(StringBuilderCache.release(sb));
            if (UploadFrameExtractorHelper.LJII(obj)) {
                UploadFrameMonitorHelper.LJ(obj, new InterfaceC751100TRp(context) { // from class: X.0TVC
                });
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(str2);
                Intrinsics.checkNotNull("");
                CreationData creationData = (CreationData) obj;
                String encodedAudioOutputFile = creationData.getSafeData().getEncodedAudioOutputFile();
                if (encodedAudioOutputFile == null) {
                    encodedAudioOutputFile = "";
                }
                OriginalSoundUploadTask originalSoundUploadTask = new OriginalSoundUploadTask(str, str2, "", encodedAudioOutputFile, j);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PostPublishTrigger model.mEncodedAudioOutputFile=");
                sb2.append(creationData.getSafeData().getEncodedAudioOutputFile());
                c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
                Intrinsics.checkNotNull(context);
                C0TVX.LIZ(context).LIZIZ(originalSoundUploadTask);
            } else {
                c545560LLb.LJIIJ("PostPublishTrigger uploadAudioNeeded<0 upload audio finish");
            }
            try {
                Intent intent = new Intent();
                intent.putExtra("aweme_id_key", str);
                if (((CreationData) obj).getPassThroughData().getReeditFromDraft()) {
                    i = 1;
                } else {
                    i = 0;
                }
                intent.putExtra("aweme_edit_type_key", i);
                Intrinsics.checkNotNull(context);
                JobIntentService.LIZIZ(context, OriginalSoundUploadService.class, 3008, intent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf115", "tri", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C0GHI.LIZIZ, e);
            }
        }
    }
}
