package X;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.1A5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177871A5e {
    public static volatile C2177871A5e LIZ;
    public static C2177881A5f LIZIZ;
    public static final ReentrantReadWriteLock LIZJ = new ReentrantReadWriteLock();

    public static List LIZIZ(Request request, C2177891A5g c2177891A5g, C2177911A5i c2177911A5i) {
        ArrayList arrayList = null;
        if (request != null) {
            if ((CollectionUtils.isEmpty(c2177891A5g.LIZLLL) && c2177891A5g.LIZJ == null) || ((HashMap) c2177891A5g.LIZJ).isEmpty()) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            HashSet hashSet = new HashSet();
            if (!CollectionUtils.isEmpty(c2177891A5g.LIZLLL) && !request.getHeaders().isEmpty()) {
                Iterator it = ((HashSet) c2177891A5g.LIZLLL).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    List<Header> listHeaders = request.headers(str);
                    if (listHeaders != null) {
                        arrayList2.addAll(listHeaders);
                        hashSet.add(str);
                    }
                }
            }
            if (!hashSet.isEmpty()) {
                c2177911A5i.LIZLLL = hashSet;
                arrayList = new ArrayList(request.getHeaders());
                arrayList.removeAll(arrayList2);
            }
            Map<String, String> map = c2177891A5g.LIZJ;
            if (map != null && !((HashMap) map).isEmpty()) {
                if (arrayList == null) {
                    arrayList = new ArrayList(request.getHeaders());
                }
                HashSet hashSet2 = new HashSet();
                for (Map.Entry entry : ((HashMap) c2177891A5g.LIZJ).entrySet()) {
                    arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
                    hashSet2.add(entry.getKey());
                }
                if (!hashSet2.isEmpty()) {
                    c2177911A5i.LIZJ = hashSet2;
                }
            }
        }
        return arrayList;
    }

    public static void LIZJ(Map map, C2177891A5g c2177891A5g, C2177911A5i c2177911A5i) throws UnsupportedEncodingException {
        if (!map.isEmpty()) {
            if (!CollectionUtils.isEmpty(c2177891A5g.LIZIZ)) {
                HashSet hashSet = new HashSet();
                Iterator it = ((HashSet) c2177891A5g.LIZIZ).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    try {
                        String strDecode = URLDecoder.decode(str, "UTF-8");
                        if (!TextUtils.isEmpty(strDecode) && map.containsKey(strDecode)) {
                            map.remove(strDecode);
                            hashSet.add(str);
                        }
                    } catch (UnsupportedEncodingException e) {
                        CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.metadispatch.TTMetaDispatchManager", "handleQuery", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                        throw new RuntimeException(e);
                    }
                }
                if (!hashSet.isEmpty()) {
                    c2177911A5i.LIZIZ = hashSet;
                }
            }
            HashSet hashSet2 = new HashSet();
            for (Map.Entry entry : ((HashMap) c2177891A5g.LIZ).entrySet()) {
                map.put(entry.getKey(), Collections.singletonList(entry.getValue()));
                hashSet2.add(entry.getKey());
            }
            if (!hashSet2.isEmpty()) {
                c2177911A5i.LIZ = hashSet2;
            }
        }
    }

    public static String LIZ(String str, Request request, C2177911A5i c2177911A5i, List list) {
        ReentrantReadWriteLock.ReadLock lock;
        List list2;
        ReentrantReadWriteLock reentrantReadWriteLock;
        C2177881A5f c2177881A5f;
        C2177891A5g c2177891A5gLIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> urlWithValueList = null;
        try {
            reentrantReadWriteLock = LIZJ;
            reentrantReadWriteLock.readLock().lock();
            c2177881A5f = LIZIZ;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.ok3.im.metadispatch.TTMetaDispatchManager", "dis2", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                lock = LIZJ.readLock();
            } catch (Throwable th2) {
                LIZJ.readLock().unlock();
                throw th2;
            }
        }
        if (c2177881A5f != null && c2177881A5f.LIZ.get() && (c2177891A5gLIZIZ = LIZIZ.LIZIZ(str)) != null) {
            urlWithValueList = UrlUtils.parseUrlWithValueList(str, linkedHashMap);
            LIZJ(linkedHashMap, c2177891A5gLIZIZ, c2177911A5i);
            List listLIZIZ = LIZIZ(request, c2177891A5gLIZIZ, c2177911A5i);
            if (!CollectionUtils.isEmpty(listLIZIZ)) {
                ((ArrayList) list).addAll(listLIZIZ);
            }
            lock = reentrantReadWriteLock.readLock();
            lock.unlock();
            if (urlWithValueList == null) {
                return str;
            }
            try {
                new StringBuilder();
                UrlBuilder urlBuilder = new UrlBuilder(O.C((String) urlWithValueList.first, (String) urlWithValueList.second));
                if (!linkedHashMap.isEmpty()) {
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        if (entry != null && !TextUtils.isEmpty((CharSequence) entry.getKey()) && (list2 = (List) entry.getValue()) != null && !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                urlBuilder.addParam((String) entry.getKey(), (String) it.next());
                            }
                        }
                    }
                }
                String strBuild = urlBuilder.build();
                String encodedFragment = Uri.parse(str).getEncodedFragment();
                if (!TextUtils.isEmpty(encodedFragment)) {
                    new StringBuilder();
                    return O.C(strBuild, "#", encodedFragment);
                }
                return strBuild;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.fr.bas.n.ht.ok3.im.metadispatch.TTMetaDispatchManager", "dis2", "java/lang/Throwable", ProfileManager.VERSION);
                return str;
            }
        }
        reentrantReadWriteLock.readLock().unlock();
        return str;
    }
}
