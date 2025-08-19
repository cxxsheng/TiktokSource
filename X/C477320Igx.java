package X;

import O.O;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSubscribeRequester;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Igx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477320Igx extends AbsSubscribeRequester {
    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSubscribeRequester
    public final long getAidNumParam() throws ReqParamError {
        try {
            return Long.parseLong(getAidParam());
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sub.sub17", "gaidnum1par", "java/lang/NumberFormatException", ProfileManager.VERSION);
            throw new ReqParamError(O.C("aid (", getAidParam(), ") is not a valid number"));
        }
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostSessionParam() throws ReqParamError {
        String str = ((UserInfoManager) ((AbsSubscribeRequester) this).appContext.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
        if (str != null && str.length() > 0) {
            return str;
        }
        throw new ReqParamError("host session is empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C477320Igx(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
