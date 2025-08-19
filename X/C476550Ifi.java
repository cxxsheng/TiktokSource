package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ifi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476550Ifi extends C476540Ifh {
    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostSessionParam() {
        String str = ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
        if (str != null && str.length() > 0) {
            return str;
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C476550Ifi(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
