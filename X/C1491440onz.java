package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0onz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1491440onz implements InterfaceC1489010ok4 {
    @Override // X.InterfaceC1489010ok4
    public final void LIZ(Context context, JSONObject jSONObject, InterfaceC1489130okG iBridgeCallback, Map<String, Object> map, ContextProviderFactory contextProviderFactory) {
        String string;
        Uri uri;
        Intrinsics.checkNotNullParameter(iBridgeCallback, "iBridgeCallback");
        if (jSONObject == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image_url_list");
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArrayOptJSONArray.optString(i);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            arrayList.add(new C207595165e(0, 0L, strOptString, 0, 0, null, null, null, 508));
        }
        int iOptInt = jSONObject.optInt("position", 0);
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("title_list");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                arrayList2.add(strOptString2);
            }
        }
        boolean zOptBoolean = jSONObject.optBoolean("enable_download", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("enable_loop", true);
        jSONObject.optBoolean("enable_drag_dismiss", true);
        if (context != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (contextProviderFactory == null || (uri = (Uri) contextProviderFactory.provideInstance(Uri.class)) == null || (string = uri.toString()) == null) {
                string = "";
            }
            eventMapBuilderNewBuilder.appendParam("url", string);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("jsb_preview_picture", mapBuilder);
            PoiPreviewDialog poiPreviewDialog = new PoiPreviewDialog(context, new C165W(arrayList, null, null, null, false, null, null, null, 2046), true, R.drawable.__res_0x7f084d2d, null, null);
            C0L25 c0l25 = new C0L25(context);
            c0l25.LIZIZ(arrayList.size(), iOptInt, null, zOptBoolean, arrayList2);
            poiPreviewDialog.addIndicatorView(c0l25);
            poiPreviewDialog.setInfinityLoop(zOptBoolean2);
            poiPreviewDialog.show(iOptInt);
        }
    }
}
