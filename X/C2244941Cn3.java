package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Cn3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244941Cn3 {
    public static final /* synthetic */ int LJ = 0;
    public HunterContainerView LIZ;
    public C21638019fT LIZIZ;
    public InterfaceC2244921Cn1 LIZJ;
    public final C2244911Cn0 LIZLLL = new JsEventSubscriber() { // from class: X.1Cn0
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            XDynamic xDynamic;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (Intrinsics.areEqual(jsEvent.getEventName(), "anchor_detail_page_is_scroll_offset_zero")) {
                XReadableMap params = jsEvent.getParams();
                boolean zAsBoolean = false;
                if (params != null && params.hasKey("is_zero")) {
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null && (xDynamic = params2.get("is_zero")) != null) {
                        zAsBoolean = xDynamic.asBoolean();
                    }
                    InterfaceC2244921Cn1 interfaceC2244921Cn1 = this.a.LIZJ;
                    if (interfaceC2244921Cn1 != null) {
                        interfaceC2244921Cn1.LIZ(zAsBoolean);
                    }
                }
            }
        }
    };

    public final void LIZ(Boolean bool, boolean z) {
        Object objCreateFailure;
        String str;
        try {
            JSONObject jSONObject = new JSONObject();
            if (!z) {
                str = "viewDisappeared";
            } else {
                str = "viewAppeared";
                jSONObject.put("isViewFirstAppeared", bool);
            }
            HunterContainerView hunterContainerView = this.LIZ;
            if (hunterContainerView != null) {
                hunterContainerView.LJIIZILJ(str, jSONObject);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.det41.hu.FeedAnchorDetailHunterProxy", "sendPageAppearedDataToHunter", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C20224713y6.LIZ("AnchorHunterPreloadUtil", "sendPageAppearedDataToHunter failure", thM1869exceptionOrNullimpl);
        }
    }
}
