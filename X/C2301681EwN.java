package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.DownloadABTest;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301681EwN {
    public final Effect LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;
    public DownloadABTest LIZLLL;
    public InterfaceExecutorC20350214dF LJ;
    public final C2316831Ffi LJFF;

    public C2301681EwN() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301681EwN)) {
            return false;
        }
        C2301681EwN c2301681EwN = (C2301681EwN) obj;
        return Intrinsics.areEqual(this.LIZ, c2301681EwN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2301681EwN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2301681EwN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2301681EwN.LIZLLL) && Intrinsics.areEqual(this.LJ, c2301681EwN.LJ) && Intrinsics.areEqual(this.LJFF, c2301681EwN.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        DownloadABTest downloadABTest = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (downloadABTest == null ? 0 : downloadABTest.hashCode())) * 31;
        InterfaceExecutorC20350214dF interfaceExecutorC20350214dF = this.LJ;
        return ((iHashCode4 + (interfaceExecutorC20350214dF != null ? interfaceExecutorC20350214dF.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectFetcherArguments(effect=");
        sb.append(this.LIZ);
        sb.append(", downloadUrl=");
        sb.append(this.LIZIZ);
        sb.append(", effectDir=");
        sb.append((Object) this.LIZJ);
        sb.append(", ab=");
        sb.append(this.LIZLLL);
        sb.append(", executor=");
        sb.append(this.LJ);
        sb.append(", taskConfig=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2301681EwN(Effect effect, List list, String str, C2316831Ffi taskConfig) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        this.LIZ = effect;
        this.LIZIZ = list;
        this.LIZJ = str;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = taskConfig;
    }
}
