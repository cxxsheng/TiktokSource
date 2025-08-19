package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopStyle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("hp_pintop_config_v2")
/* renamed from: X.0Cas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320670Cas {
    public static final C320670Cas LIZ = new C320670Cas();

    @Group("置顶组件配置v2")
    public static C809802zF LIZIZ;
    public static Map<String, C320780Cb3> LIZJ;

    public final Map<String, C320780Cb3> LIZ() {
        C809802zF c809802zFLIZIZ;
        boolean z;
        boolean z2;
        synchronized (this) {
            c809802zFLIZIZ = LIZIZ;
            if (c809802zFLIZIZ == null) {
                c809802zFLIZIZ = (C809802zF) ABManager.getInstance().getValueSafely(true, "hp_pintop_config_v2", 31744, C809802zF.class, LIZIZ);
                if (c809802zFLIZIZ != null) {
                    List<C320780Cb3> listLIZ = c809802zFLIZIZ.LIZ();
                    if (listLIZ != null && !listLIZ.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!(!z)) {
                        c809802zFLIZIZ = null;
                    }
                    if (c809802zFLIZIZ == null) {
                    }
                    LIZIZ = c809802zFLIZIZ;
                }
                c809802zFLIZIZ = LIZIZ();
                LIZIZ = c809802zFLIZIZ;
            }
        }
        if (c809802zFLIZIZ == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<C320780Cb3> listLIZ2 = c809802zFLIZIZ.LIZ();
        if (listLIZ2 != null) {
            for (C320780Cb3 c320780Cb3 : listLIZ2) {
                String strLIZJ = c320780Cb3.LIZJ();
                if (strLIZJ != null && strLIZJ.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    linkedHashMap.put(strLIZJ, c320780Cb3);
                }
            }
        }
        if (!(!linkedHashMap.isEmpty())) {
            return null;
        }
        return linkedHashMap;
    }

    public static C809802zF LIZIZ() {
        C297000Bdn c297000Bdn;
        List<C0CY6> listLIZIZ;
        synchronized (C320690Cau.LIZ) {
            c297000Bdn = C320690Cau.LIZIZ;
            if (c297000Bdn == null) {
                Object valueSafely = ABManager.getInstance().getValueSafely(true, "hp_pintop_config", 31744, C297000Bdn.class, C320690Cau.LIZIZ);
                C320690Cau.LIZIZ = (C297000Bdn) valueSafely;
                c297000Bdn = (C297000Bdn) valueSafely;
                if (c297000Bdn == null) {
                    return null;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        List<C0CY9> listLIZ = c297000Bdn.LIZ();
        if (listLIZ != null) {
            for (C0CY9 c0cy9 : listLIZ) {
                String strLIZJ = c0cy9.LIZJ();
                if (strLIZJ != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    if (Intrinsics.areEqual(c0cy9.LIZLLL(), "common_snackbar")) {
                        C0CY8 c0cy8LIZ = c0cy9.LIZ();
                        if (c0cy8LIZ != null) {
                            arrayList2.add(new C1BYM(c0cy8LIZ.LIZIZ(), PinTopStyle.NORMAL_SNACK_BAR.getStrValue(), MapsKt__MapsKt.mapOf(TuplesKt.to("stay_time", c0cy8LIZ.LIZ()), TuplesKt.to("trigger_time", c0cy8LIZ.LIZJ())), null));
                        }
                    } else if (Intrinsics.areEqual(c0cy9.LIZLLL(), "custom_snackbar") && (listLIZIZ = c0cy9.LIZIZ()) != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj : listLIZIZ) {
                            if (hashSet.add(((C0CY6) obj).LIZIZ())) {
                                arrayList4.add(obj);
                            }
                        }
                        Iterator it = arrayList4.iterator();
                        while (it.hasNext()) {
                            C0CY6 c0cy6 = (C0CY6) it.next();
                            arrayList3.add(new C1BYM(c0cy6.LIZIZ(), PinTopStyle.NORMAL_SNACK_BAR.getStrValue(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("stay_time", c0cy6.LIZ())), null));
                        }
                    }
                    if (!(!arrayList3.isEmpty())) {
                        arrayList3 = null;
                    }
                    if (!(!arrayList2.isEmpty())) {
                        arrayList2 = null;
                    }
                    arrayList.add(new C320780Cb3(strLIZJ, arrayList3, arrayList2));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            return new C809802zF(arrayList);
        }
        return null;
    }
}
