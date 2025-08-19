package X;

import com.ss.android.ugc.aweme.hybrid.monitor.utils.FetcherType;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12o0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19907312o0 {
    public static final List<C19907012nx> LIZ;
    public static final List<C19907012nx> LIZIZ;
    public static final List<C19907012nx> LIZJ;
    public static final C19907112ny LIZLLL;
    public static final C19907112ny LJ;
    public static final C19907112ny LJFF;

    static {
        List<C19907012nx> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C19907012nx("PageStartTime", "StartLoadTime", "rn_load_interval"), new C19907012nx("StartLoadTime", "FirstDrawTime", "first_draw_interval"), new C19907012nx("FirstDrawTime", "FirstScreenTime", "first_screen_interval"), new C19907012nx("FirstDrawTime", "PageFinishTime", "page_finish_interval"));
        LIZ = listMutableListOf;
        List<C19907012nx> listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(new C19907012nx("redirectStart", "redirectEnd", "redirect_interval"), new C19907012nx("fetchStart", "domainLookupStart", "app_cache_interval"), new C19907012nx("domainLookupStart", "domainLookupEnd", "dns_interval"), new C19907012nx("connectStart", "connectEnd", "tcp_interval"), new C19907012nx("requestStart", "responseStart", "request_interval"), new C19907012nx("responseStart", "responseEnd", "response_interval"), new C19907012nx("domLoading", "domInteractive", "dom_load_interval"), new C19907012nx("domContentLoadedEventStart", "domContentLoadedEventEnd", "dom_content_loaded_interval"), new C19907012nx("domContentLoadedEventEnd", "domComplete", "dom_complete_interval"));
        LIZIZ = listMutableListOf2;
        List<C19907012nx> listMutableListOf3 = CollectionsKt__CollectionsKt.mutableListOf(new C19907012nx("redirectStart", "redirectEnd", "redirect_interval"), new C19907012nx("fetchStart", "domainLookupStart", "app_cache_interval"), new C19907012nx("domainLookupStart", "domainLookupEnd", "dns_interval"), new C19907012nx("connectStart", "connectEnd", "tcp_interval"), new C19907012nx("requestStart", "responseStart", "request_interval"), new C19907012nx("responseStart", "responseEnd", "response_interval"));
        LIZJ = listMutableListOf3;
        LIZLLL = new C19907112ny(listMutableListOf);
        LJ = new C19907112ny(listMutableListOf2);
        LJFF = new C19907112ny(listMutableListOf3);
    }

    public static C19907112ny LIZ(FetcherType fetcherType) {
        int i = C775230UMk.LIZ[fetcherType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return LJFF;
                }
                throw new NoWhenBranchMatchedException();
            }
            return LJ;
        }
        return LIZLLL;
    }

    public static JSONObject LIZIZ(String curTrigger, JSONObject metrics, FetcherType type) throws JSONException {
        C19906912nw c19906912nwLIZ;
        Intrinsics.checkNotNullParameter(curTrigger, "curTrigger");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(type, "type");
        C19907112ny c19907112nyLIZ = LIZ(type);
        if (c19907112nyLIZ != null && (c19906912nwLIZ = c19907112nyLIZ.LIZ(curTrigger, metrics)) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(c19906912nwLIZ.LIZ, c19906912nwLIZ.LIZIZ);
            return jSONObject;
        }
        return null;
    }
}
