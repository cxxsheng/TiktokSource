package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416620GFd {
    public final Effect LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<String> LIZLLL;
    public final String LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C416620GFd() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C416620GFd)) {
            return false;
        }
        C416620GFd c416620GFd = (C416620GFd) obj;
        return Intrinsics.areEqual(this.LIZ, c416620GFd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c416620GFd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c416620GFd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c416620GFd.LIZLLL) && Intrinsics.areEqual(this.LJ, c416620GFd.LJ);
    }

    public final int hashCode() {
        Effect effect = this.LIZ;
        int iHashCode = (effect == null ? 0 : effect.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectInfo(effect=");
        sb.append(this.LIZ);
        sb.append(", effectId=");
        sb.append(this.LIZIZ);
        sb.append(", aigcType=");
        sb.append(this.LIZJ);
        sb.append(", customizedKeywords=");
        sb.append(this.LIZLLL);
        sb.append(", aigcGenerateResourceType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C416620GFd(Effect effect, String str, String str2, int i) {
        this((i & 1) != 0 ? null : effect, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, null, null);
    }

    public C416620GFd(Effect effect, String str, String str2, List<String> list, String str3) {
        this.LIZ = effect;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = list;
        this.LJ = str3;
    }
}
