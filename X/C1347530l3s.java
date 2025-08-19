package X;

import Y.AObjectS507S0100000_28;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.dsp.social.MusicAndSearchTopBarPriority;
import com.ss.android.ugc.aweme.dsp.social.MusicSocialServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.RelatedMusicAnchorStruct;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;

/* renamed from: X.0l3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347530l3s {
    public static final C1347530l3s LIZ = new C1347530l3s();

    public static boolean LIZJ(Aweme aweme) {
        if (aweme == null) {
            return true;
        }
        Music music = aweme.getMusic();
        User author = aweme.getAuthor();
        if (aweme.isLawCriticalCountry() && music != null && author != null && !TextUtils.isEmpty(music.getOwnerId()) && TextUtils.equals(music.getOwnerId(), author.getUid())) {
            return true;
        }
        return false;
    }

    public static String LIZ(Aweme aweme) {
        String str;
        String strRelease = "";
        if (aweme == null) {
            return "";
        }
        if (aweme.getAnchorInfo() != null && aweme.getAnchorInfo().getType() != null) {
            if (aweme.getAnchorInfo().getType().intValue() == AnchorBusinessType.MUSIC_PLAYLIST.getTYPE()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append("play_list_anchor-");
                strRelease = StringBuilderCache.release(sb);
            }
            if (aweme.getAnchorInfo().getType().intValue() == 13006) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("star_anchor-");
                strRelease = StringBuilderCache.release(sb2);
            }
        }
        RelatedMusicAnchorStruct relatedMusicAnchorStruct = aweme.relatedMusicAnchor;
        if (relatedMusicAnchorStruct != null && (str = relatedMusicAnchorStruct.type) != null && (str.equals("luna_anchor_v2") || aweme.relatedMusicAnchor.type.equals("promotion_anchor"))) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(aweme.relatedMusicAnchor.type);
            sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            strRelease = StringBuilderCache.release(sb3);
        }
        int iLJ = DspMusicSettings.LJIIJ().LJ();
        MusicAndSearchTopBarPriority musicAndSearchTopBarPriority = MusicAndSearchTopBarPriority.UnKnow;
        if (iLJ == 1) {
            musicAndSearchTopBarPriority = MusicAndSearchTopBarPriority.SearchHigh;
        } else if (iLJ == 0) {
            musicAndSearchTopBarPriority = MusicAndSearchTopBarPriority.MusicHigh;
        }
        if (MusicSocialServiceImpl.LJIIIIZZ().LJI(aweme, musicAndSearchTopBarPriority)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append("comment-");
            return StringBuilderCache.release(sb4);
        }
        return strRelease;
    }

    public static boolean LIZLLL(C21615119bm c21615119bm, Aweme aweme) {
        if (C1975207hj.LIZ(aweme) && c21615119bm != null && c21615119bm.isRealAuthor()) {
            if (CommonAdDataBaseUtils.LJJLI(aweme) || CommonAdDataBaseUtils.LJJJLL(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0l3m] */
    public final ViewOnClickListenerC1347470l3m LIZIZ(final AObjectS507S0100000_28 aObjectS507S0100000_28, VideoItemParams videoItemParams, final QContext qContext) {
        final Aweme aweme = videoItemParams.getAweme();
        final Context context = qContext.context();
        final C1318760kJT c1318760kJT = videoItemParams.mDataCenter;
        final String eventType = videoItemParams.getEventType();
        final int pageType = videoItemParams.getPageType();
        final C21615119bm c21615119bmLJ = videoItemParams.LJ();
        return new View.OnClickListener() { // from class: X.0l3m
            /* JADX WARN: Can't wrap try/catch for region: R(51:108|(3:110|(2:115|(0))(1:105)|106)|107|(5:305|118|(2:311|120)|121|(1:123))|128|(1:130)|131|(2:301|135)|138|(2:183|(1:192)(2:303|189))(1:142)|143|(1:182)(2:147|(1:149)(2:168|(4:170|(3:172|(2:174|317)(1:318)|175)|316|(1:180)(1:179))(1:181)))|150|(4:161|(0)(1:167)|156|(34:193|(2:197|(1:199)(2:201|(5:203|(3:205|(2:207|314)(1:315)|208)|313|(1:213)|212)(1:214)))|200|299|215|(1:217)(1:218)|219|(1:221)|222|(1:224)|227|(1:229)|230|(1:232)(1:236)|233|(1:235)|309|237|(1:239)(1:253)|254|(1:256)(1:283)|257|(1:259)(1:282)|260|(1:262)(1:281)|263|(1:265)(1:280)|266|(1:268)|269|(1:271)(1:279)|272|(1:276)|277))(1:154)|155|156|(1:158)|193|(3:195|197|(0)(0))|200|299|215|(0)(0)|219|(0)|222|(0)|227|(0)|230|(0)(0)|233|(0)|309|237|(0)(0)|254|(0)(0)|257|(0)(0)|260|(0)(0)|263|(0)(0)|266|(0)|269|(0)(0)|272|(2:274|276)|277) */
            /* JADX WARN: Can't wrap try/catch for region: R(55:108|(3:110|(2:115|(0))(1:105)|106)|107|305|118|(2:311|120)|121|(1:123)|128|(1:130)|131|(2:301|135)|138|(2:183|(1:192)(2:303|189))(1:142)|143|(1:182)(2:147|(1:149)(2:168|(4:170|(3:172|(2:174|317)(1:318)|175)|316|(1:180)(1:179))(1:181)))|150|(4:161|(0)(1:167)|156|(34:193|(2:197|(1:199)(2:201|(5:203|(3:205|(2:207|314)(1:315)|208)|313|(1:213)|212)(1:214)))|200|299|215|(1:217)(1:218)|219|(1:221)|222|(1:224)|227|(1:229)|230|(1:232)(1:236)|233|(1:235)|309|237|(1:239)(1:253)|254|(1:256)(1:283)|257|(1:259)(1:282)|260|(1:262)(1:281)|263|(1:265)(1:280)|266|(1:268)|269|(1:271)(1:279)|272|(1:276)|277))(1:154)|155|156|(1:158)|193|(3:195|197|(0)(0))|200|299|215|(0)(0)|219|(0)|222|(0)|227|(0)|230|(0)(0)|233|(0)|309|237|(0)(0)|254|(0)(0)|257|(0)(0)|260|(0)(0)|263|(0)(0)|266|(0)|269|(0)(0)|272|(2:274|276)|277) */
            /* JADX WARN: Code restructure failed: missing block: B:225:0x05a5, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:226:0x05a6, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.f.q.h.FeedMusicHelper$1", "com_ss_android_ugc_aweme_feed_quick_helper_FeedMusicHelper$1__onClick$___twin___", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:251:0x0692, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:252:0x0693, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.f.q.h.FeedMusicHelper$1", "com_ss_android_ugc_aweme_feed_quick_helper_FeedMusicHelper$1__onClick$___twin___", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
             */
            /* JADX WARN: Removed duplicated region for block: B:105:0x0295 A[PHI: r0
              0x0295: PHI (r0v305 com.ss.android.ugc.aweme.feed.model.Aweme) = (r0v69 com.ss.android.ugc.aweme.feed.model.Aweme), (r0v68 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:113:0x02c9, B:104:0x0293] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:108:0x02bd  */
            /* JADX WARN: Removed duplicated region for block: B:110:0x02c1  */
            /* JADX WARN: Removed duplicated region for block: B:115:0x02cc A[PHI: r0
              0x02cc: PHI (r0v70 com.ss.android.ugc.aweme.feed.model.Aweme) = 
              (r0v69 com.ss.android.ugc.aweme.feed.model.Aweme)
              (r0v69 com.ss.android.ugc.aweme.feed.model.Aweme)
              (r0v68 com.ss.android.ugc.aweme.feed.model.Aweme)
              (r0v68 com.ss.android.ugc.aweme.feed.model.Aweme)
             binds: [B:111:0x02c3, B:113:0x02c9, B:102:0x028d, B:104:0x0293] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:123:0x02e5 A[Catch: JSONException -> 0x02ef, TRY_LEAVE, TryCatch #6 {JSONException -> 0x02ef, blocks: (B:120:0x02d8, B:121:0x02df, B:123:0x02e5), top: B:311:0x02d8 }] */
            /* JADX WARN: Removed duplicated region for block: B:130:0x0304  */
            /* JADX WARN: Removed duplicated region for block: B:133:0x036d  */
            /* JADX WARN: Removed duplicated region for block: B:158:0x03fd  */
            /* JADX WARN: Removed duplicated region for block: B:161:0x0414  */
            /* JADX WARN: Removed duplicated region for block: B:182:0x0489  */
            /* JADX WARN: Removed duplicated region for block: B:183:0x048d  */
            /* JADX WARN: Removed duplicated region for block: B:192:0x04b8  */
            /* JADX WARN: Removed duplicated region for block: B:195:0x04c4  */
            /* JADX WARN: Removed duplicated region for block: B:199:0x04d6  */
            /* JADX WARN: Removed duplicated region for block: B:201:0x04ec  */
            /* JADX WARN: Removed duplicated region for block: B:217:0x054d  */
            /* JADX WARN: Removed duplicated region for block: B:218:0x054f  */
            /* JADX WARN: Removed duplicated region for block: B:221:0x056d A[Catch: JSONException -> 0x05a5, TryCatch #0 {JSONException -> 0x05a5, blocks: (B:215:0x052a, B:219:0x0551, B:221:0x056d, B:222:0x0578, B:224:0x0580), top: B:299:0x052a }] */
            /* JADX WARN: Removed duplicated region for block: B:224:0x0580 A[Catch: JSONException -> 0x05a5, TRY_LEAVE, TryCatch #0 {JSONException -> 0x05a5, blocks: (B:215:0x052a, B:219:0x0551, B:221:0x056d, B:222:0x0578, B:224:0x0580), top: B:299:0x052a }] */
            /* JADX WARN: Removed duplicated region for block: B:229:0x05b0  */
            /* JADX WARN: Removed duplicated region for block: B:232:0x05f0  */
            /* JADX WARN: Removed duplicated region for block: B:235:0x0600  */
            /* JADX WARN: Removed duplicated region for block: B:236:0x061d  */
            /* JADX WARN: Removed duplicated region for block: B:239:0x0630 A[Catch: Exception -> 0x0692, TRY_LEAVE, TryCatch #5 {Exception -> 0x0692, blocks: (B:237:0x0628, B:239:0x0630), top: B:309:0x0628 }] */
            /* JADX WARN: Removed duplicated region for block: B:250:0x0687  */
            /* JADX WARN: Removed duplicated region for block: B:253:0x0696  */
            /* JADX WARN: Removed duplicated region for block: B:256:0x06cc  */
            /* JADX WARN: Removed duplicated region for block: B:259:0x06dc  */
            /* JADX WARN: Removed duplicated region for block: B:262:0x079e  */
            /* JADX WARN: Removed duplicated region for block: B:265:0x07dd  */
            /* JADX WARN: Removed duplicated region for block: B:268:0x07e5  */
            /* JADX WARN: Removed duplicated region for block: B:271:0x07f6  */
            /* JADX WARN: Removed duplicated region for block: B:274:0x07fe  */
            /* JADX WARN: Removed duplicated region for block: B:279:0x0838  */
            /* JADX WARN: Removed duplicated region for block: B:280:0x083b  */
            /* JADX WARN: Removed duplicated region for block: B:281:0x083e  */
            /* JADX WARN: Removed duplicated region for block: B:282:0x0841  */
            /* JADX WARN: Removed duplicated region for block: B:283:0x0844  */
            /* JADX WARN: Removed duplicated region for block: B:301:0x0377 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:311:0x02d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:97:0x025c A[PHI: r18 r28
              0x025c: PHI (r18v1 com.ss.android.ugc.aweme.music.model.Music) = 
              (r18v0 com.ss.android.ugc.aweme.music.model.Music)
              (r18v0 com.ss.android.ugc.aweme.music.model.Music)
              (r18v0 com.ss.android.ugc.aweme.music.model.Music)
              (r18v2 com.ss.android.ugc.aweme.music.model.Music)
             binds: [B:84:0x0201, B:86:0x020b, B:88:0x022b, B:96:0x0256] A[DONT_GENERATE, DONT_INLINE]
              0x025c: PHI (r28v2 java.lang.String) = (r28v1 java.lang.String), (r28v1 java.lang.String), (r28v1 java.lang.String), (r28v3 java.lang.String) binds: [B:84:0x0201, B:86:0x020b, B:88:0x022b, B:96:0x0256] A[DONT_GENERATE, DONT_INLINE]] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(X.ViewOnClickListenerC1347470l3m r29, android.view.View r30) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 2217
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1347470l3m.LIZ(X.0l3m, android.view.View):void");
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1347470l3m.class.getName());
                    LIZ(this, view);
                }
            }
        };
    }
}
