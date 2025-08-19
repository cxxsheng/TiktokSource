package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0taN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675200taN {
    public static final HashSet<AbsAlienCardTemplateHolderFactory> LIZ = new HashSet<>();
    public static boolean LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static boolean LJFF;
    public static Long LJI;
    public static Long LJII;

    public static void LJ(AbsAlienCardTemplateHolderFactory absAlienCardTemplateHolderFactory) {
        if (absAlienCardTemplateHolderFactory == null) {
            return;
        }
        HashSet<AbsAlienCardTemplateHolderFactory> hashSet = LIZ;
        synchronized (hashSet) {
            hashSet.add(absAlienCardTemplateHolderFactory);
        }
    }

    public static AbsAlienCardTemplateHolderFactory LIZ(Aweme aweme) {
        AbsAlienCardTemplateHolderFactory absAlienCardTemplateHolderFactory;
        String str;
        AbsAlienCardTemplateHolderFactory absAlienCardTemplateHolderFactory2 = null;
        if (aweme == null) {
            return null;
        }
        if (!LIZIZ && LIZ.isEmpty()) {
            ServiceManager.get();
            Set setCom_ss_android_ugc_aweme_feed_alien_card_template_type_natives_IAlienCardTemplateHolderFactory = MonsterSingleTon.com_ss_android_ugc_aweme_feed_alien_card_template_type_natives_IAlienCardTemplateHolderFactory(true);
            Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_alien_card_template_type_natives_IAlienCardTemplateHolderFactory, "getServices(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : setCom_ss_android_ugc_aweme_feed_alien_card_template_type_natives_IAlienCardTemplateHolderFactory) {
                if (obj instanceof AbsAlienCardTemplateHolderFactory) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LJ((AbsAlienCardTemplateHolderFactory) it.next());
            }
            LIZIZ = true;
        }
        HashSet<AbsAlienCardTemplateHolderFactory> hashSet = LIZ;
        synchronized (hashSet) {
            Iterator<AbsAlienCardTemplateHolderFactory> it2 = hashSet.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                AbsAlienCardTemplateHolderFactory next = it2.next();
                AbsAlienCardTemplateHolderFactory absAlienCardTemplateHolderFactory3 = next;
                FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                if (feedEventCardInfo != null) {
                    str = feedEventCardInfo.businessId;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, absAlienCardTemplateHolderFactory3.getBusinessId().getBusinessId()) && absAlienCardTemplateHolderFactory3.LJIIJ(aweme)) {
                    absAlienCardTemplateHolderFactory2 = next;
                    break;
                }
            }
            absAlienCardTemplateHolderFactory = absAlienCardTemplateHolderFactory2;
        }
        return absAlienCardTemplateHolderFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089 A[PHI: r5 r6
      0x0089: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String), (r5v4 java.lang.String) binds: [B:40:0x0086, B:20:0x0048, B:22:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String), (r6v3 java.lang.String) binds: [B:40:0x0086, B:20:0x0048, B:22:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r10, X.InterfaceC1659530tB6 r11) {
        /*
            java.lang.String r0 = "feedContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            android.content.Context r1 = r11.getContextP()
            if (r1 == 0) goto L1e
            java.lang.ref.WeakReference<android.widget.Toast> r0 = com.bytedance.dux.toast.DuxToast.lastShownToast
            java.lang.Object r0 = r0.get()
            android.widget.Toast r0 = (android.widget.Toast) r0
            if (r0 == 0) goto L18
            r0.cancel()
        L18:
            r0 = 2131827111(0x7f1119a7, float:1.9287125E38)
            com.bytedance.dux.toast.DuxToast.showText(r1, r0)
        L1e:
            androidx.fragment.app.Fragment r3 = r11.getFragmentP()
            r2 = 0
            if (r3 == 0) goto L65
            com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager r1 = com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager.LIZ
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r11.getParamP()
            if (r0 == 0) goto L8b
            java.lang.String r4 = r0.getEventType()
        L31:
            r1.getClass()
            com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateViewModel r3 = com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager.LJIIL(r3)
            if (r3 == 0) goto L65
            if (r10 == 0) goto L84
            java.lang.String r5 = r10.getAid()
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r10.feedEventCardInfo
            if (r0 == 0) goto L85
            java.lang.String r6 = r0.businessId
        L46:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r10.feedEventCardInfo
            if (r0 == 0) goto L89
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate
            if (r0 == 0) goto L89
            java.lang.String r7 = r0.transInfo
        L50:
            java.util.Set<java.lang.String> r0 = X.C1675600tb1.LIZ
            java.lang.String r8 = X.C1675600tb1.LIZIZ(r10)
            if (r10 == 0) goto L82
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r10.feedEventCardInfo
            if (r0 == 0) goto L82
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate
            if (r0 == 0) goto L82
            java.lang.String r9 = r0.containerType
        L62:
            r3.Yk1(r4, r5, r6, r7, r8, r9)
        L65:
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r1 = r11.feedDataContext()
            if (r10 == 0) goto L6f
            java.lang.String r2 = r10.getAid()
        L6f:
            java.lang.String r0 = "none"
            r1.LJIIJ(r2, r0)
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r11.getFeedParamP()
            java.lang.String r1 = r0.getEventType()
            java.lang.String r0 = "dislike"
            X.C1675190taM.LJIIJJI(r10, r1, r0)
            return
        L82:
            r9 = r2
            goto L62
        L84:
            r5 = r2
        L85:
            r6 = r2
            if (r10 == 0) goto L89
            goto L46
        L89:
            r7 = r2
            goto L50
        L8b:
            r4 = r2
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1675200taN.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme, X.0tB6):void");
    }

    public static void LIZLLL(InterfaceC1659530tB6 context, Long l) {
        long jCurrentTimeMillis;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        String str;
        String imprId;
        String str2;
        String str3;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedEventCardInfo feedEventCardInfo2;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        LogPbBean logPbBean;
        FeedEventCardInfo feedEventCardInfo3;
        FeedEventCardInfo feedEventCardInfo4;
        FeedCardTemplateInfo feedCardTemplateInfo3;
        Intrinsics.checkNotNullParameter(context, "context");
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        LIZLLL = jCurrentTimeMillis;
        LJ = jCurrentTimeMillis;
        long jLongValue = 0;
        if (LIZJ != 0) {
            Aweme currentItem = context.feedDataContext().getCurrentItem();
            Set<String> set = C1675600tb1.LIZ;
            if (C1675600tb1.LIZLLL(currentItem)) {
                long j = jCurrentTimeMillis - LIZJ;
                LIZJ = 0L;
                Long l2 = LJI;
                if (l2 != null) {
                    jLongValue = l2.longValue();
                }
                LJI = Long.valueOf(jLongValue + j);
                String eventType = context.getFeedParamP().getEventType();
                String str4 = null;
                if (currentItem != null && (feedEventCardInfo4 = currentItem.feedEventCardInfo) != null && (feedCardTemplateInfo3 = feedEventCardInfo4.feedCardTemplate) != null) {
                    feedCardEventTrackInfo = feedCardTemplateInfo3.eventTrack;
                } else {
                    feedCardEventTrackInfo = null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1675190taM.LIZJ(currentItem, linkedHashMap);
                if (currentItem != null && (feedEventCardInfo3 = currentItem.feedEventCardInfo) != null) {
                    str = feedEventCardInfo3.businessId;
                } else {
                    str = null;
                }
                linkedHashMap.put("business_id", C1675190taM.LJIILL(currentItem, str));
                linkedHashMap.put("duration", String.valueOf(j));
                linkedHashMap.put("enter_from", eventType);
                if (currentItem != null && (logPbBean = currentItem.logPb) != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
                linkedHashMap.put("impr_id", imprId);
                linkedHashMap.put("is_pitaya", "0");
                linkedHashMap.put("main_card_type", C1675600tb1.LIZIZ(currentItem));
                if (currentItem != null && (feedEventCardInfo2 = currentItem.feedEventCardInfo) != null && (feedCardTemplateInfo2 = feedEventCardInfo2.feedCardTemplate) != null) {
                    str2 = feedCardTemplateInfo2.containerType;
                } else {
                    str2 = null;
                }
                linkedHashMap.put("main_container_type", str2);
                if (currentItem != null && (feedEventCardInfo = currentItem.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null) {
                    str3 = feedCardTemplateInfo.frameCardUniqueId;
                } else {
                    str3 = null;
                }
                linkedHashMap.put("card_unique_id", str3);
                if (feedCardEventTrackInfo != null) {
                    str4 = feedCardEventTrackInfo.transType;
                }
                linkedHashMap.put("trans_type", str4);
                linkedHashMap.put("card_impl_type", C1675600tb1.LIZ(currentItem));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("trans_tap_enter_staytime", linkedHashMap, "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "trackAlienCardLandingPageStayTime", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;J)V", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006a A[Catch: Exception -> 0x0078, LOOP:0: B:28:0x0064->B:30:0x006a, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x0078, blocks: (B:27:0x0056, B:28:0x0064, B:30:0x006a), top: B:66:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r12, java.lang.String r13, java.lang.String r14, com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType r15) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1675200taN.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType):void");
    }
}
