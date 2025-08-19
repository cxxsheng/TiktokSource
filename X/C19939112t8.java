package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.12t8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C19939112t8 {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public boolean LJI;
    public boolean LJII;
    public final C19935612sZ LJIIIIZZ;
    public final String LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final void LJFF() {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (this.LJI && this.LJII && !this.LJIIJJI) {
            this.LJIIJJI = true;
            try {
                String strLJFF = C199926134f.LJFF(this.LJIIIZ);
                if (strLJFF.length() == 0 || (jSONArrayOptJSONArray = (jSONObject = new JSONObject(strLJFF)).optJSONArray("keys")) == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("map")) == null) {
                    return;
                }
                int length = jSONArrayOptJSONArray.length();
                int i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i2, null);
                    if (strOptString != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(strOptString)) != null) {
                        Intrinsics.checkNotNullParameter(AbstractC19939512tC.LJIIL, "<this>");
                        String strOptString2 = jSONObjectOptJSONObject2.optString("aidKey");
                        Intrinsics.checkNotNull(strOptString2);
                        C19954212vZ c19954212vZ = new C19954212vZ(strOptString2);
                        c19954212vZ.LIZJ(jSONObjectOptJSONObject2);
                        if (c19954212vZ.LIZIZ.length() > 0) {
                            if (!CollectionsKt___CollectionsKt.contains(this.LJIIIIZZ.LIZ, c19954212vZ.LIZIZ)) {
                                this.LJIIIIZZ.LIZ(strOptString);
                                i++;
                                String aidKey = c19954212vZ.LIZIZ;
                                Intrinsics.checkNotNullParameter(aidKey, "aidKey");
                                if (!AbstractC19939512tC.LJIILIIL.containsKey(aidKey)) {
                                    C19939612tD.LJFF(c19954212vZ.LIZIZ, c19954212vZ);
                                }
                            }
                        }
                    }
                    return;
                }
                this.LJIIJ = i;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.ext4.his1", "losacon2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void LJII() {
        if (!this.LJI || !this.LJII || !this.LJIIJJI || System.currentTimeMillis() - 0 < this.LIZLLL || this.LJIIIIZZ.LIZ.size() == this.LJIIJ) {
            return;
        }
        this.LJIIJ = this.LJIIIIZZ.LIZ.size();
        try {
            ArrayList<String> arrayListLIZJ = this.LJIIIIZZ.LIZJ(this.LIZJ, null, false);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = arrayListLIZJ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String next = it.next();
                if (next != null) {
                    C19939612tD c19939612tD = AbstractC19939512tC.LJIIL;
                    AbstractC19939512tC abstractC19939512tCLJ = C19939612tD.LJ(next);
                    if (abstractC19939512tCLJ != null) {
                        Intrinsics.checkNotNullParameter(c19939612tD, "<this>");
                        jSONObject2.put(next, abstractC19939512tCLJ.LJIIIIZZ());
                        jSONArray.put(next);
                    }
                }
            }
            jSONObject.put("keys", jSONArray);
            jSONObject.put("map", jSONObject2);
            String str = this.LJIIIZ;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            C199926134f.LJIILIIL(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveContent rangeInfoList:");
            sb.append(arrayListLIZJ);
            sb.append(" saveJson:");
            sb.append(jSONObject);
            StringBuilderCache.release(sb);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.ext4.his1", "sacon2", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void LJI(String aid) {
        ConcurrentHashMap<String, AbstractC19939512tC> concurrentHashMap;
        AbstractC19939512tC abstractC19939512tC;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!this.LJI) {
            return;
        }
        this.LJIIIIZZ.LIZIZ(aid);
        if (this.LJ && (abstractC19939512tC = (concurrentHashMap = AbstractC19939512tC.LJIILIIL).get(aid)) != null && !abstractC19939512tC.LIZLLL) {
            AbstractC19939512tC abstractC19939512tC2 = concurrentHashMap.get(aid);
            if (abstractC19939512tC2 != null) {
                abstractC19939512tC2.LIZLLL = true;
            }
            AbstractC19939512tC.LJIJI++;
        }
    }

    public /* synthetic */ C19939112t8(int i, String str, String str2) {
        this(str, str2, 5, i, false);
    }

    public final ArrayList<Integer> LIZIZ(int i, String str, boolean z) {
        Integer num;
        int iLastIndexOf;
        C19935612sZ c19935612sZ = this.LJIIIIZZ;
        c19935612sZ.LIZLLL.readLock().lock();
        ArrayList<Integer> arrayList = new ArrayList<>(i);
        try {
            int size = c19935612sZ.LIZ.size() - 1;
            if (!TextUtils.isEmpty(str) && (iLastIndexOf = CollectionsKt___CollectionsKt.lastIndexOf((List<? extends String>) ((List<? extends Object>) c19935612sZ.LIZ), str)) >= 0) {
                if (z) {
                    iLastIndexOf--;
                }
                size = iLastIndexOf;
            }
            for (int i2 = i - 1; -1 < i2; i2--) {
                if (size < 0) {
                    num = null;
                } else {
                    num = c19935612sZ.LIZIZ.get(size);
                }
                arrayList.add(num);
                size--;
            }
            return arrayList;
        } finally {
            c19935612sZ.LIZLLL.readLock().unlock();
        }
    }

    public final void LIZ(final FeatureTypeConfig featureConfig, final SmartServiceConfig config, final Aweme aweme, final SmartInputData inputData) {
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        Runnable runnable = new Runnable() { // from class: X.12vh
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:221:0x276a  */
            /* JADX WARN: Removed duplicated region for block: B:222:0x276d  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 11659
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC19955012vh.run():void");
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("group:");
        sb.append(this.LIZ);
        sb.append(" scene：");
        sb.append(config.a);
        sb.append(" fillFeatures error");
        C20012013Br.LIZ(runnable, StringBuilderCache.release(sb));
    }

    public C19939112t8(String name, String prefix, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        this.LIZ = name;
        this.LIZIZ = prefix;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ml#");
        sb.append(name);
        StringBuilderCache.release(sb);
        this.LJFF = 3000;
        this.LJIIIIZZ = new C19935612sZ(name);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(name);
        sb2.append("_save_content");
        this.LJIIIZ = StringBuilderCache.release(sb2);
    }
}
