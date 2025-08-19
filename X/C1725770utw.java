package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0utw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725770utw {
    public String LIZ;
    public boolean LIZIZ;
    public List<String> LIZJ;
    public List<PlogElement> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1725770utw)) {
            return false;
        }
        C1725770utw c1725770utw = (C1725770utw) obj;
        return Intrinsics.areEqual(this.LIZ, c1725770utw.LIZ) && this.LIZIZ == c1725770utw.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1725770utw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1725770utw.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<String> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<PlogElement> list2 = this.LIZLLL;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RepositoryResult(text=");
        sb.append(this.LIZ);
        sb.append(", answerFinished=");
        sb.append(this.LIZIZ);
        sb.append(", suggestion=");
        sb.append(this.LIZJ);
        sb.append(", plogElements=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1725770utw() {
        this("", false, null, null);
    }

    public final void LIZ() {
        this.LIZ = "";
        this.LIZIZ = false;
        this.LIZJ = null;
        this.LIZLLL = null;
        ((ArrayList) StreamRepository.LJIIIZ).add(this);
    }

    public C1725770utw(String text, boolean z, List<String> list, List<PlogElement> list2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = z;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}
