package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D98, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D98 {
    public static final ArrayList<Double> LJFF = CollectionsKt__CollectionsKt.arrayListOf(Double.valueOf(IMFeedShareGuideBarExperiment.LIZIZ().LJ()));
    public static final ArrayList<Integer> LJI = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(IMFeedShareGuideBarExperiment.LIZIZ().LJII()));
    public final InterfaceC2215908fS LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public boolean LJ;

    public final VideoItemParams LIZ() {
        return this.LIZ.getVideoItemParams();
    }

    public C1D98(InterfaceC2215908fS btnAbility) {
        Intrinsics.checkNotNullParameter(btnAbility, "btnAbility");
        this.LIZ = btnAbility;
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = "";
    }
}
