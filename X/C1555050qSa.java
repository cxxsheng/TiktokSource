package X;

import X.InterfaceC1546450qEi;
import android.net.Uri;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0qSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555050qSa<T extends InterfaceC1546450qEi> {
    public final KClass<T> LIZ;
    public final Function3<Uri, C1546360qEZ, Map<String, String>, T> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1555050qSa) {
            return CheckNpe.checkEqual(((C1555050qSa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SessionApi:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1555050qSa(KClass<T> iApi, Function3<? super Uri, ? super C1546360qEZ, ? super Map<String, String>, ? extends T> provider) {
        Intrinsics.checkNotNullParameter(iApi, "iApi");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = iApi;
        this.LIZIZ = provider;
    }
}
