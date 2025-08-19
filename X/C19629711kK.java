package X;

import com.bytedance.android.gamecp.base.gamedetail.ItemViewLayoutStyle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11kK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19629711kK {
    public final ItemViewLayoutStyle LIZ;

    public C19629711kK() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DetailItemLayoutStyle:%s", this.LIZ);
    }

    public /* synthetic */ C19629711kK(int i) {
        this(ItemViewLayoutStyle.Normal);
    }

    public C19629711kK(ItemViewLayoutStyle layoutStyle) {
        Intrinsics.checkNotNullParameter(layoutStyle, "layoutStyle");
        this.LIZ = layoutStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19629711kK)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19629711kK) obj).LIZ}, new Object[]{this.LIZ});
    }
}
