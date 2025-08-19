package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiamondPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0blD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990000blD implements InterfaceC995690buO {
    public final /* synthetic */ NearbyC2DiamondPresenter LIZ;

    @Override // X.InterfaceC995690buO
    public final boolean LIZ(int i) {
        return i == 3;
    }

    public C990000blD(NearbyC2DiamondPresenter nearbyC2DiamondPresenter) {
        this.LIZ = nearbyC2DiamondPresenter;
    }

    @Override // X.InterfaceC995700buP
    public final Map<String, ? extends Object> LIZIZ(int i, String str) {
        if (Intrinsics.areEqual(str, "onSkylightShowChanged")) {
            HashMap map = new HashMap();
            try {
                JSONObject jSONObjectLJJIIJZLJL = this.LIZ.LJJIIJZLJL();
                Iterator<String> itKeys = jSONObjectLJJIIJZLJL.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (jSONObjectLJJIIJZLJL.has(next)) {
                        map.put(next, jSONObjectLJJIIJZLJL.get(next));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.pre.NearbyC2DiamondPresenter$registerProvider$1$1", "pro12", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
            return map;
        }
        return new HashMap();
    }
}
