package X;

import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.ImageInsCreationInfo;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dsz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071700dsz {
    public final ImageInsCreationInfo LIZ;
    public final C1068860doP LIZIZ;
    public final Aweme LIZJ;
    public final ChainLifecycleOwner LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1071700dsz) {
            return CheckNpe.checkEqual(((C1071700dsz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IPhotosCreationBarController$BindArgs:%s,%s,%s,%s", LIZ());
    }

    public C1071700dsz(ImageInsCreationInfo creationInfo, C1068860doP pageData, Aweme aweme, ChainLifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(creationInfo, "creationInfo");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = creationInfo;
        this.LIZIZ = pageData;
        this.LIZJ = aweme;
        this.LIZLLL = owner;
    }
}
