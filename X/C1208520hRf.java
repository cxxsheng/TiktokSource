package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208520hRf {
    public final AiCardClientDataHolder LIZ;
    public final InterfaceC1208200hR9 LIZIZ;
    public final InterfaceC1208960hSN LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1208520hRf)) {
            return false;
        }
        C1208520hRf c1208520hRf = (C1208520hRf) obj;
        return Intrinsics.areEqual(this.LIZ, c1208520hRf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1208520hRf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1208520hRf.LIZJ);
    }

    public final int hashCode() {
        AiCardClientDataHolder aiCardClientDataHolder = this.LIZ;
        int iHashCode = (aiCardClientDataHolder == null ? 0 : aiCardClientDataHolder.hashCode()) * 31;
        InterfaceC1208200hR9 interfaceC1208200hR9 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC1208200hR9 == null ? 0 : interfaceC1208200hR9.hashCode())) * 31;
        InterfaceC1208960hSN interfaceC1208960hSN = this.LIZJ;
        return iHashCode2 + (interfaceC1208960hSN != null ? interfaceC1208960hSN.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiSwitcherComponentModel(dataHolder=");
        sb.append(this.LIZ);
        sb.append(", operationHandler=");
        sb.append(this.LIZIZ);
        sb.append(", switcherConfigDataProvider=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1208520hRf(AiCardClientDataHolder aiCardClientDataHolder, InterfaceC1208200hR9 interfaceC1208200hR9, C1208510hRe c1208510hRe) {
        this.LIZ = aiCardClientDataHolder;
        this.LIZIZ = interfaceC1208200hR9;
        this.LIZJ = c1208510hRe;
    }
}
