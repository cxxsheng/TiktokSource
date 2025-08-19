package com.bytedance.android.livesdk.interactivity.interactive.dialog;

import X.C1607570rpI;
import X.C1607840rpj;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes27.dex */
public final class SkinSelection {
    public String LIZ = "";
    public String LIZIZ = "";
    public Set<String> LIZJ = new LinkedHashSet();
    public DressType LIZLLL = DressType.UNKNOWN;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class DressType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DressType[] $VALUES;
        public static final DressType BADGE;
        public static final DressType SKIN;
        public static final DressType UNKNOWN;

        public static EnumEntries<DressType> getEntries() {
            return $ENTRIES;
        }

        public static DressType[] values() {
            return (DressType[]) $VALUES.clone();
        }

        static {
            DressType dressType = new DressType("UNKNOWN", 0);
            UNKNOWN = dressType;
            DressType dressType2 = new DressType("SKIN", 1);
            SKIN = dressType2;
            DressType dressType3 = new DressType("BADGE", 2);
            BADGE = dressType3;
            DressType[] dressTypeArr = {dressType, dressType2, dressType3};
            $VALUES = dressTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dressTypeArr);
        }

        public static DressType valueOf(String str) {
            return (DressType) Enum.valueOf(DressType.class, str);
        }

        public DressType(String str, int i) {
        }
    }

    public final boolean LIZ(DataCenter dataCenter) {
        Set<String> set;
        if (!CollectionUtils.isEmpty(this.LIZJ) && (set = this.LIZJ) != null && (!(set instanceof Collection) || !set.isEmpty())) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (!C1607570rpI.LIZJ(dataCenter, (String) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void LIZIZ(DataCenter dataCenter) {
        C1607840rpj c1607840rpjLJIIIIZZ = C1607570rpI.LJIIIIZZ(dataCenter);
        Set<String> linkedHashSet = this.LIZJ;
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
        }
        this.LIZJ = linkedHashSet;
        linkedHashSet.clear();
        if (c1607840rpjLJIIIIZZ != null) {
            List<VSMsgBoardDress> listLIZ = c1607840rpjLJIIIIZZ.LIZ();
            if (listLIZ != null) {
                for (VSMsgBoardDress vSMsgBoardDress : listLIZ) {
                    if (String.valueOf(vSMsgBoardDress.dressId).equals(this.LIZIZ) || String.valueOf(vSMsgBoardDress.dressId).equals(this.LIZ)) {
                        String strValueOf = String.valueOf(vSMsgBoardDress.entityId);
                        Set<String> set = this.LIZJ;
                        if (set != null) {
                            set.add(strValueOf);
                        }
                    }
                }
            }
            List<VSMsgBoardDress> listLIZJ = c1607840rpjLJIIIIZZ.LIZJ();
            if (listLIZJ != null) {
                for (VSMsgBoardDress vSMsgBoardDress2 : listLIZJ) {
                    if (String.valueOf(vSMsgBoardDress2.dressId).equals(this.LIZIZ) || String.valueOf(vSMsgBoardDress2.dressId).equals(this.LIZ)) {
                        String strValueOf2 = String.valueOf(vSMsgBoardDress2.entityId);
                        Set<String> set2 = this.LIZJ;
                        if (set2 != null) {
                            set2.add(strValueOf2);
                        }
                    }
                }
            }
        }
    }
}
