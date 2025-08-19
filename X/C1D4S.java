package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.familiar.notice.FTDSimpleUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D4S, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D4S implements InterfaceC2254121D4l {
    public final Bundle LIZ;
    public final FTDSimpleUser LIZIZ;
    public final C1D3W LIZJ;

    @Override // X.C1D4Z
    public final Bundle LIZ() {
        return this.LIZ;
    }

    @Override // X.C1D4Z
    public final Object LIZIZ() {
        return this.LIZIZ;
    }

    public C1D4S(Bundle mobInfo, FTDSimpleUser showInfo, C1D3W extra) {
        Intrinsics.checkNotNullParameter(mobInfo, "mobInfo");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = mobInfo;
        this.LIZIZ = showInfo;
        this.LIZJ = extra;
    }
}
