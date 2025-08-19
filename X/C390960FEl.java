package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390960FEl implements C0FSH {
    public final String LIZ;
    public final String LIZIZ;

    @Override // X.C0FSH
    public final String getId() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIBlockTitle:%s", this.LIZ);
    }

    public C390960FEl(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIBlockTitle_");
        sb.append(title);
        this.LIZIZ = StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C390960FEl)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C390960FEl) obj).LIZ}, new Object[]{this.LIZ});
    }
}
