package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.discover.lynx.mob.SearchLynxCardLoadEvent;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Yxw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895530Yxw implements InterfaceC1333260kgr {
    public static final C895530Yxw LIZ = new C895530Yxw();

    @Override // X.InterfaceC1333260kgr
    public final void LIZ(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // X.InterfaceC1333260kgr
    public final void LIZIZ() {
    }

    public final void LIZLLL(final int i, final DynamicPatch dynamicPatch, final String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LIZIZ(new Callable() { // from class: X.0Yxx
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String schema;
                SearchLynxCardLoadEvent searchLynxCardLoadEvent = new SearchLynxCardLoadEvent(dynamicPatch);
                String status2 = status;
                Intrinsics.checkNotNullParameter(status2, "status");
                searchLynxCardLoadEvent.LJIJJLI = status2;
                DynamicPatch dynamicPatch2 = dynamicPatch;
                if (dynamicPatch2 == null || (schema = dynamicPatch2.getSchema()) == null) {
                    schema = "";
                }
                searchLynxCardLoadEvent.LJIL = schema;
                searchLynxCardLoadEvent.LJJ = i;
                searchLynxCardLoadEvent.post();
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(int i, String str, String str2, Map map) {
        String str3;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", "2");
        if (str2 == null) {
            str3 = "";
        } else {
            str3 = str2;
        }
        jSONObject.put("schema", str3);
        jSONObject.put("status", String.valueOf(i));
        jSONObject.put(Scene.SCENE_SERVICE, str);
        if (str2 != null) {
            Uri uri = Uri.parse(str2);
            String queryParameter = uri.getQueryParameter("channel");
            String queryParameter2 = uri.getQueryParameter("bundle");
            String queryParameter3 = uri.getQueryParameter("surl");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(queryParameter);
            sb.append('/');
            sb.append(queryParameter2);
            jSONObject.put("card_key", StringBuilderCache.release(sb));
            jSONObject.put("surl", queryParameter3);
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        C1185030gpm.LIZJ("search_lynx_card_show", jSONObject, null, null);
    }
}
