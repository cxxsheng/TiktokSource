package X;

import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.SwitchFeedStyleEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988630bj0 implements InterfaceC992870bpq {
    public final Fragment LIZ;
    public final InterfaceC973680bKt LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final String LJ;

    @Override // X.InterfaceC992870bpq
    public final String getName() {
        return this.LJ;
    }

    @Override // X.InterfaceC992870bpq
    public void onEvent(InterfaceC978770bT6 event) {
        SwitchFeedStyleEvent.ClickArea clickAreaValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        Object params = event.getParams();
        if (!(params instanceof JSONObject)) {
            params = null;
        }
        JSONObject jSONObject = (JSONObject) params;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("click_area");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String upperCase = strOptString.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            try {
                clickAreaValueOf = SwitchFeedStyleEvent.ClickArea.valueOf(upperCase);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.dia.c2.swi12", "oe", "java/lang/Exception", ProfileManager.VERSION);
                clickAreaValueOf = SwitchFeedStyleEvent.ClickArea.SWITCH;
            }
            SwitchFeedStyleEvent switchFeedStyleEvent = new SwitchFeedStyleEvent(clickAreaValueOf);
            C987930bhs c987930bhs = (C987930bhs) this.LIZJ.getValue();
            if (c987930bhs != null) {
                c987930bhs.al1(switchFeedStyleEvent.LIZIZ, new HashMap<>());
            }
            C983130ba8 c983130ba8 = (C983130ba8) this.LIZLLL.getValue();
            if (c983130ba8 != null) {
                c983130ba8.a.setValue(Unit.INSTANCE);
            }
            NearbyContainerViewModel nearbyContainerViewModelLJII = this.LIZIZ.LJII();
            if (nearbyContainerViewModelLJII != null) {
                nearbyContainerViewModelLJII.switchFeedStyle(switchFeedStyleEvent, null);
            }
        }
    }

    public C988630bj0(C1B2O fragment, InterfaceC973680bKt pageContext) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.LIZ = fragment;
        this.LIZIZ = pageContext;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 280));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 279));
        this.LJ = "nearby_switch_feed_style";
    }
}
