package X;

import com.bytedance.android.live.api.IImageModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BcO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296130BcO {
    public final String LIZ;
    public final IImageModel LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C296130BcO) {
            return CheckNpe.checkEqual(((C296130BcO) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FansClubBadge:%s,%s", LIZIZ());
    }

    public C296130BcO(IImageModel icon, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.LIZ = title;
        this.LIZIZ = icon;
    }

    public static C296130BcO LIZ(C296130BcO c296130BcO, IImageModel icon) {
        String title = c296130BcO.LIZ;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new C296130BcO(icon, title);
    }
}
