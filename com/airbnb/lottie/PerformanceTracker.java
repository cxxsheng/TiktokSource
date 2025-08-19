package com.airbnb.lottie;

import X.C1904340zXx;
import X.C2368421Hgj;
import X.InterfaceC1904290zXs;
import androidx.collection.RenamedArraySet;
import androidx.core.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes32.dex */
public class PerformanceTracker {
    public boolean enabled;
    public boolean onlyEnabledSaveFrame;
    public final Set<InterfaceC1904290zXs> frameListeners = new RenamedArraySet();
    public final Map<String, C1904340zXx> layerRenderTimes = new HashMap();
    public final Comparator<Pair<String, Float>> floatComparator = new Comparator<Pair<String, Float>>() { // from class: X.0zXw
        @Override // java.util.Comparator
        public final int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float fFloatValue = pair.second.floatValue();
            float fFloatValue2 = pair2.second.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            if (fFloatValue > fFloatValue2) {
                return -1;
            }
            return 0;
        }
    };

    public void clearRenderTimes() {
        this.layerRenderTimes.clear();
    }

    public void logRenderTimes() {
        if (!this.enabled) {
            return;
        }
        List<Pair<String, Float>> sortedRenderTimes = getSortedRenderTimes();
        for (int i = 0; i < sortedRenderTimes.size(); i++) {
            sortedRenderTimes.get(i);
        }
    }

    public List<Pair<String, Float>> getSortedRenderTimes() {
        float f;
        if (!this.enabled) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.layerRenderTimes.size());
        for (Map.Entry<String, C1904340zXx> entry : this.layerRenderTimes.entrySet()) {
            String key = entry.getKey();
            C1904340zXx value = entry.getValue();
            int i = value.LIZIZ;
            if (i == 0) {
                f = 0.0f;
            } else {
                f = value.LIZ / i;
            }
            arrayList.add(new Pair(key, Float.valueOf(f)));
        }
        Collections.sort(arrayList, this.floatComparator);
        return arrayList;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setOnlyEnabledRecord(boolean z) {
        this.onlyEnabledSaveFrame = z;
    }

    public void addFrameListener(InterfaceC1904290zXs interfaceC1904290zXs) {
        this.frameListeners.add(interfaceC1904290zXs);
    }

    public void removeFrameListener(InterfaceC1904290zXs interfaceC1904290zXs) {
        if (C2368421Hgj.LIZJ.LIZ) {
            this.frameListeners.remove(interfaceC1904290zXs);
        } else {
            this.frameListeners.add(interfaceC1904290zXs);
        }
    }

    public void recordRenderTime(String str, float f) {
        boolean z = this.enabled;
        if (!z && !this.onlyEnabledSaveFrame) {
            return;
        }
        if (!this.onlyEnabledSaveFrame || z) {
            C1904340zXx c1904340zXx = this.layerRenderTimes.get(str);
            if (c1904340zXx == null) {
                c1904340zXx = new C1904340zXx();
                this.layerRenderTimes.put(str, c1904340zXx);
            }
            float f2 = c1904340zXx.LIZ + f;
            c1904340zXx.LIZ = f2;
            int i = c1904340zXx.LIZIZ + 1;
            c1904340zXx.LIZIZ = i;
            if (i == Integer.MAX_VALUE) {
                c1904340zXx.LIZ = f2 / 2.0f;
                c1904340zXx.LIZIZ = 1073741823;
            }
        }
        if (str.equals("__container")) {
            Iterator<InterfaceC1904290zXs> it = this.frameListeners.iterator();
            while (it.hasNext()) {
                it.next().LIZ(f);
            }
        }
    }
}
