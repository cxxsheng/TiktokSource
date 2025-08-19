package X;

import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aIJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933640aIJ implements InterfaceC933540aI9 {
    public final C932920aH9 LIZ;
    public final RefreshMethod LIZIZ;
    public final RefreshType LIZJ;

    public C933640aIJ(C932920aH9 newData, RefreshMethod refreshMethod) {
        RefreshType refreshType = RefreshType.LOCAL_UPDATE;
        Intrinsics.checkNotNullParameter(newData, "newData");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        this.LIZ = newData;
        this.LIZIZ = refreshMethod;
        this.LIZJ = refreshType;
    }
}
