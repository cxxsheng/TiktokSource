package com.bytedance.android.live.openplatform.impl.minigameaudience.applog;

import O.O;
import X.AbstractC1465370o7w;
import X.C1469540oEf;
import X.C1469570oEi;
import X.C2359291HGy;
import X.C268930AZc;
import X.C276340AlZ;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigameaudience.toolbar.CandyToolbarContextService;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AudienceMiniGameAppLogContextService extends AbstractC1465370o7w {
    public final String a;

    public final HashMap<String, String> LJI() {
        String searchParams;
        LiveSearchLog liveSearchLog;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(LiveSearchLog.class);
        if ((filter instanceof C276340AlZ) && (liveSearchLog = ((C276340AlZ) filter).LIZIZ) != null) {
            searchParams = liveSearchLog.getSearchParams();
        } else {
            searchParams = null;
        }
        if (searchParams != null) {
            try {
                JSONObject jSONObject = new JSONObject(searchParams);
                HashMap<String, String> map = new HashMap<>();
                map.put("search_keyword", jSONObject.optString("search_keyword", ""));
                map.put("search_result_id", jSONObject.optString("search_result_id", ""));
                map.put("search_id", jSONObject.optString("search_id", ""));
                return map;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min39.app1.aud43", "gseapra", "org/json/JSONException", ProfileManager.VERSION);
                String str = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getSearchPrams JSONException:");
                sb.append(e.getMessage());
                C268930AZc.LIZJ(str, StringBuilderCache.release(sb));
            }
        }
        return null;
    }

    public final HashMap<String, String> LJII() {
        String strLJ;
        C1469540oEf c1469540oEf = ((CandyToolbarContextService) getOpenPlatformContext().LIZIZ(CandyToolbarContextService.class)).b;
        HashMap<String, String> map = new HashMap<>();
        if (c1469540oEf != null && (strLJ = c1469540oEf.LJ()) != null) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strLJ).optJSONObject("track");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObjectOptJSONObject.optString(next));
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min39.app1.aud43", "gtaexpra", "org/json/JSONException", ProfileManager.VERSION);
                C268930AZc.LIZJ(this.a, O.C("add taskInfo.extra JSONException:", e.getMessage()));
            }
        }
        return map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceMiniGameAppLogContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = "AudienceMiniGameAppLogContextServic";
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1469570oEi.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 970), 424));
        if (disposableSubscribe != null) {
            autoDispose(disposableSubscribe);
        }
    }

    public final void onEvent(C1469570oEi c1469570oEi) {
        String str = c1469570oEi.LIZ;
        if (Intrinsics.areEqual(str, "show")) {
            LJIIIIZZ("mp_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("location", "room_comment_line")));
        } else {
            if (!Intrinsics.areEqual(str, "click")) {
                return;
            }
            LJIIIIZZ("mp_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("location", "room_comment_line")));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.String r13, java.util.HashMap<java.lang.String, java.lang.String> r14) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.minigameaudience.applog.AudienceMiniGameAppLogContextService.LJIIIIZZ(java.lang.String, java.util.HashMap):void");
    }
}
