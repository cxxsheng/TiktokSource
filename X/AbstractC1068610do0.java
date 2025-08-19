package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0do0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1068610do0 extends AbstractC1071590dso {
    public final void LJJJJ(String enterMethod, AccountProxyService.OnLoginCallback callback) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (AccountProxyService.userService().isLogin()) {
            callback.onResultOK();
            return;
        }
        SlidesDetailParams slidesDetailParamsLJJIJL = LJJIJL();
        Aweme awemeLJJJI = LJJJI();
        Context context = getContext();
        String eventType = slidesDetailParamsLJJIJL.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("group_id", awemeLJJJI.getAid());
        c0vss.LIZ.putString("log_pb", C14KB.LIZIZ(Integer.valueOf(slidesDetailParamsLJJIJL.getPageType()), awemeLJJJI.getAid()));
        AccountProxyService.showLogin(context, eventType, enterMethod, c0vss.LIZ, callback);
    }
}
