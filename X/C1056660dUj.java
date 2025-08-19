package X;

import android.text.TextUtils;
import com.bytedance.mt.dataguard.cacheinvalidate.BusinessType;
import com.bytedance.mt.dataguard.cacheinvalidate.CacheInvalidateBean;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0dUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056660dUj {
    public static Gson LIZ;
    public static final Map<BusinessType, List<InterfaceC1056670dUk>> LIZIZ = new HashMap();
    public static CacheInvalidateBean LIZJ;

    public static void LIZ(CacheInvalidateBean cacheInvalidateBean) {
        String string;
        String string2;
        if (cacheInvalidateBean != null) {
            JsonElement jsonElement = cacheInvalidateBean.feedVideoIdData;
            String string3 = null;
            if (jsonElement == null) {
                string = null;
            } else {
                string = jsonElement.toString();
            }
            if (!TextUtils.isEmpty(string)) {
                List list = (List) ((HashMap) LIZIZ).get(BusinessType.FEED_VIDEO);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1056670dUk) it.next()).LLJJJJJIL(BusinessType.FEED_VIDEO, string);
                    }
                }
            }
            JsonElement jsonElement2 = cacheInvalidateBean.imNoticeData;
            if (jsonElement2 == null) {
                string2 = null;
            } else {
                string2 = jsonElement2.toString();
            }
            if (!TextUtils.isEmpty(string2)) {
                List list2 = (List) ((HashMap) LIZIZ).get(BusinessType.IM_NOTICE);
                if (list2 != null) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC1056670dUk) it2.next()).LLJJJJJIL(BusinessType.IM_NOTICE, string2);
                    }
                }
            }
            JsonElement jsonElement3 = cacheInvalidateBean.liveBannerData;
            if (jsonElement3 != null) {
                string3 = jsonElement3.toString();
            }
            if (!TextUtils.isEmpty(string3)) {
                List list3 = (List) ((HashMap) LIZIZ).get(BusinessType.LIVE_BANNER);
                if (list3 != null) {
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        ((InterfaceC1056670dUk) it3.next()).LLJJJJJIL(BusinessType.LIVE_BANNER, string3);
                    }
                }
            }
        }
    }

    public static synchronized void LIZJ(BusinessType businessType, InterfaceC1056670dUk interfaceC1056670dUk) {
        if (businessType != null && interfaceC1056670dUk != null) {
            List list = (List) ((HashMap) LIZIZ).get(businessType);
            if (list != null) {
                list.remove(interfaceC1056670dUk);
            }
        }
    }

    public static synchronized void LIZIZ(BusinessType businessType, InterfaceC1056670dUk interfaceC1056670dUk) {
        if (businessType != null && interfaceC1056670dUk != null) {
            Map<BusinessType, List<InterfaceC1056670dUk>> map = LIZIZ;
            List arrayList = (List) ((HashMap) map).get(businessType);
            if (arrayList == null) {
                arrayList = new ArrayList();
                ((HashMap) map).put(businessType, arrayList);
            }
            if (!arrayList.contains(interfaceC1056670dUk)) {
                arrayList.add(interfaceC1056670dUk);
            }
        }
    }
}
