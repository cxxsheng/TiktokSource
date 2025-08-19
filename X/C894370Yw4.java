package X;

import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894370Yw4 {
    public final WeakReference<ICommercializeFlowFeedCallback> LIZ;

    public C894370Yw4(ICommercializeFlowFeedCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = new WeakReference<>(callback);
    }
}
