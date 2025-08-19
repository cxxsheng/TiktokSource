package com.bytedance.android.ec.hybrid.list.entity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECExposureDataVO implements Cloneable {
    public String a;
    public Map<String, Object> b;
    public List<ECParamsFromClientVO> c;
    public Map<String, Object> d;
    public ECHybridListItemVO e;
    public String f;
    public String g;
    public Integer h;
    public boolean i = true;

    public final String getEventName() {
        return this.a;
    }

    public final Map<String, Object> getExtra() {
        return this.d;
    }

    public final Map<String, Object> getParams() {
        return this.b;
    }

    public final List<ECParamsFromClientVO> getParamsFromClient() {
        return this.c;
    }

    public final Map<String, Object> LIZIZ() {
        Object obj;
        String strLIZIZ;
        Map<String, Object> map;
        Map<String, Object> map2 = this.b;
        String str = null;
        if (map2 != null && (obj = map2.get("recommend_info")) != null) {
            if (obj instanceof String) {
                str = (String) obj;
            }
            if (str == null || str.length() == 0) {
                if (!this.i) {
                    return this.b;
                }
                this.i = false;
                ECHybridListItemVO eCHybridListItemVO = this.e;
                if (eCHybridListItemVO != null && (strLIZIZ = eCHybridListItemVO.LIZIZ()) != null && (map = this.b) != null) {
                    map.put("recommend_info", strLIZIZ);
                }
                return this.b;
            }
        }
        return this.b;
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final ECExposureDataVO clone() {
        ECExposureDataVO eCExposureDataVO = new ECExposureDataVO();
        eCExposureDataVO.a = this.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> map = this.b;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        eCExposureDataVO.b = linkedHashMap;
        ArrayList arrayList = new ArrayList();
        List<ECParamsFromClientVO> list = this.c;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ECParamsFromClientVO) it.next()).clone());
            }
        }
        eCExposureDataVO.c = arrayList;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map<String, Object> map2 = this.d;
        if (map2 != null) {
            for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        eCExposureDataVO.d = linkedHashMap2;
        eCExposureDataVO.f = this.f;
        eCExposureDataVO.g = this.g;
        eCExposureDataVO.h = this.h;
        return eCExposureDataVO;
    }
}
