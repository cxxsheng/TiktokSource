package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.familiar.notice.FTDSimpleUser;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D4J, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D4J implements InterfaceC2254121D4l {
    public final Bundle LIZ;
    public final List<FTDSimpleUser> LIZIZ;
    public final C1D3U LIZJ;

    @Override // X.C1D4Z
    public final Bundle LIZ() {
        return this.LIZ;
    }

    @Override // X.C1D4Z
    public final Object LIZIZ() {
        return this.LIZIZ;
    }

    public C1D4J(Bundle mobInfo, List<FTDSimpleUser> showInfo, C1D3U extra) {
        Intrinsics.checkNotNullParameter(mobInfo, "mobInfo");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = mobInfo;
        this.LIZIZ = showInfo;
        this.LIZJ = extra;
    }
}
