package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.IToolBarExclusionComponent;
import com.bytedance.android.livesdk.message.model.ToolBarControlMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07La, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1888307La {
    public static final C1888507Lc LIZ(ToolBarControlMessage toolBarControlMessage) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(toolBarControlMessage, "<this>");
        C1888507Lc c1888507Lc = new C1888507Lc();
        c1888507Lc.LIZ = toolBarControlMessage.componentType;
        String str = "";
        if (!TextUtils.isEmpty(toolBarControlMessage.text)) {
            String str2 = toolBarControlMessage.text;
            if (str2 == null) {
                str2 = "";
            }
            c1888507Lc.LIZIZ = str2;
        }
        if (!TextUtils.isEmpty(toolBarControlMessage.schema)) {
            String str3 = toolBarControlMessage.schema;
            if (str3 == null) {
                str3 = "";
            }
            c1888507Lc.LJ = str3;
        }
        c1888507Lc.LIZJ = toolBarControlMessage.icon;
        String str4 = toolBarControlMessage.extraData;
        if (str4 != null) {
            str = str4;
        }
        c1888507Lc.LIZLLL = str;
        c1888507Lc.LJFF = toolBarControlMessage.groupId;
        c1888507Lc.LJIIJJI.LIZIZ = true;
        c1888507Lc.LJI = toolBarControlMessage.showType;
        List<IToolBarExclusionComponent> list = toolBarControlMessage.lowList;
        ArrayList arrayList2 = null;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (IToolBarExclusionComponent iToolBarExclusionComponent : list) {
                Intrinsics.checkNotNull(iToolBarExclusionComponent);
                Object obj = new Object() { // from class: X.07Lb
                };
                iToolBarExclusionComponent.getId();
                iToolBarExclusionComponent.getAnchorOpType();
                iToolBarExclusionComponent.getAudienceOpType();
                arrayList.add(obj);
            }
        } else {
            arrayList = null;
        }
        c1888507Lc.LJIIJ = arrayList;
        List<IToolBarExclusionComponent> list2 = toolBarControlMessage.highList;
        if (list2 != null) {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (IToolBarExclusionComponent iToolBarExclusionComponent2 : list2) {
                Intrinsics.checkNotNull(iToolBarExclusionComponent2);
                Object obj2 = new Object() { // from class: X.07Lb
                };
                iToolBarExclusionComponent2.getId();
                iToolBarExclusionComponent2.getAnchorOpType();
                iToolBarExclusionComponent2.getAudienceOpType();
                arrayList2.add(obj2);
            }
        }
        c1888507Lc.LJIIIZ = arrayList2;
        return c1888507Lc;
    }
}
