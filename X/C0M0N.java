package X;

import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M0N, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0M0N extends DetailFeedQPresenter<DetailFeedParam> {
    public boolean a;

    public final boolean T() {
        C0M0O c0m0o;
        Integer numValueOf;
        if (this.a) {
            return false;
        }
        this.a = true;
        List<Aweme> data = getDetailFeedContext().dataContext().currentData().getData();
        if (data == null) {
            return false;
        }
        InterfaceC1659530tB6 feedContextNullable = getDetailFeedContext().getFeedContextNullable();
        if ((feedContextNullable instanceof C0M0O) && (c0m0o = (C0M0O) feedContextNullable) != null && (numValueOf = Integer.valueOf(c0m0o.LJJJJZI(data))) != null && (numValueOf.intValue() == -1 || numValueOf.intValue() == 0)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0M0N(IDetailFeedContext<DetailFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }
}
