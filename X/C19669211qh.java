package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19669211qh implements InterfaceC673990QPa {
    public final C19663111pi LIZ;
    public final DetailPageViewItemProps LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19669211qh) {
            return CheckNpe.checkEqual(((C19669211qh) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudienceGameDetailPageProps:%s,%s", LIZJ());
    }

    public C19669211qh(C19663111pi loading, DetailPageViewItemProps props) {
        Intrinsics.checkNotNullParameter(loading, "loading");
        Intrinsics.checkNotNullParameter(props, "props");
        this.LIZ = loading;
        this.LIZIZ = props;
    }
}
