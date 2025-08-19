package X;

import O.O;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IfA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476210IfA extends AbsFollowRequester {
    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getPlatformSessionParam() {
        String strLIZJ = C483820IrR.LIZJ(getAppIdParam());
        if (strLIZJ == null) {
            return "";
        }
        return strLIZJ;
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester
    public final long getAidNumParam() throws ReqParamError {
        try {
            return Long.parseLong(getAidParam());
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fo.fol21", "gaidnum1par", "java/lang/NumberFormatException", ProfileManager.VERSION);
            throw new ReqParamError(O.C("aid (", getAidParam(), ") is not a valid number"));
        }
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester
    public final long getDevicesIdNumParam() throws ReqParamError {
        try {
            return Long.parseLong(getDeviceIdParam());
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fo.fol21", "gdev4idnum1par", "java/lang/NumberFormatException", ProfileManager.VERSION);
            throw new ReqParamError(O.C("device id(", getDeviceIdParam(), ") is not a valid number"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C476210IfA(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
