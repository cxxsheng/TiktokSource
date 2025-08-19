package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0W45, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W45 {
    public static int LIZ = 1;
    public static volatile C2313141FZl LIZIZ;

    public static boolean LIZLLL() {
        if (LIZ() != null && LIZ().LJFF() && !C10W6.LJIIIZ()) {
            return true;
        }
        return false;
    }

    public static C2313141FZl LIZ() {
        if (LIZIZ != null) {
            return LIZIZ;
        }
        C1IMO c1imo = C818910Vxe.LIZ;
        if (c1imo.LJJJJI == null) {
            c1imo.LJJJJI = new SharePrefCacheItem<>("festival_entity", "");
        }
        String cache = c1imo.LJJJJI.getCache();
        if (TextUtils.isEmpty(cache)) {
            return null;
        }
        try {
            LIZIZ = (C2313141FZl) new Gson().fromJson(cache, C2313141FZl.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fes.chr1.com89", "gfesent4", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ = null;
        }
        return LIZIZ;
    }

    public static boolean LIZIZ(Aweme aweme) {
        String id;
        List<String> listLIZIZ;
        ArrayList arrayList;
        if (LIZ() != null && LIZLLL() && aweme != null) {
            String stickerIDs = aweme.getStickerIDs();
            C2313141FZl c2313141FZlLIZ = LIZ();
            if (c2313141FZlLIZ != null) {
                List<String> listLIZLLL = c2313141FZlLIZ.LIZLLL();
                if (listLIZLLL != null) {
                    Iterator<String> it = listLIZLLL.iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                    if (stickerIDs != null && !stickerIDs.isEmpty()) {
                        arrayList = new ArrayList();
                        String[] strArrSplit = stickerIDs.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        for (String str : strArrSplit) {
                            if (!arrayList.contains(str)) {
                                arrayList.add(str);
                            }
                        }
                    } else {
                        arrayList = new ArrayList();
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        it2.next();
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (listLIZLLL.contains(it3.next())) {
                            return true;
                        }
                    }
                }
                if (aweme.getAnchorInfo() != null && aweme.getAnchorInfo().getType().intValue() == 1003 && (id = aweme.getAnchorInfo().getId()) != null && (listLIZIZ = c2313141FZlLIZ.LIZIZ()) != null) {
                    Iterator<String> it4 = listLIZIZ.iterator();
                    while (it4.hasNext()) {
                        it4.next();
                    }
                    if (listLIZIZ.contains(id)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean LIZJ(Aweme aweme) {
        User author;
        boolean z;
        boolean z2;
        List list;
        if (aweme != null && LIZIZ(aweme) && (author = aweme.getAuthor()) != null) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (!privacyPermissionService.LJIIJJI(aweme) && !privacyPermissionService.LIZ(aweme)) {
                if (AccountProxyService.userService().isMe(author.getUid())) {
                    if (LIZ() == null || !LIZLLL() || aweme.getAuthor() == null) {
                        return false;
                    }
                    if (AccountProxyService.userService().isMe(aweme.getAuthor().getUid())) {
                        User curUser = AccountProxyService.userService().getCurUser();
                        if (curUser == null || curUser.isSecret()) {
                            return false;
                        }
                        C1IMO c1imo = C818910Vxe.LIZ;
                        if (c1imo.LJJJ == null) {
                            c1imo.LJJJ = new SharePrefCacheItem<>("festival_share_donation_list", "");
                        }
                        try {
                            list = (List) new Gson().fromJson(c1imo.LJJJ.getCache(), new TypeToken<List<String>>() { // from class: X.08AH
                            }.getType());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fes.chr1.com89", "issshdonv", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            list = null;
                        }
                        if (CollectionUtils.isEmpty(list) || !list.contains(aweme.getAid())) {
                            return false;
                        }
                    } else if (aweme.getAuthor().isSecret() || !LIZIZ(aweme)) {
                        return false;
                    }
                    return true;
                }
                if (!author.isSecret()) {
                    long jLongValue = SharePrefCache.inst().getFestivalShareDonationTime().getCache().longValue();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    Calendar calendar2 = Calendar.getInstance();
                    calendar.setTimeInMillis(jLongValue);
                    calendar2.setTimeInMillis(jCurrentTimeMillis);
                    int i = calendar.get(1);
                    int i2 = calendar2.get(1);
                    if (i2 > i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 == i && calendar2.get(6) - calendar.get(6) >= 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z || z2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
