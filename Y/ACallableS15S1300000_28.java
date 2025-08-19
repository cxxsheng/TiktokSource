package Y;

import X.C1289540jYL;
import X.C1303610jv2;
import X.C1303790jvK;
import X.C1315080kDX;
import X.C1315250kDo;
import X.C1315310kDu;
import X.C1315320kDv;
import X.C1315590kEM;
import X.C1338790kpm;
import X.C16EO;
import X.C1972707hK;
import X.C817460VvJ;
import X.C819590Vyk;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.AntiAddictionTipFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.aweme.AwemeAigcStruct;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* loaded from: classes22.dex */
public class ACallableS15S1300000_28 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS15S1300000_28 aCallableS15S1300000_28) {
        int i;
        ((AntiAddictionTipFragment) aCallableS15S1300000_28.l1).CV();
        boolean z = TeenMonitorManager.LIZ;
        String str = aCallableS15S1300000_28.s0;
        BaseResponse baseResponse = (BaseResponse) aCallableS15S1300000_28.l2;
        if (baseResponse != null) {
            i = baseResponse.status_code;
        } else {
            i = 0;
        }
        TeenMonitorManager.LJIIJJI(str, i, (HashMap) aCallableS15S1300000_28.l3, null);
        return null;
    }

    public static final Object call$5(ACallableS15S1300000_28 aCallableS15S1300000_28) {
        C1303790jvK c1303790jvK = (C1303790jvK) aCallableS15S1300000_28.l1;
        Class cls = (Class) aCallableS15S1300000_28.l2;
        c1303790jvK.Of((Bundle) aCallableS15S1300000_28.l3, aCallableS15S1300000_28.s0, cls);
        return null;
    }

    public static final Object call$6(ACallableS15S1300000_28 aCallableS15S1300000_28) {
        C1303610jv2 c1303610jv2 = (C1303610jv2) aCallableS15S1300000_28.l1;
        Class cls = (Class) aCallableS15S1300000_28.l2;
        c1303610jv2.Of((Bundle) aCallableS15S1300000_28.l3, aCallableS15S1300000_28.s0, cls);
        return null;
    }

    public static final Object call$0(ACallableS15S1300000_28 aCallableS15S1300000_28) {
        ((AntiAddictionTipFragment) aCallableS15S1300000_28.l1).xV(false);
        ((AntiAddictionTipFragment) aCallableS15S1300000_28.l1).c.setText((CharSequence) null);
        C819590Vyk.LJ(((AntiAddictionTipFragment) aCallableS15S1300000_28.l1).getContext(), (Throwable) aCallableS15S1300000_28.l2);
        boolean z = TeenMonitorManager.LIZ;
        TeenMonitorManager.LJIIJJI(aCallableS15S1300000_28.s0, -1, (HashMap) aCallableS15S1300000_28.l3, null);
        return null;
    }

    public static final Object call$3(ACallableS15S1300000_28 aCallableS15S1300000_28) {
        C1315310kDu c1315310kDu = (C1315310kDu) aCallableS15S1300000_28.l1;
        Throwable th = (Throwable) aCallableS15S1300000_28.l2;
        String str = aCallableS15S1300000_28.s0;
        HashMap map = (HashMap) aCallableS15S1300000_28.l3;
        C1315590kEM c1315590kEM = c1315310kDu.LIZIZ;
        c1315590kEM.l = false;
        c1315590kEM.c.setText((CharSequence) null);
        C819590Vyk.LJ(c1315310kDu.LIZIZ.getContext(), th);
        C817460VvJ.LJ(c1315310kDu.LIZIZ.k, 1);
        boolean z = TeenMonitorManager.LIZ;
        TeenMonitorManager.LJIIJJI(str, -1, map, null);
        return null;
    }

    public static final Object call$2(ACallableS15S1300000_28 aCallableS15S1300000_28) {
        C1315310kDu c1315310kDu = (C1315310kDu) aCallableS15S1300000_28.l1;
        String str = aCallableS15S1300000_28.s0;
        BaseResponse baseResponse = (BaseResponse) aCallableS15S1300000_28.l2;
        HashMap map = (HashMap) aCallableS15S1300000_28.l3;
        C1315590kEM c1315590kEM = c1315310kDu.LIZIZ;
        c1315590kEM.l = true;
        FragmentActivity activity = c1315590kEM.getActivity();
        if (activity != null && !activity.isFinishing()) {
            c1315310kDu.LIZIZ.getActivity().finish();
        }
        C1315590kEM c1315590kEM2 = c1315310kDu.LIZIZ;
        c1315590kEM2.wV(c1315590kEM2.c);
        C1315320kDv<Boolean> c1315320kDvLIZJ = C1315250kDo.LIZJ();
        if (c1315320kDvLIZJ != null) {
            c1315320kDvLIZJ.LIZJ(Boolean.TRUE);
        } else {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f118b96).show();
            SharePrefCache.inst().getTodayVideoPlayTime().LIZLLL(0L, false);
            C1315080kDX.LIZIZ.LIZIZ(2, 0L);
        }
        C817460VvJ.LJ(c1315310kDu.LIZIZ.k, 0);
        boolean z = TeenMonitorManager.LIZ;
        TeenMonitorManager.LJIIJJI(str, baseResponse.status_code, map, null);
        return null;
    }

    public static final Object call$4(ACallableS15S1300000_28 aCallableS15S1300000_28) {
        String aid;
        String authorUid;
        String str;
        C1338790kpm c1338790kpm = (C1338790kpm) aCallableS15S1300000_28.l1;
        Aweme aweme = (Aweme) aCallableS15S1300000_28.l2;
        LogPbBean logPbBean = (LogPbBean) aCallableS15S1300000_28.l3;
        String str2 = aCallableS15S1300000_28.s0;
        c1338790kpm.getClass();
        Object objValueOf = "";
        if (!aweme.isForwardAweme() || aweme.getForwardItem() == null) {
            aid = "";
            authorUid = "";
        } else {
            aid = aweme.getForwardItem().getAid();
            authorUid = aweme.getForwardItem().getAuthorUid();
        }
        if (!"general_search".equals(c1338790kpm.LJ)) {
            C1289540jYL c1289540jYL = new C1289540jYL();
            c1289540jYL.LIZIZ("log_pb", C1972707hK.LIZ.LIZ(logPbBean));
            c1289540jYL.LIZIZ("author_id", aweme.getAuthorUid());
            c1289540jYL.LIZIZ("group_id", aweme.getAid());
            c1289540jYL.LIZIZ("impr_type", C16EO.LJIIJ(aweme));
            c1289540jYL.LIZIZ("prop_id", str2);
            c1289540jYL.LIZIZ("enter_from", c1338790kpm.LJ);
            if (aweme.isForwardAweme()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c1289540jYL.LIZIZ("is_reposted", str);
            c1289540jYL.LIZIZ("repost_from_group_id", aid);
            c1289540jYL.LIZIZ("repost_from_user_id", authorUid);
            if (aweme.getMusic() != null && aweme.getMusic().getId() != 0) {
                objValueOf = Long.valueOf(aweme.getMusic().getId());
            }
            c1289540jYL.LIZ(objValueOf, "music_id");
            AwemeAigcStruct awemeAigcStruct = aweme.aigcInfo;
            if (awemeAigcStruct != null) {
                c1289540jYL.LIZ(Integer.valueOf(awemeAigcStruct.isStickerAigc), "is_sticker_aigc");
                c1289540jYL.LIZIZ("original_prop_id", aweme.aigcInfo.originalStickerId);
            }
            TrackerAttributionWrapper.LJ("enter_prop_detail", "com.ss.android.ugc.aweme.feed.ui.FeedStickerTagHelper", "com.ss.android.ugc.aweme.feed.ui.FeedStickerTagHelper", "lambda$mobLaunchPage$0", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/LogPbBean;Ljava/lang/String;)Ljava/lang/Object;", "0", c1289540jYL.LIZJ());
        }
        c1338790kpm.LIZIZ(aweme, "anchor_entrance_click", "click_anchor");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS15S1300000_28(Object obj, AntiAddictionTipFragment antiAddictionTipFragment, String str, BaseResponse baseResponse, HashMap<String, String> map) {
        this.$t = map;
        this.l1 = obj;
        this.s0 = antiAddictionTipFragment;
        this.l2 = str;
        this.l3 = baseResponse;
    }
}
