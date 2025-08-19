package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter.GrouponDiamondCardPresenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0blB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989980blB implements InterfaceC995690buO {
    public final /* synthetic */ GrouponDiamondCardPresenter LIZ;

    @Override // X.InterfaceC995690buO
    public final boolean LIZ(int i) {
        return i == 3;
    }

    public C989980blB(GrouponDiamondCardPresenter grouponDiamondCardPresenter) {
        this.LIZ = grouponDiamondCardPresenter;
    }

    @Override // X.InterfaceC995700buP
    public final Map<String, ? extends Object> LIZIZ(int i, String str) {
        if (Intrinsics.areEqual(str, "onSkylightShowChanged")) {
            HashMap map = new HashMap();
            try {
                JSONObject jSONObjectLJIJI = this.LIZ.LJIJI();
                Iterator<String> itKeys = jSONObjectLJIJI.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (jSONObjectLJIJI.has(next)) {
                        map.put(next, jSONObjectLJIJI.get(next));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.dia.pre.GrouponDiamondCardPresenter$registerProvider$1$1", "pro12", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
            return map;
        }
        return new HashMap();
    }
}
