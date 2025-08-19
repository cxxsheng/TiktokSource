package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0YWM, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YWM extends AbstractC1023460cdB<Object, Object> implements C0LMX {
    public final List<Aweme> a;

    @Override // X.C0G80
    public final boolean checkParams(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        return this.a;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Object> getItems() {
        return this.a;
    }

    public C0YWM(CachalotContext cachalotContext) {
        List<Aweme> list;
        Object objLJFF = cachalotContext != null ? cachalotContext.LJFF("current_aweme_list") : null;
        this.a = (!TypeIntrinsics.isMutableList(objLJFF) || (list = (List) objLJFF) == null) ? new ArrayList<>() : list;
    }
}
