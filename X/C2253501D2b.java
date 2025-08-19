package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendLabelInfoUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1D2b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253501D2b {
    public static final CopyOnWriteArraySet<String> LIZ;
    public static final CopyOnWriteArraySet<String> LIZIZ;
    public static final CopyOnWriteArraySet<String> LIZJ;
    public static final ConcurrentHashMap<String, String> LIZLLL;

    static {
        AccountService.LIZLLL().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.1D2c
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FamilyRecommendBtnManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (!z) {
                    return;
                }
                if (i != 1 && i != 2) {
                    return;
                }
                CopyOnWriteArraySet<String> copyOnWriteArraySet = C2253501D2b.LIZ;
                C2253501D2b.LIZ.clear();
                C2253501D2b.LIZIZ.clear();
                C2253501D2b.LIZJ.clear();
                C2253501D2b.LIZLLL.clear();
            }
        });
        LIZ = new CopyOnWriteArraySet<>();
        LIZIZ = new CopyOnWriteArraySet<>();
        LIZJ = new CopyOnWriteArraySet<>();
        LIZLLL = new ConcurrentHashMap<>();
    }

    public static boolean LIZ(Aweme aweme) {
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            return LIZJ.contains(aweme.getAid());
        }
        return false;
    }

    public static boolean LIZJ(Aweme aweme) {
        String aid;
        AwemeStatus status;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (aid == null || TextUtils.isEmpty(aweme.getAid()) || (status = aweme.getStatus()) == null || !status.allowFriendRecommendGuide) {
            return false;
        }
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        if (!c2253641D2p.LJJJJJ(aweme) || !C1678280tfL.LIZ() || !C01BI.LIZ() || !FamiliarRecommendLabelInfoUtils.LIZ(aweme) || c2253641D2p.LJJIJL(aweme) || LIZ(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(Aweme aweme, String str) {
        String aid;
        String aid2;
        FriendRecommendLabelUserStruct friendRecommendLabelUserStruct;
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkShowPostscriptIcon, aweme = ");
        String str2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", eventType = ");
        sb.append(str);
        socialLog.LIZLLL("FamiliarRecommendBtnManager", StringBuilderCache.release(sb));
        if (!C19447010vx.LIZ()) {
            socialLog.LIZLLL("FamiliarRecommendBtnManager", "实验未命中");
            return false;
        }
        if (!FamiliarRecommendLabelInfoUtils.LJIIIIZZ(aweme)) {
            socialLog.LIZLLL("FamiliarRecommendBtnManager", "自己没推荐过");
            return false;
        }
        if (aweme != null) {
            FriendRecommendInfoStruct friendRecommendInfoStruct = aweme.friendRecommendInfo;
            if (friendRecommendInfoStruct != null && (friendRecommendLabelUserStruct = friendRecommendInfoStruct.primaryLabelUser) != null) {
                str2 = friendRecommendLabelUserStruct.recommendPostscript;
            }
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                socialLog.LIZLLL("FamiliarRecommendBtnManager", "自己已经附过言了");
                return false;
            }
            if (aweme != null && (aid2 = aweme.getAid()) != null && aid2.length() != 0) {
                if (!C2253641D2p.LIZIZ.LJJJJJ(aweme)) {
                    socialLog.LIZLLL("FamiliarRecommendBtnManager", "不是社交传播 Aweme");
                    return false;
                }
                if (!C1678280tfL.LIZ()) {
                    socialLog.LIZLLL("FamiliarRecommendBtnManager", "一些特殊模式不展示");
                    return false;
                }
                if (C01BI.LIZ()) {
                    return true;
                }
                socialLog.LIZLLL("FamiliarRecommendBtnManager", "推荐给朋友功能没开");
                return false;
            }
        }
        socialLog.LIZLLL("FamiliarRecommendBtnManager", "aweme?.aid.isNullOrEmpty(), 参数不合法");
        return false;
    }
}
