package X;

import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dTh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1056020dTh implements IExtendTrackExtension {
    public abstract void LIZJ(String str, C03B7 c03b7, C03AH c03ah);

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        if (contextGetter.get(C1056030dTi.class) == null) {
            return;
        }
        LIZJ(eventName, params, contextGetter);
    }
}
