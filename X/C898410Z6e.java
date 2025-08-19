package X;

import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.NodeEditTransaction;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898410Z6e implements NodeEditTransaction {
    public static final C898410Z6e LIZ = new C898410Z6e();

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final NodeEditTransaction LIZ() {
        return this;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean LIZIZ(FeedStructModel e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean LIZJ(FeedStructModel e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean LIZLLL(List<FeedStructModel> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        return false;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean LJ(FeedStructModel e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean commit() {
        return false;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final NodeEditTransaction doNotNotify() {
        return this;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final FeedStructModel getAnchor() {
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean remove() {
        return false;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean reorder() {
        return false;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean update() {
        return false;
    }
}
