package X;

import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;

/* renamed from: X.0bdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985100bdJ implements C2Model {
    public static final C985100bdJ a = new C985100bdJ();

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final C2FeedPayloads changePayload(C2Model c2Model) {
        return C2Model.DefaultImpls.changePayload(this, c2Model);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
        return C2Model.DefaultImpls.areContentsTheSame(this, c2Model, c2Model2);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
        if (!(c2Model instanceof C985100bdJ) || !(c2Model2 instanceof C985100bdJ) || c2Model != c2Model2) {
            return false;
        }
        return true;
    }
}
