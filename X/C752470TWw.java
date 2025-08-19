package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.KtvRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.KtvRestoreHandler$Companion$monitorResDownloadFailed$1;
import java.lang.ref.WeakReference;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0TWw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752470TWw {
    public static C429090GlM LIZIZ(String str, WeakReference weakReference) {
        String string;
        Context context = (Context) weakReference.get();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f11261f);
        } else {
            string = null;
        }
        return new C429090GlM(-411, string, null, false, 5, CollectionsKt__CollectionsKt.listOfNotNull(str), 32);
    }

    public static C429090GlM LIZ(String str, String str2, WeakReference weakReference) {
        String string;
        Context context = (Context) weakReference.get();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f112a80);
        } else {
            string = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(" download failed");
        CreativeMonitorExperiment.LJII("karaoke_draft_restore", new KtvRestoreHandler$Companion$monitorResDownloadFailed$1(StringBuilderCache.release(sb), "other", System.currentTimeMillis() - KtvRestoreHandler.LIZJ));
        return new C429090GlM(-411, string, null, false, 5, CollectionsKt__CollectionsKt.listOfNotNull(str), 32);
    }
}
