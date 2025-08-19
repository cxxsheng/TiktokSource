package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ut3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790580Ut3 {
    public static final Map<Integer, InterfaceC790590Ut4> LIZ = new LinkedHashMap();
    public static final Map<String, Function1<Fragment, Unit>> LIZIZ = new LinkedHashMap();

    public static void LIZ(FragmentManager fm, final InterfaceC790410Usm idCreator) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(idCreator, "idCreator");
        Map<Integer, InterfaceC790590Ut4> map = LIZ;
        if (map.containsKey(Integer.valueOf(fm.hashCode()))) {
            return;
        }
        InterfaceC790590Ut4 interfaceC790590Ut4 = new InterfaceC790590Ut4(idCreator) { // from class: X.0Ut2
            public final InterfaceC790410Usm a;

            {
                Intrinsics.checkNotNullParameter(idCreator, "idCreator");
                this.a = idCreator;
            }

            @Override // X.InterfaceC790590Ut4
            public final void LJI(Fragment fragment, FragmentManager fragmentManager) {
                Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                String businessId = this.a.LIZ(fragment);
                if (TextUtils.isEmpty(businessId)) {
                    return;
                }
                Map<String, Function1<Fragment, Unit>> map2 = C790580Ut3.LIZIZ;
                Function1 function1 = (Function1) ((LinkedHashMap) map2).get(businessId);
                if (function1 == null) {
                    return;
                }
                function1.invoke(fragment);
                Intrinsics.checkNotNullParameter(businessId, "businessId");
                map2.remove(businessId);
            }
        };
        fm.addFragmentOnAttachListener(interfaceC790590Ut4);
        map.put(Integer.valueOf(fm.hashCode()), interfaceC790590Ut4);
    }
}
