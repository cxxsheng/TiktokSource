package X;

import com.bytedance.platform.aio.channel.js.model.BytesContentType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17gR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21134417gR extends AbstractC21134717gU {
    public final String LIZ;
    public final C958660awf LIZIZ;
    public final BytesContentType LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21134417gR) {
            return CheckNpe.checkEqual(((C21134417gR) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Operation$WriteChannel$Error:%s,%s,%s", LIZIZ());
    }

    @Override // X.AbstractC21135017gX
    public final String LIZ() {
        return this.LIZ;
    }

    public C21134417gR(String channelId, C958660awf error, BytesContentType contentType) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.LIZ = channelId;
        this.LIZIZ = error;
        this.LIZJ = contentType;
    }
}
