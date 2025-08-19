package X;

import com.ss.android.ugc.aweme.feed.mensa.MensaEventFunction;
import com.ss.android.ugc.aweme.feed.mensa.behavior.event.MensaEventPriority;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19S5, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C19S5 {
    public abstract MensaEventPriority LIZ();

    public abstract C19SN LIZIZ();

    public abstract MensaEventFunction LIZJ(C19SN c19sn, MensaContext mensaContext);

    public MensaEventFunction LIZLLL(C19SN mEvent, MensaContext mContext, String processId) {
        Intrinsics.checkNotNullParameter(mEvent, "mEvent");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(processId, "processId");
        return LIZJ(mEvent, mContext);
    }
}
