package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.CommonDialogContentView;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.FeedCommonDialog;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0btM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995050btM {
    public final InterfaceC995170btY LIZ;
    public String LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    public static String LIZ(Js2NativeEvent js2NativeEvent) {
        String strOptString;
        XReadableMap params = js2NativeEvent.getParams();
        if (params != null) {
            strOptString = XCollectionsKt.optString(params, "nearby_dialog_open_session_id", "");
        } else {
            strOptString = null;
        }
        if (strOptString == null) {
            return "";
        }
        return strOptString;
    }

    public static void LIZIZ(CommonDialogContentView commonDialogContentView, String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (commonDialogContentView != null) {
            final JSONObject jSONObject = new JSONObject();
            try {
                Result.m1866constructorimpl(jSONObject.put("lifecycle", state));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.com16.po.fee17.ev.com167", "pagsta1cha", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            commonDialogContentView.onEvent(new IEvent(jSONObject) { // from class: X.0btN
                public final Object LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "lifeMallDualPageLifecycle";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    this.LIZ = jSONObject;
                }
            });
        }
    }

    public C995050btM(FeedCommonDialog ability, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = ability;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 254));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 255));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 249));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 253));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 247));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 251));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 252));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 248));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 250));
    }
}
