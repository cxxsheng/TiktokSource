package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader;

import X.C1673606aB;
import X.C1807206vj;
import X.InterfaceC1806606vd;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes34.dex */
public final class MorePanelButtonLogNameHelper {
    public static final MorePanelButtonLogNameHelper LIZ = new MorePanelButtonLogNameHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(218));

    public static String LIZ(DataCenter dataCenter, ExtendedToolbarButton extendedToolbarButton) {
        ExtendedToolbarButton.NetworkIcon networkIcon;
        InterfaceC1806606vd interfaceC1806606vd;
        int iIntValue;
        String str;
        if (extendedToolbarButton instanceof C1673606aB) {
            C1673606aB c1673606aB = (C1673606aB) extendedToolbarButton;
            String str2 = (String) ((Map) LIZIZ.getValue()).get(c1673606aB.i);
            if (str2 == null) {
                return c1673606aB.LJFF();
            }
            return str2;
        }
        if ((extendedToolbarButton instanceof ExtendedToolbarButton.NetworkIcon) && (networkIcon = (ExtendedToolbarButton.NetworkIcon) extendedToolbarButton) != null && dataCenter != null && (interfaceC1806606vd = (InterfaceC1806606vd) MorePanelDynamicControllerViewModel.w.getInstance(dataCenter)) != null) {
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(networkIcon.l);
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = -1;
            }
            C1807206vj c1807206vjFM = interfaceC1806606vd.fM(iIntValue);
            if (c1807206vjFM != null && (str = c1807206vjFM.LIZJ) != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
                return str;
            }
        }
        return null;
    }
}
