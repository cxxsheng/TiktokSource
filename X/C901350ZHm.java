package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901350ZHm<T> {
    public final INetworkModule<T> LIZ;
    public final InterfaceC901450ZHw LIZIZ;
    public final InterfaceC901380ZHp<? super T> LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final List<C0ZHN> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C901350ZHm() {
        this((INetworkModule) null, (InterfaceC901450ZHw) (0 == true ? 1 : 0), (C0ZHQ) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C901350ZHm)) {
            return false;
        }
        C901350ZHm c901350ZHm = (C901350ZHm) obj;
        return Intrinsics.areEqual(this.LIZ, c901350ZHm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c901350ZHm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c901350ZHm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c901350ZHm.LIZLLL) && Intrinsics.areEqual(this.LJ, c901350ZHm.LJ) && Intrinsics.areEqual(this.LJFF, c901350ZHm.LJFF);
    }

    public final int hashCode() {
        INetworkModule<T> iNetworkModule = this.LIZ;
        int iHashCode = (iNetworkModule == null ? 0 : iNetworkModule.hashCode()) * 31;
        InterfaceC901450ZHw interfaceC901450ZHw = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC901450ZHw == null ? 0 : interfaceC901450ZHw.hashCode())) * 31;
        InterfaceC901380ZHp<? super T> interfaceC901380ZHp = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (interfaceC901380ZHp == null ? 0 : interfaceC901380ZHp.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        List<C0ZHN> list = this.LJFF;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BusinessConfig(networkModule=");
        sb.append(this.LIZ);
        sb.append(", statusViewModule=");
        sb.append(this.LIZIZ);
        sb.append(", feedViewModule=");
        sb.append(this.LIZJ);
        sb.append(", btmPageId=");
        sb.append(this.LIZLLL);
        sb.append(", identifier=");
        sb.append(this.LJ);
        sb.append(", registerModules=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C901350ZHm(INetworkModule<T> iNetworkModule, InterfaceC901450ZHw interfaceC901450ZHw, InterfaceC901380ZHp<? super T> interfaceC901380ZHp, String str, String identifier, List<? extends C0ZHN> list) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.LIZ = iNetworkModule;
        this.LIZIZ = interfaceC901450ZHw;
        this.LIZJ = interfaceC901380ZHp;
        this.LIZLLL = str;
        this.LJ = identifier;
        this.LJFF = list;
    }

    public /* synthetic */ C901350ZHm(INetworkModule iNetworkModule, InterfaceC901450ZHw interfaceC901450ZHw, C0ZHQ c0zhq, String str, String str2, int i) {
        this((i & 1) != 0 ? null : iNetworkModule, (i & 2) != 0 ? null : interfaceC901450ZHw, (i & 4) != 0 ? null : c0zhq, (i & 8) != 0 ? null : str, (i & 16) != 0 ? "key_container_search_live" : str2, (List<? extends C0ZHN>) null);
    }
}
