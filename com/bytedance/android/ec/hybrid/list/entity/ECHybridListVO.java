package com.bytedance.android.ec.hybrid.list.entity;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridListVO implements Cloneable {
    public Map<String, String> extra;
    public HashMap<String, ECHybridListItemConfig> itemConfigs;
    public ECHybridListStyleVO listStyle;
    public ArrayList<ECHybridListSectionVO> sections;

    public static final class ECHybridListItemConfig implements Cloneable {
        public ECHybridListLynxItemConfigVO a;
        public Function1<? super Map<String, ? extends Object>, Unit> b;

        public ECHybridListItemConfig() {
            this(null, null, 3, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ECHybridListItemConfig)) {
                return false;
            }
            ECHybridListItemConfig eCHybridListItemConfig = (ECHybridListItemConfig) obj;
            return Intrinsics.areEqual(this.a, eCHybridListItemConfig.a) && Intrinsics.areEqual(this.b, eCHybridListItemConfig.b);
        }

        public final int hashCode() {
            ECHybridListLynxItemConfigVO eCHybridListLynxItemConfigVO = this.a;
            int iHashCode = (eCHybridListLynxItemConfigVO == null ? 0 : eCHybridListLynxItemConfigVO.hashCode()) * 31;
            Function1<? super Map<String, ? extends Object>, Unit> function1 = this.b;
            return iHashCode + (function1 != null ? function1.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECHybridListItemConfig(lynxConfig=");
            sb.append(this.a);
            sb.append(", monitorExtraDataAction=");
            sb.append(this.b);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final ECHybridListLynxItemConfigVO getLynxConfig() {
            return this.a;
        }

        public final Object clone() {
            ECHybridListLynxItemConfigVO eCHybridListLynxItemConfigVOLIZ = null;
            ECHybridListItemConfig eCHybridListItemConfig = new ECHybridListItemConfig(null, null, 3, null);
            ECHybridListLynxItemConfigVO eCHybridListLynxItemConfigVO = this.a;
            if (eCHybridListLynxItemConfigVO != null) {
                eCHybridListLynxItemConfigVOLIZ = eCHybridListLynxItemConfigVO.clone();
            }
            eCHybridListItemConfig.a = eCHybridListLynxItemConfigVOLIZ;
            return eCHybridListItemConfig;
        }

        public final void setLynxConfig(ECHybridListLynxItemConfigVO eCHybridListLynxItemConfigVO) {
            this.a = eCHybridListLynxItemConfigVO;
        }

        public ECHybridListItemConfig(ECHybridListLynxItemConfigVO eCHybridListLynxItemConfigVO, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            eCHybridListLynxItemConfigVO = (i & 1) != 0 ? null : eCHybridListLynxItemConfigVO;
            function1 = (i & 2) != 0 ? null : function1;
            this.a = eCHybridListLynxItemConfigVO;
            this.b = function1;
        }
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final HashMap<String, ECHybridListItemConfig> getItemConfigs() {
        return this.itemConfigs;
    }

    public final ECHybridListStyleVO getListStyle() {
        return this.listStyle;
    }

    public final ArrayList<ECHybridListSectionVO> getSections() {
        return this.sections;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public ECHybridListVO m262clone() {
        ECHybridListStyleVO eCHybridListStyleVOClone;
        ECHybridListLynxItemConfigVO eCHybridListLynxItemConfigVOLIZ;
        ECHybridListVO eCHybridListVO = new ECHybridListVO();
        ECHybridListStyleVO eCHybridListStyleVO = this.listStyle;
        Map<String, String> map = null;
        if (eCHybridListStyleVO != null) {
            eCHybridListStyleVOClone = eCHybridListStyleVO.clone();
        } else {
            eCHybridListStyleVOClone = null;
        }
        eCHybridListVO.listStyle = eCHybridListStyleVOClone;
        HashMap<String, ECHybridListItemConfig> map2 = new HashMap<>();
        HashMap<String, ECHybridListItemConfig> map3 = this.itemConfigs;
        if (map3 != null) {
            for (Map.Entry<String, ECHybridListItemConfig> entry : map3.entrySet()) {
                String key = entry.getKey();
                ECHybridListItemConfig value = entry.getValue();
                value.getClass();
                ECHybridListItemConfig eCHybridListItemConfig = new ECHybridListItemConfig(null, null, 3, null);
                ECHybridListLynxItemConfigVO eCHybridListLynxItemConfigVO = value.a;
                if (eCHybridListLynxItemConfigVO != null) {
                    eCHybridListLynxItemConfigVOLIZ = eCHybridListLynxItemConfigVO.clone();
                } else {
                    eCHybridListLynxItemConfigVOLIZ = null;
                }
                eCHybridListItemConfig.a = eCHybridListLynxItemConfigVOLIZ;
                map2.put(key, eCHybridListItemConfig);
            }
        }
        eCHybridListVO.itemConfigs = map2;
        ArrayList<ECHybridListSectionVO> arrayList = new ArrayList<>();
        ArrayList<ECHybridListSectionVO> arrayList2 = this.sections;
        if (arrayList2 != null) {
            Iterator<ECHybridListSectionVO> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().m261clone());
            }
        }
        eCHybridListVO.sections = arrayList;
        Map<String, String> map4 = this.extra;
        if (map4 != null) {
            map = MapsKt__MapsKt.toMap(map4);
        }
        eCHybridListVO.extra = map;
        return eCHybridListVO;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setItemConfigs(HashMap<String, ECHybridListItemConfig> map) {
        this.itemConfigs = map;
    }

    public final void setListStyle(ECHybridListStyleVO eCHybridListStyleVO) {
        this.listStyle = eCHybridListStyleVO;
    }

    public final void setSections(ArrayList<ECHybridListSectionVO> arrayList) {
        this.sections = arrayList;
    }
}
