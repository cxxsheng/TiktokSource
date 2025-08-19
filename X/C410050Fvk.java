package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410050Fvk extends AbstractC1023460cdB<Aweme, List<? extends Aweme>> {
    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<Aweme> mutableList;
        List list = (List) this.mData;
        if (list == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        this.mData = list;
    }
}
