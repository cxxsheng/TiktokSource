package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1103, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1103 {
    public static void LIZ(JSONObject params, final AnonymousClass1105 followUserCallback, InterfaceC19319110bK followPresenter) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(followUserCallback, "followUserCallback");
        Intrinsics.checkNotNullParameter(followPresenter, "followPresenter");
        String strOptString = params.optString("uid");
        String strOptString2 = params.optString("sec_user_id");
        int iOptInt = params.optInt("action");
        String strOptString3 = params.optString("cid");
        int iOptInt2 = params.optInt("fromPageType");
        int iOptInt3 = params.optInt("prePageType");
        Aweme awemeLJIIJJI = AwemeService.LJIJI().LJIIJJI(strOptString3);
        int iOptInt4 = params.optInt("fromAction", -1);
        int iOptInt5 = params.optInt("channelId");
        if ((TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2)) || (iOptInt != 1 && iOptInt != 0)) {
            followUserCallback.onFailed();
            return;
        }
        followPresenter.LJIIIZ(new InterfaceC19359610hr() { // from class: X.1104
            @Override // X.InterfaceC19359610hr
            public final void onFollowFail(Exception exc) {
                followUserCallback.onFailed();
            }

            @Override // X.InterfaceC19359610hr
            public final void onFollowSuccess(FollowStatus followStatus) {
                followUserCallback.LIZ(followStatus);
            }
        });
        C19358810hj c19358810hj = new C19358810hj();
        c19358810hj.LIZJ(strOptString);
        c19358810hj.LIZIZ(strOptString2);
        C19358710hi c19358710hi = c19358810hj.LIZ;
        c19358710hi.LIZJ = iOptInt;
        c19358710hi.LJI = "landpage_ad";
        c19358710hi.LJIIIIZZ = awemeLJIIJJI;
        c19358710hi.LJIIIZ = "landpage_ad";
        String strRelease = "";
        if (iOptInt2 != 0) {
            c19358710hi.LIZLLL = iOptInt2;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append("参数fromPageType不合法\n");
            strRelease = StringBuilderCache.release(sb);
        }
        if (iOptInt3 != 0) {
            c19358810hj.LIZ.LJ = iOptInt3;
        } else {
            strRelease = strRelease + "参数prePageType不合法\n";
        }
        if (iOptInt4 != -1) {
            c19358810hj.LIZ.LJFF = iOptInt4;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strRelease);
            sb2.append("参数fromAction不合法\n");
        }
        if (iOptInt5 > 0) {
            c19358810hj.LIZ.LJIJ = iOptInt5;
        }
        followPresenter.LJIIZILJ(c19358810hj.LIZ());
    }
}
