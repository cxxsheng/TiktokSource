package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiPageStateV2;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.PageSwitchAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hK8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203850hK8 {
    public final PageSwitchAction LIZ;
    public final AiPageStateV2 LIZIZ;
    public final C1203820hK5 LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1203850hK8)) {
            return false;
        }
        C1203850hK8 c1203850hK8 = (C1203850hK8) obj;
        return this.LIZ == c1203850hK8.LIZ && this.LIZIZ == c1203850hK8.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1203850hK8.LIZJ) && this.LIZLLL == c1203850hK8.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        AiPageStateV2 aiPageStateV2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aiPageStateV2 == null ? 0 : aiPageStateV2.hashCode())) * 31;
        C1203820hK5 c1203820hK5 = this.LIZJ;
        return ((iHashCode2 + (c1203820hK5 != null ? c1203820hK5.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageSwitchConfig(action=");
        sb.append(this.LIZ);
        sb.append(", pageState=");
        sb.append(this.LIZIZ);
        sb.append(", conversationParams=");
        sb.append(this.LIZJ);
        sb.append(", drawerOnly=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1203850hK8(PageSwitchAction action, AiPageStateV2 aiPageStateV2, C1203820hK5 c1203820hK5, boolean z, int i) {
        aiPageStateV2 = (i & 2) != 0 ? null : aiPageStateV2;
        c1203820hK5 = (i & 4) != 0 ? null : c1203820hK5;
        z = (i & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
        this.LIZIZ = aiPageStateV2;
        this.LIZJ = c1203820hK5;
        this.LIZLLL = z;
    }
}
