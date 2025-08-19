package X;

import com.bytedance.iesgurd.meta.ChannelMeta;
import com.bytedance.iesgurd.statistic.model.CleanStrategy;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qaa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1560010qaa {
    public static final C1560020qab LIZLLL = new AbstractC1560010qaa() { // from class: X.0qab
        @Override // X.AbstractC1560010qaa
        public final void LIZ() {
        }
    };
    public static final C1560000qaZ LJ = new AbstractC1560010qaa() { // from class: X.0qaZ
        @Override // X.AbstractC1560010qaa
        public final void LIZ() {
            Map map;
            Map map2;
            boolean zLIZJ;
            long jLongValue;
            for (String ak : this.LIZJ) {
                C1560390qbC c1560390qbC = C1560390qbC.LJIIIIZZ;
                Intrinsics.checkExpressionValueIsNotNull(ak, "ak");
                List<String> listLIZJ = c1560390qbC.LIZJ();
                int i = 0;
                if (listLIZJ != null && listLIZJ.contains(ak) && (map = (Map) ((ConcurrentHashMap) C1560340qb7.LIZJ).get(ak)) != null && (map2 = MapsKt__MapsKt.toMap(map)) != null && !map2.isEmpty()) {
                    int size = map2.size();
                    C1560090qai mConfig = this.LIZ;
                    Intrinsics.checkExpressionValueIsNotNull(mConfig, "mConfig");
                    int i2 = size - mConfig.LIZ;
                    if (i2 > 0) {
                        ArrayList arrayList = new ArrayList(map2.keySet());
                        final HashMap map3 = new HashMap();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object it2 = it.next();
                            Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                            Object obj = map2.get(it2);
                            if (obj == null) {
                                Intrinsics.throwNpe();
                            }
                            Long updateTime = ((ChannelMeta) obj).getUpdateTime();
                            if (updateTime != null) {
                                jLongValue = updateTime.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            map3.put(it2, Long.valueOf(jLongValue));
                        }
                        if (arrayList.size() > 1) {
                            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator<T>() { // from class: X.02DG
                                @Override // java.util.Comparator
                                public final int compare(T t2, T t3) {
                                    return ComparisonsKt__ComparisonsKt.compareValues((Long) map3.get(t2), (Long) map3.get(t3));
                                }
                            });
                        }
                        File file = new File(this.LIZIZ, ak);
                        List<String> listSubList = arrayList.subList(0, i2);
                        Intrinsics.checkExpressionValueIsNotNull(listSubList, "channels.subList(0, needDeleteSize)");
                        for (String channel : listSubList) {
                            Keva keva = C1560340qb7.LIZ;
                            Intrinsics.checkExpressionValueIsNotNull(channel, "channel");
                            C1560340qb7.LJFF(ak, channel);
                            String absolutePath = new File(file, channel).getAbsolutePath();
                            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "channelFile.absolutePath");
                            if (!C1557400qWN.LJ(absolutePath)) {
                                zLIZJ = false;
                            } else {
                                zLIZJ = C1560420qbF.LIZJ(new File(absolutePath));
                                C1557400qWN.LJFF(absolutePath);
                            }
                            C1560090qai mConfig2 = this.LIZ;
                            Intrinsics.checkExpressionValueIsNotNull(mConfig2, "mConfig");
                            if (mConfig2.LIZJ != null) {
                                C1560090qai mConfig3 = this.LIZ;
                                Intrinsics.checkExpressionValueIsNotNull(mConfig3, "mConfig");
                                mConfig3.LIZJ.LIZ(channel, zLIZJ);
                            }
                            new C1557530qWa(CleanStrategy.CACHE_POLICY, 1, ak, channel, 0L, i, ReportExperiment.MASK_REPORT).LIZIZ();
                        }
                    }
                }
            }
        }

        @Override // X.AbstractC1560010qaa
        public final void LIZIZ(C1560090qai c1560090qai, File file, List<String> list) {
            super.LIZIZ(c1560090qai, file, list);
        }
    };
    public C1560090qai LIZ;
    public File LIZIZ;
    public List<String> LIZJ;

    public abstract void LIZ();

    public void LIZIZ(C1560090qai c1560090qai, File file, List<String> list) {
        this.LIZ = c1560090qai;
        this.LIZIZ = file;
        this.LIZJ = list;
    }
}
