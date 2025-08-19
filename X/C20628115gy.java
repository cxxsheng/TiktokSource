package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailVM;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20628115gy {
    public static final /* synthetic */ int LIZ = 0;

    public static Set LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (!uri.isHierarchical()) {
            return null;
        }
        return uri.getQueryParameterNames();
    }

    public static String LIZ(String str, TagDetailVM vm) throws JSONException {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Uri uri = Uri.parse(str);
        JSONObject jSONObjectLJ = C1027390cjW.LJ(uri.getQueryParameter("meta_params"));
        if (jSONObjectLJ == null) {
            jSONObjectLJ = new JSONObject();
        }
        JSONObject jSONObjectLJ2 = C1027390cjW.LJ(jSONObjectLJ.optString("entrance_info"));
        if (jSONObjectLJ2 == null) {
            jSONObjectLJ2 = new JSONObject();
        }
        jSONObjectLJ2.put("product_source_page", "ecom_tag");
        jSONObjectLJ2.put("module_label", "ecom_tag");
        jSONObjectLJ2.put("ecom_tag_type", TagDetailVM.Yk1(vm.e));
        jSONObjectLJ.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ2));
        Intrinsics.checkNotNull(uri);
        Set<String> setLIZIZ = LIZIZ(uri);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        if (setLIZIZ != null) {
            for (String str2 : setLIZIZ) {
                if (!StringsKt__StringsJVMKt.equals$default(str2, "meta_params", false, 2, null)) {
                    builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                } else {
                    builderClearQuery.appendQueryParameter("meta_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ));
                }
            }
        }
        return builderClearQuery.build().toString();
    }
}
