package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.IExposureService;
import com.bytedance.dataplatform.Worker;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0j3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270540j3h {
    public final Context LIZ;
    public final IExposureService LIZIZ;
    public final Set<String> LIZJ;
    public Set<String> LJ;
    public final Set<String> LJFF;
    public String LJI;
    public String LJII;
    public Map<String, String> LJIIIIZZ;
    public final Set<String> LIZLLL = new ConcurrentSkipListSet();
    public final Map<String, Map<String, String>> LJIIIZ = new ConcurrentHashMap();
    public final List<String> LJIIJ = new CopyOnWriteArrayList();

    public final void LIZLLL() {
        String strLIZJ;
        if (((ConcurrentSkipListSet) this.LIZJ).isEmpty() && ((ConcurrentSkipListSet) this.LJ).isEmpty() && ((ConcurrentSkipListSet) this.LIZLLL).isEmpty() && this.LJFF.isEmpty()) {
            strLIZJ = null;
        } else {
            strLIZJ = LIZJ(this.LIZJ, this.LJ, this.LIZLLL, this.LJFF);
        }
        if (!TextUtils.equals(strLIZJ, this.LJII)) {
            this.LJII = strLIZJ;
            IExposureService iExposureService = this.LIZIZ;
            if (iExposureService != null) {
                iExposureService.LIZ(strLIZJ);
            }
        }
    }

    public static String LIZJ(Set... setArr) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Set set : setArr) {
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (z) {
                        z = false;
                    } else {
                        sb.append(',');
                    }
                    sb.append((String) it.next());
                }
            }
        }
        return sb.toString();
    }

    public final void LIZ(String str, List<String> list) {
        Map map = (Map) ((ConcurrentHashMap) this.LJIIIZ).get(str);
        for (final String str2 : map.keySet()) {
            if (!list.contains(str2)) {
                try {
                    ((ConcurrentSkipListSet) this.LIZLLL).remove(map.get(str2));
                    map.remove(str2);
                    final Context context = this.LIZ;
                    new StringBuilder();
                    final String strC = O.C("SP_CLIENT_EXPOSURE_CACHE$$$", str);
                    Worker.run(new Runnable() { // from class: X.0j3l
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1259900imX.LIZIZ(context, strC).edit().remove(str2).apply();
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.dataplatform.ExposureManager", "clearClientVid", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    public C1270540j3h(Context context, IExposureService iExposureService, Set<String> set) {
        this.LIZ = context;
        this.LIZIZ = iExposureService;
        this.LJFF = set;
        this.LJI = C1259900imX.LIZIZ(context, "SP_EXPERIMENT_CACHE").getString("ab_test_current_uid", "");
        this.LIZJ = C1259900imX.LIZJ(context, "SP_EXPERIMENT_EXPOSURE_CACHE");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SP_EXPERIMENT_EXPOSURE_CACHE_");
        sb.append(this.LJI);
        this.LJ = C1259900imX.LIZJ(context, StringBuilderCache.release(sb));
        this.LJIIIIZZ = C1259900imX.LIZ(context, "SP_EXPERIMENT_EXPOSURE_CACHE");
        Iterator it = ((ConcurrentSkipListSet) C1259900imX.LIZJ(context, "SP_CLIENT_EXPOSURE_CACHE")).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SP_CLIENT_EXPOSURE_CACHE$$$");
            sb2.append(str);
            Map<String, String> mapLIZ = C1259900imX.LIZ(context, StringBuilderCache.release(sb2));
            ((ConcurrentHashMap) this.LJIIIZ).put(str, mapLIZ);
            this.LIZLLL.addAll(((ConcurrentHashMap) mapLIZ).values());
        }
        LIZLLL();
        Worker.run(new Runnable() { // from class: X.0j3s
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1270540j3h c1270540j3h = this.a;
                c1270540j3h.LIZ("ab_test_noapt_module_name", c1270540j3h.LJIIJ);
            }
        }, 5000L);
    }

    public final <T> void LIZIZ(String str, ClientDataSource<T> clientDataSource, String str2) {
        if (clientDataSource == null) {
            return;
        }
        String str3 = clientDataSource.LIZLLL;
        if (!((ConcurrentHashMap) this.LJIIIZ).containsKey(str3)) {
            ((ConcurrentHashMap) this.LJIIIZ).put(str3, new ConcurrentHashMap());
            Worker.run(new RunnableC1270560j3j(this.LIZ, "SP_CLIENT_EXPOSURE_CACHE", ((ConcurrentHashMap) this.LJIIIZ).keySet()));
        }
        String[] strArr = clientDataSource.LJ;
        if (strArr != null) {
            LIZ(str3, Arrays.asList(strArr));
        } else {
            ((CopyOnWriteArrayList) this.LJIIJ).add(str);
        }
        Map map = (Map) ((ConcurrentHashMap) this.LJIIIZ).get(str3);
        String str4 = (String) map.get(str);
        if (!TextUtils.equals(str4, str2)) {
            if (!TextUtils.isEmpty(str4)) {
                ((ConcurrentSkipListSet) this.LIZLLL).remove(str4);
                map.remove(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                ((ConcurrentSkipListSet) this.LIZLLL).add(str2);
                map.put(str, str2);
            }
            Context context = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SP_CLIENT_EXPOSURE_CACHE$$$");
            sb.append(str3);
            Worker.run(new RunnableC1270570j3k(str2, context, StringBuilderCache.release(sb), str));
            LIZLLL();
        }
        IExposureService iExposureService = this.LIZIZ;
        if (iExposureService != null && str != null && str2 != null) {
            iExposureService.LIZIZ(str, str2, this.LJII);
        }
    }
}
