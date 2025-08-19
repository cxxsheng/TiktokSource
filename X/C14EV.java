package X;

import com.ss.ugc.aweme.BtnData;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14EV, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14EV {
    public static Pair LIZ(CommonBtnBasicInfoStruct commonBtnBasicInfoStruct) {
        Object next;
        String str;
        Object next2;
        String str2 = null;
        if (commonBtnBasicInfoStruct == null) {
            C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "getButtonDataTabAndComponentId data == null");
            return null;
        }
        List<BtnData> list = commonBtnBasicInfoStruct.btnDatas;
        if (list == null) {
            C1AS2.LIZIZ.LIZLLL("TabLandGuidePresenter", "getButtonDataTabAndComponentId btnDataList == null");
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((BtnData) next).key, "target_tab_id")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        BtnData btnData = (BtnData) next;
        if (btnData != null) {
            str = btnData.value;
        } else {
            str = null;
        }
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (Intrinsics.areEqual(((BtnData) next2).key, "component_id")) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        BtnData btnData2 = (BtnData) next2;
        if (btnData2 != null) {
            str2 = btnData2.value;
        }
        return TuplesKt.to(str, str2);
    }
}
