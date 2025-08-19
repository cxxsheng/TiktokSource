package X;

import X.C1B8Z;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20294414Mh<T, K extends C1B8Z> extends AbstractC20294114Me<T> {
    public abstract Map<String, String> LIZJ(K k);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC20294414Mh(C2MobEventName event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.AbstractC20294114Me
    public final Map<String, String> LIZIZ(Object obj) {
        C1B8Z c1b8z;
        if (!(obj instanceof C1B8Z) || (c1b8z = (C1B8Z) obj) == null) {
            return null;
        }
        return LIZJ(c1b8z);
    }
}
