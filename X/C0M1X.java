package X;

import Y.AObjectS151S0100000_13;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.ugc.aweme.FallCardStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M1X, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M1X extends C2RecommendAbsFlow {
    public final C2Scene Q;
    public int R;
    public long S;
    public Boolean T;
    public int U;

    public C0M1X() {
        this(null, null, 15);
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow
    public final int dm1() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow
    public final void em1() {
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow, com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final String getEventType() {
        return this.Q.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow
    public final C1BH6 am1(HashMap<String, Object> map) {
        C1BH6 c1bh6Am1 = super.am1(map);
        c1bh6Am1.D = Integer.valueOf(this.D);
        c1bh6Am1.E = Integer.valueOf(((ArrayList) nl1()).size());
        c1bh6Am1.LIZIZ(map);
        return c1bh6Am1;
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow, com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        Object obj;
        super.ml1(map);
        Boolean bool = null;
        if (map != null) {
            obj = map.get("is_tidy");
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        }
        this.T = bool;
        this.S = System.currentTimeMillis();
    }

    public final void gm1(boolean z) {
        FallCardStruct fallCardStruct;
        HashMap map = new HashMap();
        if (z) {
            map.put("action", "inner_update_success");
            map.put("cost_time", String.valueOf(System.currentTimeMillis() - this.S));
            String str = ProfileManager.VERSION;
            map.put("need_update_count", ProfileManager.VERSION);
            if (!(!((ArrayList) nl1()).isEmpty()) || ((fallCardStruct = ((Aweme) CollectionsKt___CollectionsKt.first((List) nl1())).fallCardStruct) != null && fallCardStruct.isTidy)) {
                str = "0";
            }
            map.put("updated_count", str);
        } else {
            map.put("action", "inner_update_fail");
        }
        C565860M1d c565860M1d = new C565860M1d(null);
        c565860M1d.LIZLLL(map);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_square");
        eventMapBuilderNewBuilder.appendParam(c565860M1d.LJ(null));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("c2feed_common_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2feed.flow.C2RecommendInternalFlow", "com.ss.android.ugc.aweme.c2feed.flow.C2RecommendInternalFlow", "reportTidyMonitor", "(Z)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void yl1(List<Aweme> list, boolean z) {
        this.R++;
        super.yl1(list, z);
    }

    public C0M1X(C1B9D c1b9d, C2Scene c2Scene, int i) {
        C554320Lhr config;
        C2Scene scene = c2Scene;
        C1B9D c1b9d2 = (i & 1) != 0 ? null : c1b9d;
        if ((i & 2) != 0) {
            config = new C554320Lhr(true, true, false, false, 16);
        } else {
            config = null;
        }
        C555760LkB c2Config = (i & 4) != 0 ? new C555760LkB(new C552230LeU(5, true, 12), null, null, false, false, 30) : null;
        scene = (i & 8) != 0 ? C2Scene.HOMEPAGE_SQUARE : scene;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(c2Config, "c2Config");
        Intrinsics.checkNotNullParameter(scene, "scene");
        super(c1b9d2, config, c2Config);
        this.Q = scene;
        this.T = Boolean.FALSE;
        this.U = -1;
        BaseDataFlowViewModel.this.l.observeForever(new AObjectS151S0100000_13(this, 13), false);
        BaseDataFlowViewModel.this.j.observeForever(new C507790Jp0(new ALambdaS897S0100000_13(this, 72)), false);
        BaseDataFlowViewModel.this.i.observeForever(new C507790Jp0(new ALambdaS897S0100000_13(this, 73)), false);
    }
}
