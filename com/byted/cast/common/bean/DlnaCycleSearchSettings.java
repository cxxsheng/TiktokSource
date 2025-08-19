package com.byted.cast.common.bean;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public class DlnaCycleSearchSettings {
    public int cycleSearchCount;
    public int cycleSearchInterval;
    public boolean enableCycleSearch;

    public int getCycleSearchCount() {
        return this.cycleSearchCount;
    }

    public int getCycleSearchInterval() {
        return this.cycleSearchInterval;
    }

    public boolean isEnableCycleSearch() {
        return this.enableCycleSearch;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DlnaCycleSearchSettings{enableCycleSearch=");
        sb.append(this.enableCycleSearch);
        sb.append(", cycleSearchInterval=");
        sb.append(this.cycleSearchInterval);
        sb.append(", cycleSearchCount=");
        sb.append(this.cycleSearchCount);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCycleSearchCount(int i) {
        this.cycleSearchCount = i;
    }

    public void setCycleSearchInterval(int i) {
        this.cycleSearchInterval = i;
    }

    public void setEnableCycleSearch(boolean z) {
        this.enableCycleSearch = z;
    }
}
