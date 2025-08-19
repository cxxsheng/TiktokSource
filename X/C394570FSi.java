package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.EnterAiDoubleListPageParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FSi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394570FSi implements C0FSH {
    public final EnterAiDoubleListPageParams LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C394570FSi) {
            return CheckNpe.checkEqual(((C394570FSi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIDoubleAddItem:%s,%s,%s,%s,%s", LIZ());
    }

    @Override // X.C0FSH
    public final String getId() {
        return this.LJFF;
    }

    public C394570FSi(EnterAiDoubleListPageParams enterParam, String title, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = enterParam;
        this.LIZIZ = title;
        this.LIZJ = z;
        this.LIZLLL = true;
        this.LJ = z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIDoubleAddItem_");
        sb.append(title);
        this.LJFF = StringBuilderCache.release(sb);
    }
}
