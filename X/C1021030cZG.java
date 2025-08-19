package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0cZG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021030cZG implements InterfaceC1020980cZB {
    public static final C1021030cZG LIZ = new C1021030cZG();
    public static final Map<Integer, String> LIZIZ = new LinkedHashMap();

    @Override // X.InterfaceC1020980cZB
    public final void reset() {
        ((LinkedHashMap) LIZIZ).clear();
    }

    @Override // X.InterfaceC1020980cZB
    public final String LIZ(int i, List<? extends Aweme> list) {
        Integer numValueOf;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("competeCurrentBatchInsertCardTypeKey, IMGreetCard feed 准备开始计算, indexOfBatch=");
        sb.append(i);
        sb.append(", currentBatchList.size=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        RelationLog.i("RecFeedSocialCardShowController", StringBuilderCache.release(sb));
        Map<Integer, String> map = LIZIZ;
        if (map.containsKey(Integer.valueOf(i))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("competeCurrentBatchInsertCardTypeKey: IMGreetCard feed 本刷已计算过, result=");
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            sb2.append((String) linkedHashMap.get(Integer.valueOf(i)));
            RelationLog.i("RecFeedSocialCardShowController", StringBuilderCache.release(sb2));
            return (String) linkedHashMap.get(Integer.valueOf(i));
        }
        C19343610fH c19343610fH = C19343610fH.LIZIZ;
        if (c19343610fH.LJII().LIZIZ(i, list)) {
            map.put(Integer.valueOf(i), c19343610fH.LJIIL("homepage_hot"));
            z = true;
        } else {
            z = false;
        }
        String strLJFF = C19363210iR.LIZIZ.LJIIL().LJFF(i, list, z);
        if (strLJFF != null) {
            map.put(Integer.valueOf(i), strLJFF);
        }
        if (!map.containsKey(Integer.valueOf(i))) {
            map.put(Integer.valueOf(i), null);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("competeCurrentBatchInsertCardTypeKey: 计算结束, result=");
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) map;
        sb3.append((String) linkedHashMap2.get(Integer.valueOf(i)));
        RelationLog.i("RecFeedSocialCardShowController", StringBuilderCache.release(sb3));
        return (String) linkedHashMap2.get(Integer.valueOf(i));
    }
}
