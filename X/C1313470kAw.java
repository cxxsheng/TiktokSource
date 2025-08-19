package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313470kAw implements C2Model {
    public final Aweme a;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final C2FeedPayloads changePayload(C2Model c2Model) {
        return C2Model.DefaultImpls.changePayload(this, c2Model);
    }

    public C1313470kAw(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
        return C2Model.DefaultImpls.areContentsTheSame(this, c2Model, c2Model2);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
        C1313470kAw c1313470kAw;
        C1313470kAw c1313470kAw2;
        String aid;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        String aid2 = null;
        if (c2Model instanceof C1313470kAw) {
            c1313470kAw = (C1313470kAw) c2Model;
        } else {
            c1313470kAw = null;
        }
        if (c2Model2 instanceof C1313470kAw) {
            c1313470kAw2 = (C1313470kAw) c2Model2;
        } else {
            c1313470kAw2 = null;
        }
        if (c1313470kAw != null && (aweme3 = c1313470kAw.a) != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        if (c1313470kAw2 != null && (aweme2 = c1313470kAw2.a) != null) {
            aid2 = aweme2.getAid();
        }
        if (Intrinsics.areEqual(aid, aid2) && c1313470kAw != null && (aweme = c1313470kAw.a) != null && aweme.getAid() != null) {
            return true;
        }
        return false;
    }
}
