package X;

import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.032M, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C032M implements IExtendTrackExtension {
    public abstract void LIZJ(String str, List<String> list, C03B7 c03b7, C03AH c03ah);

    public abstract boolean LIZLLL(List<String> list);

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C032N c032n = (C032N) contextGetter.get(C032N.class);
        if (c032n != null && LIZLLL(c032n.LIZ)) {
            LIZJ(eventName, c032n.LIZ, params, contextGetter);
        }
    }
}
