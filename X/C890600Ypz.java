package X;

import com.ss.android.ugc.aweme.rank.api.IRankDepend;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ypz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890600Ypz implements IRankDepend<C890590Ypy, double[]> {
    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final double[] LJJIJ() {
        return new double[16];
    }

    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final void LLLIIIL(List<? extends C890590Ypy> items, InterfaceC890540Ypt<C890590Ypy> callback) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final int LLLLLLIL() {
        return IRankDepend.DefaultImpls.getMultiColumnExp(this);
    }

    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final List<C890590Ypy> LJLLLL(int i) {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
