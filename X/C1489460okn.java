package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.model.GalleryPreviewParams;
import com.ss.android.ugc.aweme.search.ISearchService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0okn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489460okn implements InterfaceC1489010ok4 {
    @Override // X.InterfaceC1489010ok4
    public final void LIZ(Context context, JSONObject jSONObject, InterfaceC1489130okG iBridgeCallback, Map<String, Object> map, ContextProviderFactory contextProviderFactory) throws JSONException {
        String string;
        boolean z;
        Uri uri;
        Intrinsics.checkNotNullParameter(iBridgeCallback, "iBridgeCallback");
        if (jSONObject == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(strOptString);
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("description_list");
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        arrayList2.add(strOptString2);
                    }
                }
            }
            int iOptInt = jSONObject.optInt("index", 0);
            int iOptInt2 = jSONObject.optInt("needDownload", 0);
            String strOptString3 = jSONObject.optString("tracker_data");
            if (arrayList.size() == 0 || context == null) {
                return;
            }
            boolean zOptBoolean = jSONObject.optBoolean("loop");
            boolean zOptBoolean2 = jSONObject.optBoolean("show_close_button");
            boolean zOptBoolean3 = jSONObject.optBoolean("drag_dismiss", true);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (contextProviderFactory == null || (uri = (Uri) contextProviderFactory.provideInstance(Uri.class)) == null || (string = uri.toString()) == null) {
                string = "";
            }
            eventMapBuilderNewBuilder.appendParam("url", string);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("jsb_gallery", mapBuilder);
            List<String> listLIZ = C1492300opN.LIZ(arrayList);
            if (iOptInt2 == 1) {
                z = true;
            } else {
                z = false;
            }
            C1492300opN.LIZIZ(context, new GalleryPreviewParams(listLIZ, arrayList2, null, z, zOptBoolean, zOptBoolean3, iOptInt, zOptBoolean2, null, strOptString3, null, null, null, null, null, null, null, null, 261380, null));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", 1);
            iBridgeCallback.onRawSuccess(jSONObject2);
            ISearchService.Companion.LIZ(ISearchService.LIZ).LLIIIJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.met.gal3", "h", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            iBridgeCallback.onFailed(e.getMessage());
        }
    }
}
