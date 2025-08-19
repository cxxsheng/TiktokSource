package X;

import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cyq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252251Cyq implements TeenModeStatusListener {
    public final InterfaceC2252341Cyz a;

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenModeStatusListenerProxyKt$unwrap$Internal:%s", this.a);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
    public final void onReceiveServerStatus(boolean z) {
        this.a.onReceiveServerStatus(z);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
    public final void onTeenModeStatusChange(boolean z) {
        this.a.onTeenModeStatusChange(z);
    }

    public C2252251Cyq(InterfaceC2252341Cyz real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2252251Cyq)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2252251Cyq) obj).a}, new Object[]{this.a});
    }
}
