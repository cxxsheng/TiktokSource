package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.0VZA, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VZA {
    public static Map<String, List<String>> LIZ(URI uri, Map<String, List<String>> map) {
        boolean z;
        if (uri != null) {
            try {
                if (uri.toString().startsWith("http://") && !map.isEmpty()) {
                    int i = C1278780jGz.LIZ;
                    C804660Vaf c804660VafLIZ = C804680Vah.LIZ();
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    HashMap map2 = new HashMap();
                    for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                        List<String> value = entry.getValue();
                        ArrayList arrayList = new ArrayList();
                        for (String str : value) {
                            StringBuilder sb = new StringBuilder();
                            for (String str2 : str.split(";")) {
                                String[] strArrSplit = str2.split("=");
                                if (strArrSplit.length > 1) {
                                    String strTrim = strArrSplit[0].trim();
                                    hashSet.add(strTrim);
                                    if (c804660VafLIZ != null && c804660VafLIZ.LIZIZ() != null && c804660VafLIZ.LIZIZ().contains(strTrim.toLowerCase(Locale.ROOT)) && !C804680Vah.LIZIZ(c804660VafLIZ, uri.toString())) {
                                        hashSet2.add(strTrim);
                                    } else {
                                        sb.append(str2);
                                        sb.append(";");
                                    }
                                } else {
                                    sb.append(str2);
                                    sb.append(";");
                                }
                            }
                            arrayList.add(sb.toString());
                        }
                        map2.put(entry.getKey(), arrayList);
                    }
                    if (!hashSet.isEmpty()) {
                        if (!hashSet2.isEmpty()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C804690Vai c804690Vai = new C804690Vai(z, null, uri.toString(), null, new HashSet(), new HashSet(), hashSet, hashSet2, new HashSet(), new HashSet());
                        int i2 = C1278780jGz.LIZ;
                        C804680Vah.LIZJ(c804690Vai);
                    }
                    return map2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.la.coo4", "osscoohang", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return map;
    }
}
