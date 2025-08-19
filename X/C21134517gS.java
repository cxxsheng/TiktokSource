package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17gS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21134517gS extends AbstractC21135017gX {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21134517gS) {
            return CheckNpe.checkEqual(((C21134517gS) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Operation$CloseChannel:%s,%s,%s", LIZIZ());
    }

    @Override // X.AbstractC21135017gX
    public final String LIZ() {
        return this.LIZ;
    }

    public C21134517gS(String channelId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        this.LIZ = channelId;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }

    public /* synthetic */ C21134517gS(String str, boolean z, boolean z2, int i) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
    }
}
