package X;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.discover.helper.ViewPagerSwitchHelper;
import com.ss.android.ugc.aweme.discover.widget.BannerViewPager;
import com.ss.android.ugc.aweme.discover.widget.IndicatorView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.0cLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012690cLo {
    public final ViewStub LIZ;
    public View LIZIZ;
    public BannerViewPager LIZJ;
    public IndicatorView LIZLLL;
    public ViewPagerSwitchHelper LJ;
    public List<C1012850cM4> LJFF = new ArrayList();
    public boolean LJI;
    public final Context LJII;

    public static void LIZ(C1012850cM4 c1012850cM4) {
        String strLIZ = c1012850cM4.LIZ();
        String strLIZIZ = c1012850cM4.LIZIZ();
        HashSet<String> hashSet = C1000810c2e.LIZ;
        if (!hashSet.contains(strLIZ)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("activity_id", strLIZ);
            eventMapBuilderNewBuilder.appendParam("activity_name", strLIZIZ);
            C1002310c54.LIZJ("show_fresh_banner", eventMapBuilderNewBuilder.builder());
            hashSet.add(strLIZ);
        }
    }

    public final void LIZIZ(boolean z) {
        if (this.LJ == null) {
            return;
        }
        if (z && !CollectionUtils.isEmpty(this.LJFF) && this.LJFF.size() > 1 && this.LJI) {
            this.LJ.startAutoSwitch();
        } else {
            this.LJ.stopAutoSwitch();
        }
    }

    public C1012690cLo(ViewStub viewStub, Context context) {
        this.LIZ = viewStub;
        this.LJII = context;
    }
}
