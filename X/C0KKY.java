package X;

import com.ss.android.ugc.aweme.experiment.ImVideoPublishExperimentWrapper;
import com.ss.android.ugc.aweme.services.IExternalService;

/* renamed from: X.0KKY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KKY {
    public static final boolean LIZ() {
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().isDeviceSupportLivePhoto(null) && ImVideoPublishExperimentWrapper.LIZ()) {
            return true;
        }
        return false;
    }
}
