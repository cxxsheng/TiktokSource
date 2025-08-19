package X;

import com.ss.android.ugc.aweme.feed.danmaku.pendant.RemoteResource;
import java.util.Set;

/* renamed from: X.0Kfb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC527440Kfb {
    public final AbstractC527440Kfb LIZ;

    public abstract Set<RemoteResource> LIZIZ(Object obj);

    public AbstractC527440Kfb(AbstractC527440Kfb abstractC527440Kfb) {
        this.LIZ = abstractC527440Kfb;
    }

    public final Set<RemoteResource> LIZ(Object obj) {
        Set<RemoteResource> setLIZIZ = LIZIZ(obj);
        if (setLIZIZ == null) {
            AbstractC527440Kfb abstractC527440Kfb = this.LIZ;
            if (abstractC527440Kfb != null) {
                return abstractC527440Kfb.LIZ(obj);
            }
            return null;
        }
        return setLIZIZ;
    }
}
