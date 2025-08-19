package X;

import android.content.Intent;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.markdown.ECAIGuideMarkdown;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.ECAIGuideLibra;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import io.noties.markwon.Markwon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1Foj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322421Foj {
    public static final <T> String LIZ(SsResponse<T> ssResponse) {
        List<Header> listHeaders;
        T next;
        if (ssResponse == null || (listHeaders = ssResponse.headers()) == null) {
            return null;
        }
        Iterator<T> it = listHeaders.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Header) next).getName(), "x-tt-logid")) {
                    break;
                }
            } else {
                next = (T) null;
                break;
            }
        }
        Header header = next;
        if (header == null) {
            return null;
        }
        return header.getValue();
    }

    public static final boolean LJ(ShoppingGuideViewModel shoppingGuideViewModel) {
        String strLJ = C2325021Fsv.LJ(shoppingGuideViewModel);
        Lazy lazy = ECAIGuideLibra.LIZ;
        Object jSONArray = new JSONArray();
        Object objOpt = ((JSONObject) ECAIGuideLibra.LIZIZ.getValue()).opt("use_new_markdown_page_name_list");
        if (objOpt instanceof JSONArray) {
            jSONArray = objOpt;
        }
        JSONArray jSONArray2 = (JSONArray) jSONArray;
        if (strLJ.length() > 0 && jSONArray2 != null) {
            int length = jSONArray2.length();
            for (int i = 0; i < length; i++) {
                if (Intrinsics.areEqual(jSONArray2.opt(i), strLJ)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void LIZIZ(RouteIntent routeIntent, String key, String value) {
        Intent extra;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (routeIntent != null && (extra = routeIntent.getExtra()) != null) {
            extra.putExtra(key, value);
        }
    }

    public static final void LIZLLL(TextView textView, ShoppingGuideViewModel shoppingGuideViewModel, SpannableStringBuilder content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (textView == null) {
            return;
        }
        if (LJ(shoppingGuideViewModel)) {
            Lazy lazy = ECAIGuideMarkdown.LIZ;
            ((Markwon) ECAIGuideMarkdown.LIZ.getValue()).setParsedMarkdown(textView, content);
        } else {
            textView.setText(content);
        }
    }

    public static final void LIZJ(Object obj, AbstractC2324251Frg abstractC2324251Frg, List list) {
        ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(obj, 437);
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ArrayList arrayList = (ArrayList) list;
                if (((Boolean) aLambdaS903S0100000_19.invoke(arrayList.get(i))).booleanValue()) {
                    arrayList.set(i, abstractC2324251Frg);
                    return;
                }
            }
        }
    }
}
