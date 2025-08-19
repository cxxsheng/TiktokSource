package X;

import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionCommon;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330581G4n extends AbstractC2330601G4p {
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final List<ShootPositionCommon.ShootPosition> LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2330581G4n(boolean z, boolean z2, boolean z3, List<ShootPositionCommon.ShootPosition> data) {
        super(z);
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = data;
    }
}
