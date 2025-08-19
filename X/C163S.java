package X;

import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.163S, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C163S {
    public static Map LIZ(DitoViewModel viewModel) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        int iIntValue;
        String string7;
        String string8;
        String string9;
        Integer num;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C163R c163r = new C163R();
        Object obj = viewModel.z.get("page_key");
        String string10 = null;
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        c163r.LIZIZ = string;
        Object obj2 = viewModel.z.get("is_profile_explore_style");
        if (obj2 != null) {
            string2 = obj2.toString();
        } else {
            string2 = null;
        }
        c163r.LJIIJJI = string2;
        Object obj3 = viewModel.z.get("selectorType1");
        if (obj3 != null) {
            string3 = obj3.toString();
        } else {
            string3 = null;
        }
        c163r.LJFF = string3;
        Object obj4 = viewModel.z.get("selectorType2");
        if (obj4 != null) {
            string4 = obj4.toString();
        } else {
            string4 = null;
        }
        c163r.LJI = string4;
        Object obj5 = viewModel.z.get("selectorType2V2");
        if (obj5 != null) {
            string5 = obj5.toString();
        } else {
            string5 = null;
        }
        c163r.LJII = string5;
        Object obj6 = viewModel.z.get("selectorTypeCode");
        if (obj6 != null) {
            string6 = obj6.toString();
        } else {
            string6 = null;
        }
        c163r.LJIIIIZZ = string6;
        Object obj7 = viewModel.z.get("sort_type");
        if ((obj7 instanceof Integer) && (num = (Integer) obj7) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        c163r.LJIIIZ = iIntValue;
        Object obj8 = viewModel.z.get("shortcut_selector_json");
        if (obj8 != null) {
            string7 = obj8.toString();
        } else {
            string7 = null;
        }
        c163r.LJIIJ = string7;
        Object obj9 = viewModel.z.get("enter_from");
        if (obj9 != null) {
            string8 = obj9.toString();
        } else {
            string8 = null;
        }
        c163r.LIZJ = string8;
        Object obj10 = viewModel.z.get("sec_user_id");
        if (obj10 != null) {
            string9 = obj10.toString();
        } else {
            string9 = null;
        }
        c163r.LIZLLL = string9;
        Object obj11 = viewModel.z.get("to_user_id");
        if (obj11 != null) {
            string10 = obj11.toString();
        }
        c163r.LJ = string10;
        Map<String, Object> mapLIZ = c163r.LIZ();
        mapLIZ.put("req_ts", Long.valueOf(System.currentTimeMillis()));
        return mapLIZ;
    }
}
