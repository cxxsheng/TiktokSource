package X;

import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kHZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317580kHZ implements IJavaMethod {
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject response) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        AntiAddictionNoticeComponent.a.getClass();
        List<C1317500kHR> listLIZIZ = AntiAddictionNoticeComponent.h.LIZIZ(0);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        Iterator<T> it = listLIZIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(((C1317500kHR) it.next()).LIZIZ)));
        }
        response.put("times", new JSONArray((Collection) arrayList));
    }
}
