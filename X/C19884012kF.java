package X;

import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.room.host.network.LiveCommerceApi;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MultipartBody;

/* renamed from: X.12kF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19884012kF {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(String str, FilterNullArrayList filterNullArrayList, boolean z, MultipartBody.Part part) {
        String strBody;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ecom_sdk_version", String.valueOf(39600));
        if (!filterNullArrayList.isEmpty()) {
            Iterator<E> it = filterNullArrayList.iterator();
            while (it.hasNext()) {
                C19884512kK c19884512kK = (C19884512kK) it.next();
                linkedHashMap.put(c19884512kK.a, c19884512kK.b);
            }
        }
        LiveCommerceApi.LIZ.getClass();
        LiveCommerceApi liveCommerceApiLIZ = C19884112kG.LIZ();
        if (liveCommerceApiLIZ != null) {
            if (z) {
                if (part != null) {
                    SsResponse<String> ssResponseExecute = liveCommerceApiLIZ.postMultipart(str, linkedHashMap, part).execute();
                    Intrinsics.checkNotNull(ssResponseExecute);
                    C2214511Bf4.LIZ(ssResponseExecute, str);
                    strBody = ssResponseExecute.body();
                } else {
                    SsResponse<String> ssResponseExecute2 = liveCommerceApiLIZ.post(str, linkedHashMap).execute();
                    Intrinsics.checkNotNull(ssResponseExecute2);
                    C2214511Bf4.LIZ(ssResponseExecute2, str);
                    strBody = ssResponseExecute2.body();
                }
            } else {
                SsResponse<String> ssResponseExecute3 = liveCommerceApiLIZ.get(str, linkedHashMap).execute();
                Intrinsics.checkNotNull(ssResponseExecute3);
                C2214511Bf4.LIZ(ssResponseExecute3, str);
                strBody = ssResponseExecute3.body();
            }
            if (strBody != null && strBody.length() != 0) {
                return strBody;
            }
            throw new IllegalArgumentException("response body is null or empty");
        }
        throw new IllegalArgumentException("LiveCommerceApi INSTANCE is null");
    }

    @JvmStatic
    public static final SsResponse LIZIZ(String url, List list, boolean z, List list2) {
        Call<String> withCustomHeader;
        Intrinsics.checkNotNullParameter(url, "url");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ecom_sdk_version", String.valueOf(39600));
        if (list != null && (!list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C19884512kK c19884512kK = (C19884512kK) it.next();
                linkedHashMap.put(c19884512kK.a, c19884512kK.b);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                C19884512kK c19884512kK2 = (C19884512kK) it2.next();
                linkedHashMap2.put(c19884512kK2.a, c19884512kK2.b);
            }
        }
        LiveCommerceApi.LIZ.getClass();
        LiveCommerceApi liveCommerceApiLIZ = C19884112kG.LIZ();
        if (liveCommerceApiLIZ != null) {
            if (z) {
                if (!linkedHashMap2.isEmpty()) {
                    withCustomHeader = liveCommerceApiLIZ.postWithCustomHeader(url, linkedHashMap, linkedHashMap2);
                } else {
                    withCustomHeader = liveCommerceApiLIZ.post(url, linkedHashMap);
                }
            } else if (!linkedHashMap2.isEmpty()) {
                withCustomHeader = liveCommerceApiLIZ.getWithCustomHeader(url, linkedHashMap, linkedHashMap2);
            } else {
                withCustomHeader = liveCommerceApiLIZ.get(url, linkedHashMap);
            }
            SsResponse<String> ssResponseExecute = withCustomHeader.execute();
            Intrinsics.checkNotNull(ssResponseExecute);
            Request request = withCustomHeader.request();
            Intrinsics.checkNotNullParameter(ssResponseExecute, "<this>");
            if (request == null) {
                C19884212kH.LIZ.remove(ssResponseExecute);
            } else {
                C19884212kH.LIZ.put(ssResponseExecute, request);
            }
            C2214511Bf4.LIZ(ssResponseExecute, url);
            return ssResponseExecute;
        }
        throw new IllegalArgumentException("LiveCommerceApi INSTANCE is null");
    }
}
