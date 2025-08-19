package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TLR, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TLR extends AbstractC753930Tb2 {
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0TLS) {
                if (next != null) {
                    C0TLS c0tls = (C0TLS) next;
                    String str = c0tls.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("removeRelatedFiles draftKey:");
                    sb.append(str);
                    AsyncCompileController.LJII(StringBuilderCache.release(sb));
                    if (!PublishScheduler.nextPublishTaskExist()) {
                        UploadFrameMonitorHelper.LIZJ("PublishOpt  VideoFramesUploadService removeRelatedFiles CleanRecordIntermediateFile", false);
                        C2268221DjV.LIZ().LJIILLIIL().cleanInvalidIntermediateFile("publish_page");
                    }
                    String str2 = c0tls.LIZ;
                    C0TLT c0tlt = C0TLT.c;
                    c0tlt.getClass();
                    if (str2 != null) {
                        try {
                            if (Intrinsics.areEqual(str2, c0tlt.b) && FileUtils.LJIJI(c0tlt.a)) {
                                c0tlt.a = null;
                                c0tlt.b = null;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.lif.cre57", "remdowfi", "java/lang/Exception", ProfileManager.VERSION);
                            C1G59.LJI(C0GHI.LIZIZ, "Delete BGV failed, videoPath: " + c0tlt.a + " error: " + e.getMessage());
                        }
                    }
                    ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.performanceopti.asynccompile.ExamineDoneMsg");
    }
}
