package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.setting.SearchSoftAdNewEnableSettings;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import java.util.HashMap;

/* renamed from: X.0qpP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569200qpP extends AbstractC1566370qkq {
    public static final /* synthetic */ int LIZJ = 0;

    public static void LJJIJIL(final Context context, final Aweme aweme, String str) {
        InterfaceC879330YUu interfaceC879330YUuLIZJ = C196Y.LIZIZ.LIZJ();
        interfaceC879330YUuLIZJ.LIZ(new InterfaceC2072407xP() { // from class: X.07qC
            @Override // X.InterfaceC2072407xP
            public final void onFollowFail(Exception exc) {
                DmtToast.makeNeutralToast(context, R.string.__res_0x7f11316c).show();
            }

            @Override // X.InterfaceC2072407xP
            public final void onFollowSuccess(FollowStatus followStatus) {
                DmtToast.makeNeutralToast(context, R.string.__res_0x7f113298).show();
                Aweme aweme2 = aweme;
                if (aweme2 != null && aweme2.getAuthor() != null) {
                    aweme.getAuthor().setFollowStatus(followStatus.getFollowStatus());
                }
            }
        });
        if (aweme != null && aweme.getAuthor() != null) {
            interfaceC879330YUuLIZJ.LIZIZ(aweme.getAuthor().getUid(), aweme.getAuthor().getSecUid(), 18, 14, "feed", str, aweme);
        }
    }

    public static boolean LJJIJL(Context context, Aweme aweme, C21615119bm c21615119bm, int i, String str, InterfaceC1564960qiZ interfaceC1564960qiZ, C1566350qko c1566350qko) {
        C21615119bm c21615119bm2;
        if (context == null || aweme == null) {
            return false;
        }
        if (c21615119bm == null) {
            c21615119bm2 = new C21615119bm();
        } else {
            c21615119bm2 = c21615119bm;
        }
        c21615119bm2.LIZJ(context, aweme);
        if (!aweme.isAd()) {
            return false;
        }
        SearchAdUtils.LIZ.getClass();
        if (SearchAdUtils.LIZIZ(aweme) && i == 34 && SearchSoftAdNewEnableSettings.LIZ()) {
            return false;
        }
        C1554520qRj c1554520qRjLJIIIIZZ = ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJIIIIZZ(aweme, "draw_ad");
        C1558850qYi c1558850qYi = c1554520qRjLJIIIIZZ.LIZ;
        c1558850qYi.LJII = c21615119bm;
        c1558850qYi.LJI = i;
        c1558850qYi.LJIILIIL = interfaceC1564960qiZ;
        c1558850qYi.LJIIJJI = str;
        c1558850qYi.LJIJI = c1566350qko;
        String strLJJIIJZLJL = c1554520qRjLJIIIIZZ.LIZJ.LIZ;
        if (!TextUtils.isEmpty(strLJJIIJZLJL) && CommonAdDataBaseUtils.LJLIL(aweme)) {
            HashMap map = new HashMap();
            map.put("enter_from", "draw_ad");
            strLJJIIJZLJL = CommonAdDataBaseUtils.LIZLLL(strLJJIIJZLJL, map);
            c1554520qRjLJIIIIZZ.LIZJ.LIZ(strLJJIIJZLJL);
        }
        PlayletServiceProvider playletServiceProvider = PlayletServiceProvider.INSTANCE;
        if (playletServiceProvider.getPlayletHelper().LJ(strLJJIIJZLJL)) {
            strLJJIIJZLJL = playletServiceProvider.getPlayletHelper().LJJIIJZLJL(aweme, strLJJIIJZLJL);
            c1554520qRjLJIIIIZZ.LIZJ.LIZ(strLJJIIJZLJL);
        }
        C1566360qkp.LIZ(strLJJIIJZLJL, str, aweme, c1554520qRjLJIIIIZZ);
        if (aweme.isAd()) {
            c1554520qRjLJIIIIZZ.LIZIZ.LJIILJJIL = AbstractC1566370qkq.LJJIJ(AwemeRawAdExtensions.LIZIZ(aweme).getType(), aweme, i);
        }
        return ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJ(c1554520qRjLJIIIIZZ, context).execute();
    }
}
