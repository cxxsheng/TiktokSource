package X;

import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.FeedStyleSwitchAnimParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999660c0n extends FeedStyleSwitchAnimParams {
    public final int LIZLLL;
    public final int LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C999660c0n(FeedStyleSwitchAnimParams.Action animAction, int i, int i2, String viewName, int i3, int i4) {
        super(animAction, i, i2, viewName);
        Intrinsics.checkNotNullParameter(animAction, "animAction");
        Intrinsics.checkNotNullParameter(viewName, "viewName");
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
