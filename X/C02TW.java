package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02TW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TW extends FlowAwemeSet {
    public Aweme LJ;

    public C02TW() {
        this(0);
    }

    public C02TW(int i) {
        super(0);
        this.LJ = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet, X.C554370Lhw
    public final void LIZLLL(List<Aweme> list) {
        String aid;
        Intrinsics.checkNotNullParameter(list, "list");
        super.LIZLLL(list);
        for (Aweme aweme : list) {
            Aweme aweme2 = this.LJ;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (!TextUtils.equals(aid, aweme.getAid())) {
                aweme.setFromAweme(this.LJ);
            }
        }
    }
}
