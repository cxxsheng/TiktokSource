package X;

import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829500WZd {
    public final String LIZ;
    public final String LIZIZ;
    public final SmartImageView LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C829500WZd) {
            return CheckNpe.checkEqual(((C829500WZd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileBaseSideBarItemView$ImgLoadConfig:%s,%s,%s,%s", LIZ());
    }

    public C829500WZd(int i, SmartImageView view, String businessId, String imgUrl) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = businessId;
        this.LIZIZ = imgUrl;
        this.LIZJ = view;
        this.LIZLLL = i;
    }
}
