package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q4a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668530Q4a {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C668530Q4a) {
            return CheckNpe.checkEqual(((C668530Q4a) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TalkRoomSoundEvent:%s,%s,%s", LIZ());
    }

    public C668530Q4a(String id, String url, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = id;
        this.LIZIZ = url;
        this.LIZJ = z;
    }
}
