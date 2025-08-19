package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.FeedAdHybridDataPreloadServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.0q9E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1543050q9E extends AbstractC1516890pT2 {
    public final C1543060q9F LIZ;

    public AbstractC1543050q9E(C1543060q9F session) throws JSONException {
        String str;
        IAppLogDepend iAppLogDepend;
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZ = session;
        Uri uri = Uri.parse(session.LIZJ);
        if (uri.isHierarchical()) {
            String scheme = uri.getScheme();
            if (scheme != null && scheme.length() > 0) {
                put("scheme", scheme);
            }
            String host = uri.getHost();
            if (host != null && host.length() > 0) {
                put("host", host);
            }
            String queryParameter = uri.getQueryParameter("channel");
            if (queryParameter != null && queryParameter.length() > 0) {
                put("channel", queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("bundle");
            if (queryParameter2 != null && queryParameter2.length() > 0) {
                put("bundle", queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter("fallback_url");
            if (queryParameter3 != null && queryParameter3.length() > 0) {
                put("fallback_url", queryParameter3);
            }
            put("is_self_site", ArraysKt___ArraysKt.contains(new String[]{"lynxview", "www.chengzijianzhan.com", "popup.oceanengine.com", "h5.oceanengine.com", "h5.toutiao.com", "chuangyi.toutiao.com", "i.snssdk.com", "clue.jinritemai.com"}, uri.getHost()) ? 1 : 0);
        }
        put("adid", session.LIZIZ);
        String str2 = session.LIZJ;
        if (str2.length() > 0) {
            put("origin_url", str2);
        }
        String str3 = (String) CollectionsKt___CollectionsKt.lastOrNull((List) session.LJIJI);
        str3 = str3 == null ? "init" : str3;
        if (str3.length() > 0) {
            put("curr_state", str3);
        }
        String str4 = session.LIZLLL;
        if (str4.length() > 0) {
            put("loader_strategy", str4);
        }
        String str5 = session.LIZ;
        if (str5.length() > 0) {
            put("session_id", str5);
        }
        put("is_landpage", session.LJFF ? 1 : 0);
        String str6 = session.LJ;
        if (str6 != null && str6.length() > 0) {
            put(Scene.SCENE_SERVICE, str6);
        }
        List<String> list = session.LJIJI;
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append("_");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() > 0) {
            put("all_states", string);
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) this.LIZ.LIZJ, (CharSequence) "://lynxview", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) this.LIZ.LIZJ, (CharSequence) "://lynx_page", false, 2, (Object) null)) {
            str = "web";
        } else {
            str = "lynx";
        }
        if (str.length() > 0) {
            put("kit_type", str);
        }
        IFeedAdHybridDataPreloadService iFeedAdHybridDataPreloadServiceLJIILIIL = FeedAdHybridDataPreloadServiceImpl.LJIILIIL();
        Map<String, String> linkedHashMap = (iFeedAdHybridDataPreloadServiceLJIILIIL == null || (linkedHashMap = iFeedAdHybridDataPreloadServiceLJIILIIL.LJII()) == null) ? new LinkedHashMap<>() : linkedHashMap;
        if ((linkedHashMap.isEmpty() || TextUtils.isEmpty(linkedHashMap.get("device_id"))) && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            iAppLogDepend.putCommonParams(linkedHashMap, false);
        }
        if (!linkedHashMap.isEmpty()) {
            for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
        }
    }
}
