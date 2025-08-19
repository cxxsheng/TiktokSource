package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390970FEm implements C0FSH {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C390970FEm) {
            return CheckNpe.checkEqual(((C390970FEm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AISettingItem:%s,%s,%s", LIZ());
    }

    @Override // X.C0FSH
    public final String getId() {
        return this.LIZLLL;
    }

    public C390970FEm(String title, String tips, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tips, "tips");
        this.LIZ = title;
        this.LIZIZ = tips;
        this.LIZJ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AISettingItem_");
        sb.append(title);
        this.LIZLLL = StringBuilderCache.release(sb);
    }
}
