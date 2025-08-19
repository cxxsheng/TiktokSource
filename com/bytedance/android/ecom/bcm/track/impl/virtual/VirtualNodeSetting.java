package com.bytedance.android.ecom.bcm.track.impl.virtual;

import X.C20318514Vo;
import X.C2304051F0m;
import X.InterfaceC2303061Eyb;
import com.bytedance.android.ecom.bcm.track.api.TrackHostDependManager;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes47.dex */
public final class VirtualNodeSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(224));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(226));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(225));

    public static C20318514Vo LIZ() {
        TrackHostDependManager trackHostDependManager = TrackHostDependManager.LIZLLL;
        trackHostDependManager.getClass();
        InterfaceC2303061Eyb interfaceC2303061Eyb = (InterfaceC2303061Eyb) TrackHostDependManager.LIZJ.getValue(trackHostDependManager, TrackHostDependManager.LIZ[1]);
        if (interfaceC2303061Eyb != null && interfaceC2303061Eyb.LIZ()) {
            C20318514Vo c20318514Vo = (C20318514Vo) LIZJ.getValue();
            if (c20318514Vo == null) {
                return new C20318514Vo();
            }
            return c20318514Vo;
        }
        return Setting.LIZ.LJIIZILJ();
    }

    public static void LIZIZ(C20318514Vo c20318514Vo) {
        TrackHostDependManager trackHostDependManager = TrackHostDependManager.LIZLLL;
        trackHostDependManager.getClass();
        InterfaceC2303061Eyb interfaceC2303061Eyb = (InterfaceC2303061Eyb) TrackHostDependManager.LIZJ.getValue(trackHostDependManager, TrackHostDependManager.LIZ[1]);
        if (interfaceC2303061Eyb != null && interfaceC2303061Eyb.LIZ()) {
            try {
                C2304051F0m c2304051F0m = (C2304051F0m) LIZIZ.getValue();
                if (c2304051F0m != null) {
                    c2304051F0m.LIZ("virtual_node_setting", ((Gson) LIZ.getValue()).toJson(c20318514Vo));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.im.virtual.VirtualNodeSetting", "uset", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
