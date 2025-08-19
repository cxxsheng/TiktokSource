package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.TopToolsEntranceStruct;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabConfig;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageInfo;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.C2ActivityEntranceData;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog.ClickThroughDialogDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.TabActivityBgStruct;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.fence.NearbyC2SearchStyleConfig;
import java.util.List;
import java.util.Map;

/* renamed from: X.0bKX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973460bKX implements InterfaceC972330bIi {
    public C973600bKl b;
    public HomepageRefreshParams d;
    public NearbyCities.CityBean e;
    public TabActivityBgStruct f;
    public NearbyC2SearchStyleConfig g;
    public List<C2ActivityEntranceData> h;
    public List<? extends NearbyC2CardData> i;
    public List<? extends C983400baZ> j;
    public FeedTabConfig k;
    public Map<Integer, NearbyC2FeedData<NearbyC2CardData>> l;

    /* renamed from: m, reason: collision with root package name */
    public Map<Integer, C973470bKY> f2755m;
    public List<PopupDataStruct> n;
    public Boolean o;
    public List<PopupDataStruct> p;
    public C980970bWe q;
    public List<ClickThroughDialogDataStruct> r;
    public NearbyC2HomepageInfo s;

    /* renamed from: t, reason: collision with root package name */
    public TopToolsEntranceStruct f2756t;
    public Extra u;
    public LogPbBean v;
    public int w;
    public long x;
    public long y;
    public final boolean a = true;
    public boolean c = true;

    @Override // X.InterfaceC972330bIi
    public final boolean isSuc() {
        return this.a;
    }

    @Override // X.InterfaceC972330bIi
    public final void setRefreshEvent(C973600bKl c973600bKl) {
        this.b = c973600bKl;
    }
}
