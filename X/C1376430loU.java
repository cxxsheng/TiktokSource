package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.aienhance.model.AIEnhanceApplyResourceModel;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0loU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376430loU {
    public final List<String> LIZ;
    public final HashMap<String, Object> LIZIZ;
    public final InterfaceC768840Tz5<AIEnhanceApplyResourceModel> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1376430loU)) {
            return false;
        }
        C1376430loU c1376430loU = (C1376430loU) obj;
        return Intrinsics.areEqual(this.LIZ, c1376430loU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1376430loU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1376430loU.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        InterfaceC768840Tz5<AIEnhanceApplyResourceModel> interfaceC768840Tz5 = this.LIZJ;
        return iHashCode + (interfaceC768840Tz5 == null ? 0 : interfaceC768840Tz5.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnhanceEffectInput(effectIds=");
        sb.append(this.LIZ);
        sb.append(", perfInfo=");
        sb.append(this.LIZIZ);
        sb.append(", listener=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1376430loU(List<String> effectIds, HashMap<String, Object> perfInfo, InterfaceC768840Tz5<AIEnhanceApplyResourceModel> interfaceC768840Tz5) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        this.LIZ = effectIds;
        this.LIZIZ = perfInfo;
        this.LIZJ = interfaceC768840Tz5;
    }
}
