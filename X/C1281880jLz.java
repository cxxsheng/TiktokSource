package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.watson.assist.utils.DebugLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0jLz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281880jLz implements InterfaceC967510bAw {
    public List<Integer> LJ;
    public final List<LinkedHashMap<Long, Long>> LIZ = new ArrayList();
    public final List<LinkedHashMap<Long, Long>> LIZIZ = new ArrayList();
    public List<LinkedHashMap<Long, Long>> LIZJ = new ArrayList();
    public boolean LIZLLL = false;
    public long LJFF = 0;
    public long LJI = 0;
    public long LJII = 0;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcTimeInStateInfo{freqTimeMapList=");
        sb.append(this.LIZ);
        sb.append(", freqDeltaTimeMapList=");
        sb.append(this.LIZIZ);
        sb.append(", totalCpuTime=");
        if (this.LJFF == 0) {
            this.LJFF = LIZIZ(this.LIZ);
        }
        sb.append(this.LJFF);
        sb.append(", totalDeltaCpuTime=");
        if (this.LJI == 0) {
            this.LJI = LIZIZ(this.LIZIZ);
        }
        sb.append(this.LJI);
        sb.append(", totalMergeCpuTime=");
        if (this.LJII == 0) {
            this.LJII = LIZIZ(this.LIZJ);
        }
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final long LIZIZ(List<LinkedHashMap<Long, Long>> list) {
        int size;
        if (!this.LIZLLL) {
            this.LJ = C1281850jLw.LIZ();
            this.LIZLLL = true;
        }
        long jLongValue = 0;
        if (list != null && !list.isEmpty() && (size = list.size()) == this.LJ.size()) {
            for (int i = 0; i < size; i++) {
                int iIntValue = this.LJ.get(i).intValue();
                Iterator<Map.Entry<Long, Long>> it = list.get(i).entrySet().iterator();
                while (it.hasNext()) {
                    jLongValue += it.next().getValue().longValue() * iIntValue;
                }
            }
        }
        return jLongValue;
    }

    public final void LIZ(InterfaceC967510bAw interfaceC967510bAw) {
        if (interfaceC967510bAw == null) {
            ((ArrayList) this.LIZIZ).addAll(this.LIZ);
            return;
        }
        ArrayList arrayList = (ArrayList) ((C1281880jLz) interfaceC967510bAw).LIZ;
        if (arrayList.isEmpty()) {
            return;
        }
        if (((ArrayList) this.LIZ).size() != arrayList.size()) {
            DebugLog.LJ("calculate proc freqTime delta size error");
            return;
        }
        ((ArrayList) this.LIZIZ).clear();
        for (int i = 0; i < ((ArrayList) this.LIZ).size(); i++) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) ((ArrayList) this.LIZ).get(i);
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) arrayList.get(i);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object key = entry.getKey();
                Long l = (Long) entry.getValue();
                Long l2 = (Long) linkedHashMap2.get(key);
                if (l2 != null) {
                    linkedHashMap3.put(key, Long.valueOf(l.longValue() - l2.longValue()));
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("calculate proc freqTime delta not found ");
                    sb.append(key);
                    DebugLog.LIZ(StringBuilderCache.release(sb));
                }
            }
            ((ArrayList) this.LIZIZ).add(linkedHashMap3);
        }
    }
}
