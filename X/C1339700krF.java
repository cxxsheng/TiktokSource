package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.0krF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339700krF {
    public static void LIZ(C1BMZ c1bmz) {
        Aweme aweme;
        C21626919dg c21626919dgLIZ;
        C788130Up6.LIZ.getClass();
        InterfaceC1337340knR interfaceC1337340knR = (InterfaceC1337340knR) C788130Up6.LJI(InterfaceC1337340knR.class, "HomeStartRecordAbility");
        if (interfaceC1337340knR != null) {
            FragmentActivity fragmentActivity = c1bmz.LJFF;
            if (fragmentActivity != null && C1147610frQ.LIZ(fragmentActivity).f && AppContextManager.INSTANCE.isDouyinLite() && AccountProxyService.userService().isLogin() && C1144030fle.LIZ.isCameraRightFirstEntrance()) {
                EventBusWrapper.post(new Object() { // from class: X.0frL
                });
            }
            String str = c1bmz.LJ;
            FragmentActivity fragmentActivity2 = c1bmz.LJFF;
            if (fragmentActivity2 != null && (c21626919dgLIZ = C0M4G.LIZ(fragmentActivity2)) != null) {
                aweme = c21626919dgLIZ.i;
            } else {
                aweme = null;
            }
            interfaceC1337340knR.vE(aweme, c1bmz.LIZLLL, str);
        }
        C20175513qA.LIZ().LIZIZ(4);
    }
}
