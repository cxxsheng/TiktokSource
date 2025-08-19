package X;

import com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebNativeComponentPluginManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bB0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967550bB0 {
    public final int LIZ;
    public final WeakReference<BdpTTWebNativeComponentPluginManager> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C967550bB0) {
            return CheckNpe.checkEqual(((C967550bB0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BdpTTWebNativeComponentPluginManager$Companion$PluginEntry:%s,%s", LIZ());
    }

    public C967550bB0(int i, WeakReference<BdpTTWebNativeComponentPluginManager> weakManager) {
        Intrinsics.checkNotNullParameter(weakManager, "weakManager");
        this.LIZ = i;
        this.LIZIZ = weakManager;
    }
}
