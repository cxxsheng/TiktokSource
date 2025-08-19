package X;

import com.bytedance.android.livehostapi.business.depend.publish.MatchRecordStatus;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0UZZ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UZZ {
    public static final Set<InterfaceC778510UZa> LIZ = new LinkedHashSet();

    public static void LIZ(MatchRecordStatus matchRecordStatus, int i, String str) {
        Set<InterfaceC778510UZa> set;
        if (matchRecordStatus != null) {
            int i2 = C774840UKx.LIZ[matchRecordStatus.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5 && (set = LIZ) != null) {
                                Iterator<InterfaceC778510UZa> it = set.iterator();
                                while (it.hasNext()) {
                                    it.next().LJLJLLL(i, str);
                                }
                                return;
                            }
                            return;
                        }
                        Set<InterfaceC778510UZa> set2 = LIZ;
                        if (set2 != null) {
                            Iterator<InterfaceC778510UZa> it2 = set2.iterator();
                            while (it2.hasNext()) {
                                it2.next().onSuccess(str);
                            }
                            return;
                        }
                        return;
                    }
                    Set<InterfaceC778510UZa> set3 = LIZ;
                    if (set3 != null) {
                        Iterator<InterfaceC778510UZa> it3 = set3.iterator();
                        while (it3.hasNext()) {
                            it3.next().dg();
                        }
                        return;
                    }
                    return;
                }
                Set<InterfaceC778510UZa> set4 = LIZ;
                if (set4 != null) {
                    Iterator<InterfaceC778510UZa> it4 = set4.iterator();
                    while (it4.hasNext()) {
                        it4.next().onFail(str);
                    }
                    return;
                }
                return;
            }
            Set<InterfaceC778510UZa> set5 = LIZ;
            if (set5 != null) {
                Iterator<InterfaceC778510UZa> it5 = set5.iterator();
                while (it5.hasNext()) {
                    it5.next().D3(str);
                }
            }
        }
    }
}
