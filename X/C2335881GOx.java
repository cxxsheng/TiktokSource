package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1GOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335881GOx {
    public static void LIZIZ(List<String> list) {
        if (list != null && !list.isEmpty()) {
            list.remove("__IDFA__");
            list.remove("{IDFA}");
            list.remove("__UDID__");
            list.remove("{UDID}");
        }
    }

    public static List<String> LIZ(boolean z) {
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add("__TS__");
            arrayList.add("{TS}");
            arrayList.add("__UA__");
            arrayList.add("{UA}");
            return arrayList;
        }
        arrayList.add("__TS__");
        arrayList.add("{TS}");
        arrayList.add("__UA__");
        arrayList.add("{UA}");
        arrayList.add("__MAC__");
        arrayList.add("{MAC}");
        arrayList.add("__MAC_MD5__");
        arrayList.add("{MAC_MD5}");
        arrayList.add("__MAC1__");
        arrayList.add("{MAC1}");
        arrayList.add("__MAC1_MD5__");
        arrayList.add("{MAC1_MD5}");
        arrayList.add("__IMEI__");
        arrayList.add("{IMEI}");
        arrayList.add("__IMEI_MD5__");
        arrayList.add("{IMEI_MD5}");
        arrayList.add("__OAID__");
        arrayList.add("{OAID}");
        arrayList.add("__OAID_MD5__");
        arrayList.add("{OAID_MD5}");
        arrayList.add("__ANDROIDID__");
        arrayList.add("{ANDROIDID}");
        arrayList.add("__ANDROIDID_MD5__");
        arrayList.add("{ANDROIDID_MD5}");
        arrayList.add("__ANDROIDID1__");
        arrayList.add("{ANDROIDID1}");
        arrayList.add("__AAID__");
        arrayList.add("{AAID}");
        arrayList.add("__OPENUDID__");
        arrayList.add("{OPENUDID}");
        arrayList.add("__OS__");
        arrayList.add("{OS}");
        arrayList.add("__IP__");
        arrayList.add("{IP}");
        arrayList.add("__IPV6__");
        arrayList.add("{IPV6}");
        arrayList.add("__MODEL__");
        arrayList.add("{MODEL}");
        arrayList.add("__LBS__");
        arrayList.add("{LBS}");
        arrayList.add("__GEO__");
        arrayList.add("{GEO}");
        return arrayList;
    }
}
