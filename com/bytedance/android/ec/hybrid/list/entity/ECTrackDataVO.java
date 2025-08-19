package com.bytedance.android.ec.hybrid.list.entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECTrackDataVO implements Cloneable {
    public HashMap<String, Object> a;
    public HashMap<String, Object> b;
    public List<ECExposureDataVO> c;
    public Map<String, ? extends Object> d;
    public List<ECExposureDataVO> e;
    public Map<String, ? extends Object> f;
    public List<ECExposureDataVO> g;
    public String h;

    public final List<ECExposureDataVO> getExposureData() {
        return this.c;
    }

    public final HashMap<String, Object> getTrackCommonData() {
        return this.b;
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final ECTrackDataVO clone() {
        ECTrackDataVO eCTrackDataVO = new ECTrackDataVO();
        HashMap<String, Object> map = new HashMap<>();
        HashMap<String, Object> map2 = this.a;
        if (map2 != null) {
            map.putAll(map2);
        }
        eCTrackDataVO.a = map;
        HashMap<String, Object> map3 = new HashMap<>();
        HashMap<String, Object> map4 = this.b;
        if (map4 != null) {
            for (Map.Entry<String, Object> entry : map4.entrySet()) {
                map3.put(entry.getKey(), entry.getValue());
            }
        }
        eCTrackDataVO.b = map3;
        ArrayList arrayList = new ArrayList();
        List<ECExposureDataVO> list = this.c;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ECExposureDataVO) it.next()).clone());
            }
        }
        eCTrackDataVO.c = arrayList;
        HashMap map5 = new HashMap();
        Map<String, ? extends Object> map6 = this.d;
        if (map6 != null) {
            for (Map.Entry<String, ? extends Object> entry2 : map6.entrySet()) {
                map5.put(entry2.getKey(), entry2.getValue());
            }
        }
        eCTrackDataVO.d = map5;
        ArrayList arrayList2 = new ArrayList();
        List<ECExposureDataVO> list2 = this.e;
        if (list2 != null) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ECExposureDataVO) it2.next()).clone());
            }
        }
        eCTrackDataVO.e = arrayList2;
        HashMap map7 = new HashMap();
        Map<String, ? extends Object> map8 = this.f;
        if (map8 != null) {
            for (Map.Entry<String, ? extends Object> entry3 : map8.entrySet()) {
                map7.put(entry3.getKey(), entry3.getValue());
            }
        }
        eCTrackDataVO.f = map7;
        ArrayList arrayList3 = new ArrayList();
        List<ECExposureDataVO> list3 = this.g;
        if (list3 != null) {
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((ECExposureDataVO) it3.next()).clone());
            }
        }
        eCTrackDataVO.g = arrayList3;
        eCTrackDataVO.h = this.h;
        return eCTrackDataVO;
    }
}
