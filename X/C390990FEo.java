package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390990FEo implements C0FSH {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C390990FEo) {
            return CheckNpe.checkEqual(((C390990FEo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIDisabledHeader:%s,%s", LIZ());
    }

    @Override // X.C0FSH
    public final String getId() {
        return this.LIZJ;
    }

    public C390990FEo(String title, String subTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        this.LIZ = title;
        this.LIZIZ = subTitle;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIDisabledHeader_");
        sb.append(title);
        this.LIZJ = StringBuilderCache.release(sb);
    }
}
