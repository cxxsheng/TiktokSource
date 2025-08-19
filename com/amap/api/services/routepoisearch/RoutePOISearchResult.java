package com.amap.api.services.routepoisearch;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class RoutePOISearchResult {
    public List<RoutePOIItem> a;
    public RoutePOISearchQuery b;

    public RoutePOISearchQuery getQuery() {
        return this.b;
    }

    public List<RoutePOIItem> getRoutePois() {
        return this.a;
    }

    public RoutePOISearchResult(ArrayList<RoutePOIItem> arrayList, RoutePOISearchQuery routePOISearchQuery) {
        new ArrayList();
        this.a = arrayList;
        this.b = routePOISearchQuery;
    }
}
