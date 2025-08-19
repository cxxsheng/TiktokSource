package X;

import android.text.SpannableString;
import com.bytedance.live.richcontent.ResourceInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592980rRl {
    public final SpannableString LIZ;
    public final boolean LIZIZ;
    public final C1589190rLe LIZJ;
    public final Map<InterfaceC1589480rM7, C961290b0u> LIZLLL;
    public final List<ResourceInfo> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1592980rRl) {
            return CheckNpe.checkEqual(((C1592980rRl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SpanRendResult:%s,%s,%s,%s,%s", LIZ());
    }

    public C1592980rRl(SpannableString spannable, boolean z, C1589190rLe originRichContent, Map<InterfaceC1589480rM7, C961290b0u> map, List<ResourceInfo> list) {
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        Intrinsics.checkNotNullParameter(originRichContent, "originRichContent");
        this.LIZ = spannable;
        this.LIZIZ = z;
        this.LIZJ = originRichContent;
        this.LIZLLL = map;
        this.LJ = list;
    }
}
