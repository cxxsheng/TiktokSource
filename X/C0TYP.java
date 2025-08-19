package X;

import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.ss.android.ugc.aweme.publish.PublishFailOpt;
import com.ss.android.ugc.aweme.scheduler.ForceRetryException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TYP, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TYP {
    public static ForceRetryException LIZ(Exception e) {
        String message;
        Intrinsics.checkNotNullParameter(e, "e");
        if ((e instanceof IllegalArgumentException) && PublishFailOpt.LIZ().getVideoIdNullOpt() && (message = e.getMessage()) != null && StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "video_id", false, 2, (Object) null)) {
            return ForceRetryException.VideoIdCheckError.INSTANCE;
        }
        if (!(e instanceof CronetIOException) || !PublishFailOpt.LIZ().getTtnetErrorRetryOpt()) {
            return null;
        }
        return ForceRetryException.TTNetError.INSTANCE;
    }
}
