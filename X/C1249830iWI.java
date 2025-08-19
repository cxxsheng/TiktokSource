package X;

import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.ComponentType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iWI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249830iWI {
    public final Message LIZ;
    public final ComponentType LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1249830iWI)) {
            return false;
        }
        C1249830iWI c1249830iWI = (C1249830iWI) obj;
        return Intrinsics.areEqual(this.LIZ, c1249830iWI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1249830iWI.LIZIZ);
    }

    public final int hashCode() {
        Message message = this.LIZ;
        int iHashCode = (message != null ? message.hashCode() : 0) * 31;
        ComponentType componentType = this.LIZIZ;
        return iHashCode + (componentType != null ? componentType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{launchComponentMessage.what = ");
        sb.append(this.LIZ.what);
        sb.append(", launchComponentType = ");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1249830iWI(Message message, ComponentType componentType) {
        this.LIZ = message;
        this.LIZIZ = componentType;
    }
}
