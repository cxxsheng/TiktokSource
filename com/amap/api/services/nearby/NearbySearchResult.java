package com.amap.api.services.nearby;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes40.dex */
public class NearbySearchResult {
    public List<NearbyInfo> a = new ArrayList();
    public int b = 0;

    public List<NearbyInfo> getNearbyInfoList() {
        return this.a;
    }

    public int getTotalNum() {
        return this.b;
    }

    public void setNearbyInfoList(List<NearbyInfo> list) {
        this.a = list;
        this.b = list.size();
    }
}
