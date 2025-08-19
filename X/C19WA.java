package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.freeflowcard.data.FreeflowNoticeApi;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19WA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19WA {
    public static ListenableFuture LIZ(String oid) {
        Intrinsics.checkNotNullParameter(oid, "oid");
        try {
            return FreeflowNoticeApi.LIZIZ.sendNotice(oid);
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fre1.dat.fre27", "sennot", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw FreeflowNoticeApi.LIZ.propagateCompatibleException(e);
        }
    }
}
