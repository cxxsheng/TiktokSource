package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.util.MusicCoverUnavailableReason;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21628719dy extends C21621919cs {
    public boolean LIZLLL;
    public final Keva LJ;

    public C21628719dy(C19891112lO c19891112lO, IBaseListFragmentPanel iBaseListFragmentPanel) {
        super(c19891112lO, iBaseListFragmentPanel);
        this.LJ = Keva.getRepo("KproPopupRequestManager");
    }

    public static boolean LJIILIIL(MusicCoverUnavailableReason musicCoverUnavailableReason, Aweme aweme) {
        boolean z;
        if (musicCoverUnavailableReason != MusicCoverUnavailableReason.SERVER_MUSIC_OFFLINE && musicCoverUnavailableReason != MusicCoverUnavailableReason.SERVER_ACCOUNT_BAN) {
            z = false;
        } else {
            z = true;
        }
        if (musicCoverUnavailableReason != MusicCoverUnavailableReason.MUSIC_OFFLINE && musicCoverUnavailableReason != MusicCoverUnavailableReason.NO_MUSIC_URL && !z) {
            return false;
        }
        C1348200l4x.LIZ.getClass();
        return C1347480l3n.LJI(aweme, C1348200l4x.LIZJ(aweme));
    }

    public static void LJIILL(Aweme aweme, String str) {
        String str2;
        String str3;
        if (aweme.cfItemType != 1) {
            return;
        }
        C19904312nW c19904312nW = new C19904312nW();
        c19904312nW.LIZJ("enter_from", str);
        c19904312nW.LIZJ("moment_type", C21629519e6.LJI(aweme));
        if (aweme.getAid() != null) {
            c19904312nW.LIZJ("group_id", aweme.getAid());
            Integer num = aweme.categoryDa;
            if (num != null) {
                c19904312nW.LIZJ("category_da", GsonProtectorUtils.toJson(new Gson(), num));
            }
            if (aweme.isStory()) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            c19904312nW.LIZJ("is_story", str3);
            c19904312nW.LIZ(aweme.getAwemeType(), "aweme_type");
        }
        if (aweme.getStatistics() != null) {
            c19904312nW.LIZIZ(aweme.getStatistics().getDiggCount(), "like_cnt");
        }
        if (aweme.getAuthor() != null && aweme.getAuthor().getUid() != null) {
            c19904312nW.LIZ(aweme.getAuthor().getUid().equals(AccountProxyService.userService().getCurUserId()) ? 1 : 0, "is_host");
            c19904312nW.LIZJ("to_user_id", aweme.getAuthorUid());
            c19904312nW.LIZ(aweme.getAuthor().getFollowStatus(), "relation_tag");
        }
        if (aweme.original == 0) {
            str2 = "upload";
        } else {
            str2 = "shoot";
        }
        c19904312nW.LIZJ("content_source", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_moment_play", c19904312nW.LIZ, "com.ss.android.ugc.aweme.feed.controller.refactor.impl.VideoPlayReporter", "com.ss.android.ugc.aweme.feed.controller.refactor.impl.VideoPlayReporter", "mobCloseFriendsMomentPlay", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }

    public static void LJIIL(Aweme aweme, String str, IBaseListFragmentPanel iBaseListFragmentPanel, VideoPlayEvent videoPlayEvent) throws JSONException {
        JSONObject jSONObject;
        if (aweme.isLifeItem) {
            FeedParam param = iBaseListFragmentPanel.getParam();
            if (TextUtils.equals("scan", str)) {
                String scanFrom = param.getPoiFeedParam().getScanFrom();
                if (!TextUtils.isEmpty(scanFrom)) {
                    param.setEnterMethodValue(scanFrom);
                    videoPlayEvent.LJJLJ = scanFrom;
                }
            }
            String str2 = param.logExtra.get("life_extra_info");
            if (!TextUtils.isEmpty(str2)) {
                try {
                    jSONObject = new JSONObject(str2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.con2.re.im.vid49", "appoiscamp", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                jSONObject = null;
            }
            if (TextUtils.equals("scan", str)) {
                if (jSONObject == null) {
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.con2.re.im.vid49", "appoiscamp", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
                jSONObject.put("offline_type", UGCMonitor.TYPE_VIDEO);
                jSONObject.put("from_group_id", aweme.getAid());
            } else if (jSONObject == null) {
                return;
            }
            param.logExtra.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            videoPlayEvent.LIZLLL("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(final com.ss.android.ugc.playerkit.model.PlayerEvent r36, final com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r37, final java.lang.String r38, final com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel r39, final com.ss.android.ugc.aweme.feed.model.Aweme r40) {
        /*
            Method dump skipped, instructions count: 1521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21628719dy.LJIILJJIL(com.ss.android.ugc.playerkit.model.PlayerEvent, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder, java.lang.String, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
