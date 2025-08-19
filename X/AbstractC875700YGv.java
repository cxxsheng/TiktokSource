package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC875700YGv extends AbstractC875590YGk {
    public boolean w;

    public abstract void J2(SearchAggregateCommodity searchAggregateCommodity, int i);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC875700YGv(View itemView) {
        super(itemView, null);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.w = true;
    }

    @Override // X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        if (this.w) {
            this.w = false;
        }
        J2(searchAggregateCommodity, i);
    }
}
