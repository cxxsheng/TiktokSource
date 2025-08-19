package X;

import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358730DvA extends AbstractC362200E1v {
    public final CartViewModel LIZ;
    public final C360930Dyi LIZIZ;

    @Override // X.AbstractC362200E1v
    public final void LIZLLL() {
        this.LIZIZ.LIZIZ.LIZJ.clear();
    }

    @Override // X.AbstractC362200E1v
    public final void LJ() {
        this.LIZIZ.LIZIZ.LIZLLL.clear();
        this.LIZIZ.LIZIZ.LIZJ.clear();
    }

    @Override // X.AbstractC362200E1v
    public final void LIZJ(C357680DtT modifier) {
        Map<String, Object> mapLJI;
        C358740DvB c358740DvB;
        InterfaceC363410E6m nodeInfo;
        NodeData nodeData;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        String strLIZ = modifier.LIZ();
        C0E6Y c0e6y = modifier.LIZ;
        if (c0e6y != null && (nodeInfo = c0e6y.getNodeInfo()) != null && (nodeData = nodeInfo.getNodeData()) != null) {
            mapLJI = nodeData.LJI();
        } else {
            mapLJI = null;
        }
        if (strLIZ != null && mapLJI != null && (c358740DvB = this.LIZ.a) != null) {
            c358740DvB.LIZIZ.put(strLIZ, MapsKt__MapsKt.toMutableMap(mapLJI));
        }
    }

    @Override // X.AbstractC362200E1v
    public final void LIZIZ(C357680DtT modifier) {
        String strLJIJ;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        C0E6Y c0e6y = modifier.LIZ;
        String str = null;
        if (c0e6y != null && (strLJIJ = c0e6y.LJIJ()) != null) {
            int iHashCode = strLJIJ.hashCode();
            if (iHashCode != -397099026) {
                if (iHashCode != 287836899) {
                    if (iHashCode != 1014047840 || !strLJIJ.equals("product_card")) {
                        return;
                    }
                } else {
                    if (!strLJIJ.equals("cart_header_card")) {
                        return;
                    }
                    C358740DvB c358740DvB = this.LIZ.a;
                    if (c358740DvB != null) {
                        str = c358740DvB.LIZ;
                    }
                    modifier.LIZJ(str, "padding_top");
                    modifier.LIZJ(Boolean.valueOf(!this.LIZIZ.LIZIZ.LJFF), "is_xtab");
                    return;
                }
            } else if (!strLJIJ.equals("srp_product_card")) {
                return;
            }
            C358740DvB c358740DvB2 = this.LIZ.a;
            if (c358740DvB2 == null) {
                return;
            }
            Map map = (Map) ((LinkedHashMap) c358740DvB2.LIZIZ).get(modifier.LIZ());
            if (map == null) {
                return;
            }
            for (Map.Entry entry : map.entrySet()) {
                modifier.LIZJ(entry.getValue(), (String) entry.getKey());
            }
        }
    }

    public C358730DvA(C360930Dyi objectContainer, CartViewModel cartVM) {
        Intrinsics.checkNotNullParameter(cartVM, "cartVM");
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZ = cartVM;
        this.LIZIZ = objectContainer;
    }
}
