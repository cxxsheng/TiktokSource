package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ozk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1498730ozk {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1498730ozk) {
            return CheckNpe.checkEqual(((C1498730ozk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveHybridLogWithJsb$JsbInfo:%s,%s", LIZ());
    }

    public C1498730ozk(String name, String url) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = name;
        this.LIZIZ = url;
    }
}
