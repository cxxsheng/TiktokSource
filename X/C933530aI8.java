package X;

import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RequestSourceType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aI8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933530aI8 implements InterfaceC933540aI9 {
    public final C933170aHY LIZ;
    public final RefreshType LIZIZ;
    public final RequestSourceType LIZJ;

    public /* synthetic */ C933530aI8(C933170aHY c933170aHY, RefreshType refreshType) {
        this(c933170aHY, refreshType, RequestSourceType.BOTH);
    }

    public C933530aI8(C933170aHY changeData, RefreshType refreshType, RequestSourceType requestSourceType) {
        Intrinsics.checkNotNullParameter(changeData, "changeData");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        Intrinsics.checkNotNullParameter(requestSourceType, "requestSourceType");
        this.LIZ = changeData;
        this.LIZIZ = refreshType;
        this.LIZJ = requestSourceType;
    }
}
