package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aCL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929940aCL implements InterfaceC947330aeO {
    @Override // X.InterfaceC947330aeO
    public final boolean isLogin() {
        return C1423605ax.LIZIZ().isLogin();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC947330aeO
    public final boolean LIZ() {
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC947330aeO
    public final User getUser() {
        IBaseUser currentUser = C1423605ax.LIZIZ().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        return AwemeUtilsKt.toUser(currentUser);
    }

    @Override // X.InterfaceC947330aeO
    public final boolean isPersonalRecommendOn() {
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness != null) {
            return iMiddlewareHostBusiness.isEnablePersonalRecommend();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C929940aCL() {
        IBaseUser currentUser = C1423605ax.LIZIZ().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        AwemeUtilsKt.toUser(currentUser);
        C1423605ax.LIZIZ().isLogin();
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness != null) {
            iMiddlewareHostBusiness.isEnablePersonalRecommend();
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null) {
            num.intValue();
        }
        User user = getUser();
        if (user != null) {
            user.getIdStr();
        }
    }
}
