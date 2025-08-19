package X;

import com.coremedia.iso.boxes.FreeBox;
import com.ss.android.ugc.aweme.entertainment.util.EntertainmentConst$EntRightType;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1695230u6g extends AbstractC1694160u4x {
    public AbstractC1695230u6g(InterfaceC1694180u4z interfaceC1694180u4z) {
        super(interfaceC1694180u4z);
    }

    public final String LJ(C1695330u6q c1695330u6q) {
        C1695250u6i c1695250u6i;
        List<C960000ayp> list;
        C1695480u75 c1695480u75;
        C1695240u6h c1695240u6h;
        C1695360u6t c1695360u6t;
        if (c1695330u6q != null && (c1695480u75 = c1695330u6q.LJIIIZ) != null && (c1695240u6h = c1695480u75.LJFF) != null && (c1695360u6t = c1695240u6h.LIZ) != null && c1695360u6t.LIZ) {
            return "limit_free";
        }
        if (Intrinsics.areEqual(LIZ(), "lock")) {
            return "lock";
        }
        Integer numValueOf = null;
        if (c1695330u6q != null && (c1695250u6i = c1695330u6q.LJIIJJI) != null && (list = c1695250u6i.LIZ) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C960000ayp) obj).LIZIZ == 1) {
                    arrayList.add(obj);
                }
            }
            C960000ayp c960000ayp = (C960000ayp) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            if (c960000ayp != null) {
                numValueOf = Integer.valueOf(c960000ayp.LIZ);
            }
        }
        int value = EntertainmentConst$EntRightType.IAA.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            return "iaa";
        }
        int value2 = EntertainmentConst$EntRightType.IAP.getValue();
        if (numValueOf != null && numValueOf.intValue() == value2) {
            return "pany";
        }
        int value3 = EntertainmentConst$EntRightType.VMEMBER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value3) {
            return "vmember";
        }
        int value4 = EntertainmentConst$EntRightType.PLAY_AHEAD.getValue();
        if (numValueOf != null && numValueOf.intValue() == value4) {
            return "play_ahead";
        }
        return FreeBox.TYPE;
    }
}
