package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* renamed from: X.0e3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1078470e3u implements QModel {
    public AbstractC1677870teg a;
    public FamiliarFeed b;
    public Aweme c;
    public Fragment d;
    public Fragment e;
    public String f;
    public String g;
    public FeedParam h;
    public InterfaceC972203kL i;
    public InterfaceC1067450dm8 j;
    public AbstractC1678190tfC k;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final int LIZ() {
        AbstractC1677870teg abstractC1677870teg = this.a;
        if (abstractC1677870teg != null) {
            return abstractC1677870teg.getAdapterPosition();
        }
        return -1;
    }

    public final String LIZIZ() {
        InterfaceC972203kL interfaceC972203kL;
        Object activity;
        InterfaceC972203kL interfaceC972203kL2 = this.i;
        Integer numValueOf = null;
        if ((interfaceC972203kL2 != null && (activity = interfaceC972203kL2.getFragment()) != null) || ((interfaceC972203kL = this.i) != null && (activity = interfaceC972203kL.getActivity()) != null)) {
            numValueOf = Integer.valueOf(activity.hashCode());
        }
        return String.valueOf(numValueOf);
    }

    public C1078470e3u(AbstractC1677870teg abstractC1677870teg, InterfaceC972203kL interfaceC972203kL, InterfaceC1067450dm8 interfaceC1067450dm8, int i) {
        interfaceC972203kL = (i & 256) != 0 ? null : interfaceC972203kL;
        interfaceC1067450dm8 = (i & 512) != 0 ? null : interfaceC1067450dm8;
        this.a = abstractC1677870teg;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = interfaceC972203kL;
        this.j = interfaceC1067450dm8;
        this.k = null;
    }
}
