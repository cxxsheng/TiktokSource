package X;

import com.ss.android.ugc.aweme.story.api.model.LogPbBean;
import com.ss.android.ugc.aweme.story.metrics.base.BaseMetricsEvent;

/* renamed from: X.0kRK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323630kRK extends BaseMetricsEvent {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public LogPbBean LJFF;

    public C1323630kRK() {
        super("download");
    }

    @Override // com.ss.android.ugc.aweme.story.metrics.base.BaseMetricsEvent
    public final void buildParams() {
        String str = this.LIZ;
        C411701c8 c411701c8 = InterfaceC411801c9.LIZ;
        appendParam("download_type", str, c411701c8);
        appendParam("author_id", this.LIZIZ, c411701c8);
        appendParam("group_id", this.LIZJ, c411701c8);
        appendParam("download_method", this.LIZLLL, c411701c8);
        appendParam("enter_from", this.LJ, c411701c8);
        appendLogPbParam(this.LJFF);
    }
}
