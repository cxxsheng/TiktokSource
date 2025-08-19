package X;

import com.bytedance.android.livesdkapi.depend.message.SubscribeRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aQ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938450aQ4 {
    public final SubscribeRequest LIZ;
    public final TenantPublishers LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C938450aQ4)) {
            return false;
        }
        C938450aQ4 c938450aQ4 = (C938450aQ4) obj;
        return Intrinsics.areEqual(this.LIZ, c938450aQ4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c938450aQ4.LIZIZ);
    }

    public final int hashCode() {
        SubscribeRequest subscribeRequest = this.LIZ;
        int iHashCode = (subscribeRequest == null ? 0 : subscribeRequest.hashCode()) * 31;
        TenantPublishers tenantPublishers = this.LIZIZ;
        return iHashCode + (tenantPublishers != null ? tenantPublishers.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkyLightStateEvent(data=");
        sb.append(this.LIZ);
        sb.append(", newData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C938450aQ4() {
        this(null, null);
    }

    public C938450aQ4(SubscribeRequest subscribeRequest, TenantPublishers tenantPublishers) {
        this.LIZ = subscribeRequest;
        this.LIZIZ = tenantPublishers;
    }
}
