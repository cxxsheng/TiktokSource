package X;

import O.O;
import Y.AObjectS23S1000000_12;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: X.1DZA, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DZA {
    public final PostTabFragment2 LIZ;
    public final WeakReference<PostTabFragment2> LIZIZ;
    public final C1DZC LIZJ = new C1DZC(this);

    public final PostTabFragment2 LIZ() {
        PostTabFragment2 postTabFragment2 = this.LIZ;
        if (postTabFragment2 == null) {
            return this.LIZIZ.get();
        }
        return postTabFragment2;
    }

    public C1DZA(PostTabFragment2 postTabFragment2) {
        if (C083700Cy.LIZ) {
            this.LIZIZ = new WeakReference<>(postTabFragment2);
        } else {
            this.LIZ = postTabFragment2;
        }
    }

    public final boolean LIZIZ(List<Aweme> list) {
        PostTabFragment2 postTabFragment2LIZ;
        PostAwemeAdapter awemeAdapter;
        PostTabFragment2 postTabFragment2LIZ2 = LIZ();
        boolean z = false;
        if (postTabFragment2LIZ2 == null) {
            C1DZ7.LIZIZ("onLoadNewData, fragment null");
            return false;
        }
        if (list == null || CollectionUtils.isEmpty(list) || (postTabFragment2LIZ = LIZ()) == null || !postTabFragment2LIZ.g) {
            return false;
        }
        try {
            boolean z2 = false;
            for (Aweme aweme : list) {
                try {
                    if (aweme != null && aweme.isLiveReplay()) {
                        String strValueOf = String.valueOf(aweme.getLiveId());
                        C2262321DZz c2262321DZz = postTabFragment2LIZ2.E;
                        if (c2262321DZz != null && (awemeAdapter = c2262321DZz.getAwemeAdapter()) != null && awemeAdapter.c(strValueOf, false)) {
                            new StringBuilder();
                            C1DZ7.LIZIZ(O.C("remove liveId ", strValueOf, " after load new post data"));
                            z2 = true;
                            ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin").then(new AObjectS23S1000000_12(strValueOf, 1));
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    z = z2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ui.pos19", "oloned", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                    return z;
                }
            }
            return z2;
        } catch (Exception e2) {
            e = e2;
        }
    }
}
