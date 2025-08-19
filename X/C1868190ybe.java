package X;

import com.bytedance.ies.ugc.aweme.script.core.method.DefaultScriptMethodContext;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext;
import com.bytedance.ies.ugc.aweme.script.core.method.NativeScriptMethodContext;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868190ybe {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C1868210ybg LIZ;
    public final IScriptMethodContext LIZIZ;
    public final NativeScriptMethodContext LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1868190ybe) {
            return CheckNpe.checkEqual(((C1868190ybe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TempoLoadMethodConfig:%s,%s,%s", LIZ());
    }

    public C1868190ybe(C1868210ybg hostInfo, DefaultScriptMethodContext scriptMethodContext, NativeScriptMethodContext nativeScriptMethodContext) {
        Intrinsics.checkNotNullParameter(hostInfo, "hostInfo");
        Intrinsics.checkNotNullParameter(scriptMethodContext, "scriptMethodContext");
        Intrinsics.checkNotNullParameter(nativeScriptMethodContext, "nativeScriptMethodContext");
        this.LIZ = hostInfo;
        this.LIZIZ = scriptMethodContext;
        this.LIZJ = nativeScriptMethodContext;
    }
}
