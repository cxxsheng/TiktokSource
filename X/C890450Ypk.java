package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.absettings.SearchParamExtraFixExperiment;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ypk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890450Ypk {
    public static final C890450Ypk LIZ = new C890450Ypk();

    public static void LIZ(SearchResultParam searchResultParam) {
        JSONObject jSONObject;
        String extra;
        if (SearchParamExtraFixExperiment.LIZIZ && searchResultParam != null) {
            SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
            if (searchEnterParam != null && (extra = searchEnterParam.getExtra()) != null && extra.length() != 0) {
                jSONObject = new JSONObject(extra);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.putOpt("enter_method", "search_page");
            jSONObject.putOpt("previous_page", "normal_search");
            jSONObject.put("gid", (Object) null);
            jSONObject.put("hotlist_param", (Object) null);
            jSONObject.put("from_card", (Object) null);
            searchResultParam.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    public final void onSearchCardStatusEvent(String str, C889680YoV event, InterfaceC1170040gRb interfaceC1170040gRb) {
        Unit unit;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(str, "douyin_hotspot_comment_list")) {
            return;
        }
        if (interfaceC1170040gRb == null) {
            unit = null;
        } else {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("aweme_id", event.LIZ);
                jSONObject.put("action", event.LIZIZ);
                jSONObject.put("source", event.LIZJ);
                jSONObject.put(MiPushMessage.KEY_EXTRA, event.LIZLLL);
                interfaceC1170040gRb.sendEvent("searchCardStatusChange", jSONObject);
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.h.sea254", "oseacarstae", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(unit);
    }
}
