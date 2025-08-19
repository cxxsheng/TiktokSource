package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.078q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18561078q {
    public static final ArrayList<Integer> LIZ = CollectionsKt__CollectionsKt.arrayListOf(1, 2);

    @JvmStatic
    public static final boolean LIZIZ() {
        Integer value = C18562078r.LIZ.getValue();
        if (value != null && value.intValue() == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(DataCenter dataCenter) {
        InterfaceC18563078s interfaceC18563078s = (InterfaceC18563078s) MorePanelDynamicControllerViewModel.w.getInstance(dataCenter);
        if (dataCenter != null && !DataCenterExtensionsKt.isAnchor(dataCenter, false) && DataCenterExtensionsKt.isPortrait(dataCenter, true) && LIZ.contains(C18562078r.LIZ.getValue()) && interfaceC18563078s != null && interfaceC18563078s.ZW() != null) {
            return true;
        }
        return false;
    }
}
