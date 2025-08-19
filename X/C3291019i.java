package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("ecom_search_mall_pre_request_enter_from_second_list")
/* renamed from: X.019i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3291019i {
    @JvmStatic
    public static final boolean LIZ(String enterFrom) {
        List list;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Object[] objArr = (Object[]) SettingsManager.getInstance().getValueSafely("ecom_search_mall_pre_request_enter_from_second_list", String[].class, null);
        if (objArr != null && (list = ArraysKt___ArraysKt.toList(objArr)) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.indexOf$default((CharSequence) enterFrom, (String) it.next(), 0, false, 6, (Object) null) >= 0) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
