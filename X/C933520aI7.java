package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RequestSourceType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aI7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933520aI7 extends AbstractC933410aHw {
    public final RefreshMethod LIZ;
    public final RefreshType LIZIZ;
    public final String LIZJ;
    public Bundle LIZLLL;
    public RequestSourceType LJ;

    public C933520aI7(RefreshMethod refreshMethod, RefreshType refreshType, String str, Bundle bundle, RequestSourceType requestSourceType) {
        Intrinsics.checkNotNullParameter(refreshMethod, "refreshMethod");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        Intrinsics.checkNotNullParameter(requestSourceType, "requestSourceType");
        this.LIZ = refreshMethod;
        this.LIZIZ = refreshType;
        this.LIZJ = str;
        this.LIZLLL = bundle;
        this.LJ = requestSourceType;
    }

    public /* synthetic */ C933520aI7(RefreshMethod refreshMethod, RefreshType refreshType, String str, Bundle bundle, RequestSourceType requestSourceType, int i) {
        this(refreshMethod, (i & 2) != 0 ? RefreshType.FULL : refreshType, (i & 4) != 0 ? null : str, (i & 8) == 0 ? bundle : null, (i & 16) != 0 ? RequestSourceType.DEFAULT : requestSourceType);
    }
}
