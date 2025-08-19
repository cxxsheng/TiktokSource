package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.12vB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19951812vB {
    public final ConcurrentLinkedDeque<ConcurrentLinkedDeque<String>> LIZ = new ConcurrentLinkedDeque<>();
    public final ConcurrentLinkedDeque<String> LIZIZ = new ConcurrentLinkedDeque<>();
    public long LIZJ = -999;
    public final ConcurrentHashMap<String, C967350bAg> LIZLLL = new ConcurrentHashMap<>();
    public final String LJ = "time_series_feature_tracker_kv";
    public Keva LJFF;
    public boolean LJI;

    public final Keva LIZ() {
        if (this.LJI) {
            return this.LJFF;
        }
        this.LJI = true;
        synchronized (this.LJ) {
            if (this.LJFF == null) {
                Keva repo = Keva.getRepo(this.LJ);
                this.LJFF = repo;
                if (repo != null) {
                    try {
                        this.LIZJ = repo.getLong("last_record_timestamp", -999L);
                        LIZIZ(repo);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.pro16.tim16.tim17", "grep5", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
        final Keva keva = this.LJFF;
        if (keva != null) {
            C20010613Bd.LIZIZ(new Runnable() { // from class: X.12vC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C19951812vB c19951812vB = this.a;
                    Keva keva2 = keva;
                    int size = c19951812vB.LIZIZ.size();
                    int size2 = c19951812vB.LIZ.size();
                    if (keva2.count() > size + 5 + 3) {
                        Map<String, ?> all = keva2.getAll();
                        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                        for (Map.Entry<String, ?> entry : all.entrySet()) {
                            String key = entry.getKey();
                            if (!Intrinsics.areEqual(key, "content_date") && !Intrinsics.areEqual(key, "content_index") && !Intrinsics.areEqual(key, "last_record_timestamp") && !c19951812vB.LIZIZ.contains(entry.getKey())) {
                                keva2.erase(entry.getKey());
                            }
                        }
                    }
                    if (size > 1 && size2 > 1) {
                        if (size > C19951612v9.LIZIZ || size2 > C19951612v9.LIZJ) {
                            ConcurrentLinkedDeque<String> concurrentLinkedDequePollLast = c19951812vB.LIZ.pollLast();
                            if (concurrentLinkedDequePollLast != null) {
                                Iterator<String> it = concurrentLinkedDequePollLast.iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                while (it.hasNext()) {
                                    String next = it.next();
                                    keva2.erase(next);
                                    c19951812vB.LIZIZ.remove(next);
                                }
                            }
                            c19951812vB.LIZLLL(keva2);
                        }
                    }
                }
            });
        }
        return this.LJFF;
    }

    public final void LIZLLL(Keva keva) {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        JSONArray jSONArray2 = new JSONArray();
        Iterator<ConcurrentLinkedDeque<String>> it2 = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            ConcurrentLinkedDeque<String> next = it2.next();
            JSONArray jSONArray3 = new JSONArray();
            Iterator<String> it3 = next.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (it3.hasNext()) {
                jSONArray3.put(it3.next());
            }
            jSONArray2.put(jSONArray3);
        }
        keva.storeString("content_index", jSONArray.toString());
        keva.storeString("content_date", jSONArray2.toString());
    }

    public final void LIZIZ(Keva keva) {
        Integer numValueOf;
        Integer numValueOf2 = null;
        JSONArray jSONArrayLIZIZ = C620002Nf.LIZIZ(keva.getString("content_index", null));
        if (jSONArrayLIZIZ != null) {
            int length = jSONArrayLIZIZ.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayLIZIZ.optString(i);
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    this.LIZIZ.addLast(strOptString);
                }
            }
        }
        JSONArray jSONArrayLIZIZ2 = C620002Nf.LIZIZ(keva.getString("content_date", null));
        if (jSONArrayLIZIZ2 != null) {
            int length2 = jSONArrayLIZIZ2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONArray jSONArrayOptJSONArray = jSONArrayLIZIZ2.optJSONArray(i2);
                if (jSONArrayOptJSONArray != null) {
                    ConcurrentLinkedDeque<String> concurrentLinkedDeque = new ConcurrentLinkedDeque<>();
                    int length3 = jSONArrayOptJSONArray.length();
                    for (int i3 = 0; i3 < length3; i3++) {
                        String strOptString2 = jSONArrayOptJSONArray.optString(i3);
                        Intrinsics.checkNotNull(strOptString2);
                        if (strOptString2.length() > 0) {
                            concurrentLinkedDeque.addLast(strOptString2);
                        }
                    }
                    if (!concurrentLinkedDeque.isEmpty()) {
                        this.LIZ.addLast(concurrentLinkedDeque);
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KevaRepoManager loadIndexList indexList:");
        if (jSONArrayLIZIZ != null) {
            numValueOf = Integer.valueOf(jSONArrayLIZIZ.length());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append('-');
        sb.append(jSONArrayLIZIZ);
        sb.append(" dateIndexList:");
        if (jSONArrayLIZIZ2 != null) {
            numValueOf2 = Integer.valueOf(jSONArrayLIZIZ2.length());
        }
        sb.append(numValueOf2);
        sb.append('-');
        sb.append(jSONArrayLIZIZ2);
        StringBuilderCache.release(sb);
    }

    public final C967350bAg LIZJ(String str) {
        long jLJIIIIZZ;
        String str2;
        C967350bAg c967350bAg = this.LIZLLL.get(str);
        if (c967350bAg != null) {
            return c967350bAg;
        }
        Keva kevaLIZ = LIZ();
        if (kevaLIZ == null) {
            return null;
        }
        if (kevaLIZ.contains(str)) {
            try {
                String string = kevaLIZ.getString(str, null);
                if (string != null) {
                    C967350bAg c967350bAg2 = new C967350bAg();
                    c967350bAg2.LIZJ(new JSONObject(string));
                    this.LIZLLL.put(str, c967350bAg2);
                    jLJIIIIZZ = C19948712ug.LJIIIIZZ(c967350bAg2, "timestamp", 0L);
                } else {
                    jLJIIIIZZ = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("KevaRepoManager obtainTimeSeriesInfo from keva timeFormat:");
                if (jLJIIIIZZ > 0) {
                    SimpleDateFormat simpleDateFormat = C19952012vD.LIZ;
                    synchronized (simpleDateFormat) {
                        str2 = simpleDateFormat.format(new Date(jLJIIIIZZ));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    }
                } else {
                    str2 = "null";
                }
                sb.append(str2);
                sb.append(" featureId:");
                sb.append(str);
                sb.append(" infoString:");
                sb.append(string);
                StringBuilderCache.release(sb);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.pro16.tim16.tim17", "obttiser2i", "java/lang/Throwable", ProfileManager.VERSION);
                kevaLIZ.erase(str);
            }
        }
        return this.LIZLLL.get(str);
    }
}
