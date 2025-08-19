package X;

import com.bytedance.platform.aio.channel.js.model.BytesContentType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17gQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21134317gQ extends AbstractC21135017gX {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final BytesContentType LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21134317gQ) {
            return CheckNpe.checkEqual(((C21134317gQ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Operation$CreateChannel:%s,%s,%s,%s", LIZIZ());
    }

    @Override // X.AbstractC21135017gX
    public final String LIZ() {
        return this.LIZ;
    }

    public C21134317gQ(String channelId, String interfaceId, String methodId, BytesContentType preferredContentType) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(methodId, "methodId");
        Intrinsics.checkNotNullParameter(preferredContentType, "preferredContentType");
        this.LIZ = channelId;
        this.LIZIZ = interfaceId;
        this.LIZJ = methodId;
        this.LIZLLL = preferredContentType;
    }
}
