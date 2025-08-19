package X;

import com.bytedance.android.shopping.anchorv4.dto.ComponentSize;
import com.bytedance.android.shopping.anchorv4.dto.ConfigModel;
import com.bytedance.android.shopping.anchorv4.dto.LynxElement;
import com.bytedance.android.shopping.anchorv4.dto.PendantContainer;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantGravity;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.State;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Coh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329240Coh {
    public static PendantContainerVO LIZJ(PendantContainer pendantContainer) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        LynxElementVO lynxElementVOLIZ;
        LynxElementVO lynxElementVOLIZ2;
        LynxElementVO lynxElementVOLIZ3;
        LynxElementVO lynxElementVOLIZ4;
        ArrayList arrayList4 = null;
        if (pendantContainer == null) {
            return null;
        }
        List<LynxElement> leftBottom = pendantContainer.getLeftBottom();
        if (leftBottom != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(leftBottom, 10));
            for (LynxElement lynxElement : leftBottom) {
                if (lynxElement == null) {
                    lynxElementVOLIZ4 = null;
                } else {
                    C329240Coh c329240Coh = PendantContainerVO.Companion;
                    PendantGravity pendantGravity = PendantGravity.BOTTOM_START;
                    c329240Coh.getClass();
                    lynxElementVOLIZ4 = LIZ(lynxElement, pendantGravity);
                }
                arrayList.add(lynxElementVOLIZ4);
            }
        } else {
            arrayList = null;
        }
        List<LynxElement> topRight = pendantContainer.getTopRight();
        if (topRight != null) {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(topRight, 10));
            for (LynxElement lynxElement2 : topRight) {
                if (lynxElement2 == null) {
                    lynxElementVOLIZ3 = null;
                } else {
                    C329240Coh c329240Coh2 = PendantContainerVO.Companion;
                    PendantGravity pendantGravity2 = PendantGravity.TOP_RIGHT;
                    c329240Coh2.getClass();
                    lynxElementVOLIZ3 = LIZ(lynxElement2, pendantGravity2);
                }
                arrayList2.add(lynxElementVOLIZ3);
            }
        } else {
            arrayList2 = null;
        }
        List<LynxElement> topLeft = pendantContainer.getTopLeft();
        if (topLeft != null) {
            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(topLeft, 10));
            for (LynxElement lynxElement3 : topLeft) {
                if (lynxElement3 == null) {
                    lynxElementVOLIZ2 = null;
                } else {
                    C329240Coh c329240Coh3 = PendantContainerVO.Companion;
                    PendantGravity pendantGravity3 = PendantGravity.TOP_LEFT;
                    c329240Coh3.getClass();
                    lynxElementVOLIZ2 = LIZ(lynxElement3, pendantGravity3);
                }
                arrayList3.add(lynxElementVOLIZ2);
            }
        } else {
            arrayList3 = null;
        }
        List<LynxElement> rightBottom = pendantContainer.getRightBottom();
        if (rightBottom != null) {
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(rightBottom, 10));
            for (LynxElement lynxElement4 : rightBottom) {
                if (lynxElement4 == null) {
                    lynxElementVOLIZ = null;
                } else {
                    C329240Coh c329240Coh4 = PendantContainerVO.Companion;
                    PendantGravity pendantGravity4 = PendantGravity.BOTTOM_END;
                    c329240Coh4.getClass();
                    lynxElementVOLIZ = LIZ(lynxElement4, pendantGravity4);
                }
                arrayList5.add(lynxElementVOLIZ);
            }
            arrayList4 = arrayList5;
        }
        return new PendantContainerVO(arrayList, arrayList4, arrayList2, arrayList3);
    }

    public static final boolean LIZIZ(LynxElementVO lynxElementVO, List<LynxElementVO> list) {
        ConfigModel config;
        String anchorContainer;
        if (lynxElementVO == null || (config = lynxElementVO.getConfig()) == null || (anchorContainer = config.getAnchorContainer()) == null || anchorContainer.length() <= 0) {
            return true;
        }
        ((ArrayList) list).add(lynxElementVO);
        return false;
    }

    public static LynxElementVO LIZ(LynxElement lynxElement, PendantGravity pendantGravity) {
        Integer type;
        Integer size;
        Integer type2;
        String schema = lynxElement.getSchema();
        String megaData = lynxElement.getMegaData();
        Map<String, Object> queryData = lynxElement.getQueryData();
        ComponentSize width = lynxElement.getWidth();
        Integer size2 = null;
        if (width != null) {
            type = width.getType();
        } else {
            type = null;
        }
        ComponentSize width2 = lynxElement.getWidth();
        if (width2 != null) {
            size = width2.getSize();
        } else {
            size = null;
        }
        C319930CZg c319930CZg = new C319930CZg(type, size);
        ComponentSize height = lynxElement.getHeight();
        if (height != null) {
            type2 = height.getType();
        } else {
            type2 = null;
        }
        ComponentSize height2 = lynxElement.getHeight();
        if (height2 != null) {
            size2 = height2.getSize();
        }
        return new LynxElementVO(schema, megaData, queryData, c319930CZg, new C319930CZg(type2, size2), lynxElement.getLynxId(), lynxElement.getBottomMargin(), lynxElement.getLeftMargin(), lynxElement.getRightMargin(), lynxElement.getTopMargin(), lynxElement.getLocation(), pendantGravity, lynxElement.getConfig(), 0, 0, 0, 0, State.NORMAL);
    }

    public static List LIZLLL(List list, List removeList) {
        String schema;
        Intrinsics.checkNotNullParameter(removeList, "removeList");
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = removeList.iterator();
        while (it.hasNext()) {
            LynxElementVO lynxElementVO = (LynxElementVO) it.next();
            if (lynxElementVO != null && (schema = lynxElementVO.getSchema()) != null) {
                linkedHashSet.add(schema);
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            LynxElementVO lynxElementVO2 = (LynxElementVO) it2.next();
            if (lynxElementVO2 == null || lynxElementVO2.getSchema() == null || !linkedHashSet.contains(lynxElementVO2.getSchema())) {
                arrayList.add(lynxElementVO2);
            }
        }
        return arrayList;
    }
}
