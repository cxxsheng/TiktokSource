package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.NormalIMAwemeProviderStep;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264491DdU extends NormalIMAwemeProviderStep {
    public final C2264691Ddo LJII;

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.NormalIMAwemeProviderStep
    public final InterfaceC1731670v3S LJIL() {
        return this.LJII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Ddo] */
    public C2264491DdU(C2264501DdV stepContext) {
        super(stepContext);
        Intrinsics.checkNotNullParameter(stepContext, "stepContext");
        this.LJII = new InterfaceC1731670v3S() { // from class: X.1Ddo
            @Override // X.InterfaceC1731670v3S
            public final void onIMLoadNewerResult(C2264421DdN response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.a.getClass();
                C2264491DdU.LJJ(response);
                this.a.LJIJ(new C2264571Ddc(response, LoadStatus.LOAD_OLD));
            }

            @Override // X.InterfaceC1731670v3S
            public final void onIMLoadOlderResult(C2264421DdN response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.a.getClass();
                C2264491DdU.LJJ(response);
                this.a.LJIJ(new C2264571Ddc(response, LoadStatus.LOAD_MORE));
            }

            @Override // X.InterfaceC1731670v3S
            public final void onIMRefreshResult(C2264421DdN response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.a.getClass();
                C2264491DdU.LJJ(response);
                this.a.LJIJ(new C2264571Ddc(response, LoadStatus.REFRESH));
            }

            @Override // X.InterfaceC1731670v3S
            public final void onIMRegisterResult(C2264421DdN response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.a.getClass();
                C2264491DdU.LJJ(response);
                this.a.LJIJ(new C2264571Ddc(response, LoadStatus.INIT));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.NormalIMAwemeProviderStep, X.AbstractC2264551Dda
    public final boolean LJIJJ(C2264571Ddc<Object> stepResult) {
        Intrinsics.checkNotNullParameter(stepResult, "stepResult");
        return this.LJ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.NormalIMAwemeProviderStep, X.AbstractC2264521DdX
    public final void LJIILL(C2264571Ddc<Object> inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        IIMAwemeIdProvider iIMAwemeIdProvider = this.LJ.LIZLLL;
        if (iIMAwemeIdProvider != null) {
            iIMAwemeIdProvider.LJII(LJIJJLI(false));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.NormalIMAwemeProviderStep, X.AbstractC2264521DdX
    public final void LJIILLIIL(C2264571Ddc<Object> inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        IIMAwemeIdProvider iIMAwemeIdProvider = this.LJ.LIZLLL;
        if (iIMAwemeIdProvider != null) {
            iIMAwemeIdProvider.LIZ(LJIJJLI(true));
        }
    }

    public static void LJJ(C2264421DdN c2264421DdN) {
        List<C1731730v3Y> listReversed = CollectionsKt___CollectionsKt.reversed(c2264421DdN.LIZ);
        Intrinsics.checkNotNullParameter(listReversed, "<set-?>");
        c2264421DdN.LIZ = listReversed;
        List<Aweme> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.reversed(c2264421DdN.LIZIZ));
        Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
        c2264421DdN.LIZIZ = mutableList;
        List<C1731730v3Y> listReversed2 = CollectionsKt___CollectionsKt.reversed(c2264421DdN.LIZJ);
        Intrinsics.checkNotNullParameter(listReversed2, "<set-?>");
        c2264421DdN.LIZJ = listReversed2;
        Set<Integer> set = c2264421DdN.LJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf((c2264421DdN.LIZ.size() - 1) - ((Number) it.next()).intValue()));
        }
        Set<Integer> set2 = CollectionsKt___CollectionsKt.toSet(arrayList);
        Intrinsics.checkNotNullParameter(set2, "<set-?>");
        c2264421DdN.LJ = set2;
    }
}
