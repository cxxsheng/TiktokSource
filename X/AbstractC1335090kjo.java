package X;

import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kjo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1335090kjo<T> extends AbstractC1077990e38<T> implements InterfaceC1068150dnG {
    public final ChainLifecycleOwner f;
    public final TrendsDetailActivityPageData g;

    @Override // X.InterfaceC1068150dnG
    public final ChainLifecycleOwner getOwner() {
        return this.f;
    }

    public AbstractC1335090kjo(TrendsDetailBaseViewHolder owner, TrendsDetailActivityPageData pageData) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        this.f = owner;
        this.g = pageData;
    }
}
