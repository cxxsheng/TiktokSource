package X;

import android.content.Context;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.user.UserBrief;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19cO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21618919cO {
    public static void LIZ(NetArtistLink netArtistLink, Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(netArtistLink, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        UserBrief userInfo = netArtistLink.getUserInfo();
        if (userInfo == null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, C1900440zRf.LJFF(R.string.__res_0x7f115f99), null, null, 0, false, null, false, 252, null);
            return;
        }
        String id = userInfo.getId();
        if (id.length() > 0) {
            String secUid = userInfo.getSecUid();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/profile/");
            smartRouteBuildRoute.withParam("uid", id);
            smartRouteBuildRoute.withParam("sec_user_id", secUid);
            smartRouteBuildRoute.withParam("enter_from", enterFrom);
            smartRouteBuildRoute.open();
        }
    }
}
