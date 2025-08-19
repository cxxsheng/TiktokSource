package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.android.shopping.api.preconnect.IPreConnectModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415630GBi implements InterfaceC415590GBe {
    public final Lifecycle LIZ;
    public final String LIZIZ;
    public final IPreConnectModel.LaunchType LIZJ;
    public final InterfaceC415580GBd LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C415630GBi)) {
            return false;
        }
        C415630GBi c415630GBi = (C415630GBi) obj;
        return Intrinsics.areEqual(this.LIZ, c415630GBi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c415630GBi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c415630GBi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c415630GBi.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        InterfaceC415580GBd interfaceC415580GBd = this.LIZLLL;
        return iHashCode + (interfaceC415580GBd == null ? 0 : interfaceC415580GBd.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreConnectDataLifeModel(owner=");
        sb.append(this.LIZ);
        sb.append(", host=");
        sb.append(this.LIZIZ);
        sb.append(", launch=");
        sb.append(this.LIZJ);
        sb.append(", controller=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC415570GBc
    public final IPreConnectModel.LaunchType LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC415570GBc
    public final String getHost() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC415590GBe
    public final Lifecycle getOwner() {
        return this.LIZ;
    }

    public C415630GBi(Lifecycle owner, String host, IPreConnectModel.LaunchType launch, InterfaceC415580GBd interfaceC415580GBd) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(launch, "launch");
        this.LIZ = owner;
        this.LIZIZ = host;
        this.LIZJ = launch;
        this.LIZLLL = interfaceC415580GBd;
    }
}
