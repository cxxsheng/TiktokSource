package X;

import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18EI, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18EI {
    public final IFeedBottomBtnFactory LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    public C18EI(IFeedBottomBtnFactory factory, String btnName, long j) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        this.LIZ = factory;
        this.LIZIZ = btnName;
        this.LIZJ = j;
    }
}
