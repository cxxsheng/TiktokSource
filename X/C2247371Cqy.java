package X;

import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGreetCardInsertExp;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.AbsIMGreetFeedDataProvider;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api.FamiliarListFetcher;
import com.ss.android.ugc.aweme.im.sdk.feed.greet.IMGreetCardComponent;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.experiment.IMGreetCardMigrateNewExperiment;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Cqy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247371Cqy implements InterfaceC2247431Cr4 {
    public static final C2247371Cqy LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final Set<String> LJ;
    public static final Set<String> LJFF;
    public static final Set<String> LJI;
    public static final Set<String> LJII;
    public static final Set<String> LJIIIIZZ;
    public static final Set<String> LJIIIZ;
    public static final Set<String> LJIIJ;
    public static boolean LJIIJJI;
    public static AbsIMGreetFeedDataProvider LJIIL;
    public static final Map<String, C20300614Or> LJIILIIL;

    @Override // X.InterfaceC2247431Cr4
    public final void LIZ() {
        LJII.clear();
        LJFF.clear();
        LJIIJ.clear();
        LJIIIIZZ.clear();
        LJIIIZ.clear();
        LJ.clear();
    }

    public final Map<String, Object> LJI() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IMGreetCardInsertExp.LIZJ.getClass();
        linkedHashMap.put("familiar_feed_im_greet_card_v1", GsonUtil.LJIIJJI(IMGreetCardInsertExp.LJFF()));
        return linkedHashMap;
    }

    public static AbsIMGreetFeedDataProvider LJFF() {
        AbsIMGreetFeedDataProvider c2247361Cqx;
        if (LJIIJJI) {
            if (IMGreetCardInsertExp.LIZJ.LJI()) {
                c2247361Cqx = new C2247351Cqw();
            } else {
                c2247361Cqx = new C2247361Cqx();
            }
            c2247361Cqx.LIZ = LIZ;
            LJIIL = c2247361Cqx;
            LJIIJJI = false;
        }
        return LJIIL;
    }

    public static boolean LJIILJJIL() {
        String strLJ;
        if (!LJIILL()) {
            return false;
        }
        if (IMGreetCardInsertExp.LIZJ.LJI() || ((strLJ = LJIIIIZZ(null).LJ()) != null && strLJ.length() != 0)) {
            return true;
        }
        C1682500tm9.LIZJ("IMGreetCard 相关的轻互动资源获取失败");
        return false;
    }

    public static boolean LJIILL() {
        if (!IMGreetCardInsertExp.LIZJ.LJII()) {
            C1682500tm9.LIZJ("IMGreetCard isMatchInsertIMGreetCarPrerequisite 未命中朋友页分发打招呼实验");
            return false;
        }
        DefaultFlavorService.LIZIZ().isImReduction();
        if (C1754140vdh.LIZJ(PlatformAbility.LIZIZ.getAccount().getCurUser().getSecUid())) {
            C1682500tm9.LIZJ("IMGreetCard isMatchInsertIMGreetCarPrerequisite 命中轻互动反转实验");
            return false;
        }
        return true;
    }

    public final void LJIJJLI() {
        if (LJIILL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMGreetCard currentThread = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            IMLog.LIZ(StringBuilderCache.release(sb));
            TopKFriendsManager.LJIIIIZZ();
            FamiliarListFetcher.LIZ();
            LIZ();
        }
    }

    public final Aweme LJJII() {
        if (IMGreetCardMigrateNewExperiment.LIZ() || !LIZLLL() || !LJIIZILJ()) {
            return null;
        }
        if (C786402vT.LIZ() && IMGreetCardComponent.i.isEmpty()) {
            C1682500tm9.LIZJ("tryCreateIMGreetCardFakeAwemeInRecommend： 迁移实验开启，cardTickets is empty");
            return null;
        }
        return LJ(0, "homepage_hot");
    }

    public static boolean LJIIZILJ() {
        List<String> list;
        boolean z;
        Set setLIZIZ;
        IMGreetCardInsertExp iMGreetCardInsertExp = IMGreetCardInsertExp.LIZJ;
        boolean z2 = true;
        if ((!iMGreetCardInsertExp.LJI() && ((setLIZIZ = TopKFriendsManager.LIZIZ()) == null || setLIZIZ.isEmpty())) || (iMGreetCardInsertExp.LJI() && ((list = FamiliarListFetcher.LIZIZ) == null || list.isEmpty()))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMGreetCard feed meetCommonCondition 获取到的用户亲密度好友为空 return false TopKFriendsManager.getTopFriendList().isNullOrEmpty()) = ");
            Set setLIZIZ2 = TopKFriendsManager.LIZIZ();
            if (setLIZIZ2 != null && !setLIZIZ2.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            sb.append(z);
            sb.append(" FamiliarListFetcher.getFamiliarList().isNullOrEmpty()) = ");
            List<String> list2 = FamiliarListFetcher.LIZIZ;
            if (list2 != null && !list2.isEmpty()) {
                z2 = false;
            }
            sb.append(z2);
            C1682500tm9.LIZJ(StringBuilderCache.release(sb));
            return false;
        }
        if (LJIILJJIL()) {
            return true;
        }
        C1682500tm9.LIZJ("IMGreetCard feed isMatchInsertIMGreetCarPrerequisite return false");
        return false;
    }

    public final boolean LJIILLIIL() {
        if (IMGreetCardInsertExp.LIZJ.LJI()) {
            double dLJII = LJII();
            double d = 1.0d - dLJII;
            if (dLJII == 1.0d) {
                C1682500tm9.LIZ("IMGreetCard canInsertIMGreetCard imGreetProbability == 1.0 true");
            } else {
                if (d == 1.0d) {
                    C1682500tm9.LIZ("IMGreetCard canInsertIMGreetCard recUserProbability == 1.0 false");
                    return true;
                }
                double dRandom = Math.random();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMGreetCard 概率 PK，canInsertIMGreetCard random:");
                sb.append(dRandom);
                sb.append(" imGreetProbability:");
                sb.append(dLJII);
                C1682500tm9.LIZ(StringBuilderCache.release(sb));
                if (dRandom < dLJII) {
                    return false;
                }
                return true;
            }
        } else if (!LIZJ(LJII())) {
            return true;
        }
        return false;
    }

    public final void LJJIJ() {
        long jLJIIIZ = LJIIIZ(this, 0);
        long jLJJIII = C1754050vdY.LJ().LJJIII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTodayCalendar nowData = ");
        long j = 1000;
        sb.append(C192315105m.LIZ(jLJIIIZ * j));
        sb.append(" oldData = ");
        sb.append(C192315105m.LIZ(j * jLJJIII));
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        if (jLJIIIZ > jLJJIII) {
            C1754050vdY.LJ().LIZ.storeLong("key_familiar_feed_im_greet_next_insert_timestamp", Long.valueOf(jLJIIIZ).longValue());
            C1754050vdY.LJ().LIZ.storeInt("im_greet_card_show_count_one_day", 0);
            C1754050vdY.LJ().LIZ.storeInt("im_greet_card_show_count_one_day_in_recommend", 0);
            C1754050vdY.LJ().LIZ.storeInt("im_greet_card_show_count_one_day_in_familiar", 0);
        }
    }

    public static double LJII() {
        double dLJIIIZ;
        double dLJII;
        double dLJIIIIZZ;
        int curUserDoubleFollowCount = RelationService.INSTANCE.getCurUserDoubleFollowCount();
        if (curUserDoubleFollowCount >= 0) {
            if (curUserDoubleFollowCount < 6) {
                IMGreetCardInsertExp iMGreetCardInsertExp = IMGreetCardInsertExp.LIZJ;
                if (iMGreetCardInsertExp.LJI()) {
                    dLJIIIIZZ = iMGreetCardInsertExp.LIZIZ().LJIIL();
                } else {
                    dLJIIIIZZ = C2247381Cqz.LJIIIIZZ();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getIMGreetProbability 命中 0~20 ");
                sb.append(dLJIIIIZZ);
                C1682500tm9.LIZ(StringBuilderCache.release(sb));
                return dLJIIIIZZ;
            }
            if (curUserDoubleFollowCount < 61) {
                IMGreetCardInsertExp iMGreetCardInsertExp2 = IMGreetCardInsertExp.LIZJ;
                if (iMGreetCardInsertExp2.LJI()) {
                    dLJII = iMGreetCardInsertExp2.LIZIZ().LJIILJJIL();
                } else {
                    dLJII = C2247381Cqz.LJII();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getIMGreetProbability 命中 21 ~ 60 ");
                sb2.append(dLJII);
                sb2.append(' ');
                C1682500tm9.LIZ(StringBuilderCache.release(sb2));
                return dLJII;
            }
            IMGreetCardInsertExp iMGreetCardInsertExp3 = IMGreetCardInsertExp.LIZJ;
            if (iMGreetCardInsertExp3.LJI()) {
                dLJIIIZ = iMGreetCardInsertExp3.LIZIZ().LJIILIIL();
            } else {
                dLJIIIZ = C2247381Cqz.LJIIIZ();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getIMGreetProbability 命中 61 +  ");
            sb3.append(dLJIIIZ);
            C1682500tm9.LIZ(StringBuilderCache.release(sb3));
            return dLJIIIZ;
        }
        return 0.0d;
    }

    public final boolean LJIIL() {
        LJJIJ();
        long jLJJIII = C1754050vdY.LJ().LJJIII() * 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMGreetCard isItTimeToInsert 下次展示时间 = ");
        sb.append(C192315105m.LIZ(jLJJIII));
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        if (System.currentTimeMillis() < jLJJIII) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMGreetCard isItTimeToInsertToFamiliar 还没到下次展示时间 = ");
            sb2.append(C192315105m.LIZ(jLJJIII));
            C1682500tm9.LIZ(StringBuilderCache.release(sb2));
            return false;
        }
        int i = LIZIZ - C1754050vdY.LJ().LIZ.getInt("im_greet_card_show_count_one_day", 0);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("IMGreetCard isItTimeToInsertToFamiliar 总次数 当天还能展示次数 = ");
        sb3.append(i);
        sb3.append(" 配置值为");
        IMGreetCardInsertExp iMGreetCardInsertExp = IMGreetCardInsertExp.LIZJ;
        sb3.append(iMGreetCardInsertExp.LIZJ());
        C1682500tm9.LIZ(StringBuilderCache.release(sb3));
        if (i <= 0) {
            return false;
        }
        if (iMGreetCardInsertExp.LJI()) {
            int i2 = LIZJ - C1754050vdY.LJ().LIZ.getInt("im_greet_card_show_count_one_day_in_familiar", 0);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("IMGreetCard isItTimeToInsertToFamiliar 朋友页 当天还能展示次数 = ");
            sb4.append(i2);
            sb4.append(" 配置值为");
            sb4.append(iMGreetCardInsertExp.LIZIZ().LJFF());
            C1682500tm9.LIZ(StringBuilderCache.release(sb4));
            if (i2 <= 0) {
                return false;
            }
            return true;
        }
        return true;
    }

    static {
        AbsIMGreetFeedDataProvider c2247361Cqx;
        C2247371Cqy c2247371Cqy = new C2247371Cqy();
        LIZ = c2247371Cqy;
        IMGreetCardInsertExp iMGreetCardInsertExp = IMGreetCardInsertExp.LIZJ;
        LIZIZ = iMGreetCardInsertExp.LIZJ();
        LIZJ = iMGreetCardInsertExp.LIZIZ().LJFF();
        LIZLLL = iMGreetCardInsertExp.LIZIZ().LJI();
        LJ = new LinkedHashSet();
        LJFF = new LinkedHashSet();
        LJI = new LinkedHashSet();
        LJII = new LinkedHashSet();
        LJIIIIZZ = new LinkedHashSet();
        LJIIIZ = new LinkedHashSet();
        LJIIJ = new LinkedHashSet();
        C1748690vUu.LIZIZ(TopKFriendsManager.LIZIZ());
        if (iMGreetCardInsertExp.LJI()) {
            c2247361Cqx = new C2247351Cqw();
        } else {
            c2247361Cqx = new C2247361Cqx();
        }
        c2247361Cqx.LIZ = c2247371Cqy;
        LJIIL = c2247361Cqx;
        C20437814rN.LIZ().LIZ(new InterfaceC20452714tm() { // from class: X.14vL
            @Override // X.InterfaceC20452714tm
            public final void onAccountChange(AccountChangeType type, C20440214rl c20440214rl) {
                Intrinsics.checkNotNullParameter(type, "type");
                C2247371Cqy.LJIIJJI = true;
            }
        });
        String string = C1754050vdY.LJ().LIZ.getString("key_familiar_feed_im_greet_user_ab_key", "");
        String strLJIIJ = LJIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMGreetCard resetLocalDataIfNeed IMSPUtils.get() = ");
        sb.append(C1754050vdY.LJ());
        sb.append(" source = ");
        sb.append("init");
        sb.append(" lastKey == newKey = ");
        sb.append(Intrinsics.areEqual(string, strLJIIJ));
        sb.append(" lastKey = ");
        sb.append(string);
        sb.append(" newKey = ");
        sb.append(strLJIIJ);
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        if (string == null || string.length() == 0 || !Intrinsics.areEqual(string, strLJIIJ)) {
            C1754050vdY.LJ().LIZ.storeInt("key_familiar_feed_im_greet_card_inserted_count", 0);
            C1754050vdY.LJ().LIZ.storeInt("key_familiar_feed_recommend_user_card_inserted_count", 0);
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.LIZ.storeString("key_familiar_feed_im_greet_user_ab_key", LJIIJ());
        }
        LJIILIIL = new LinkedHashMap();
    }

    public static String LJIIJ() {
        String uid;
        String strRelease;
        double dLJIIIIZZ;
        double dLJII;
        double dLJIIIZ;
        int iLJIIJ;
        int iLJIIJJI;
        StringBuilder sb = StringBuilderCache.get();
        User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
        if (curUser != null) {
            uid = curUser.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append('_');
        sb.append(LJII());
        sb.append('_');
        IMGreetCardInsertExp iMGreetCardInsertExp = IMGreetCardInsertExp.LIZJ;
        if (iMGreetCardInsertExp.LJI()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iMGreetCardInsertExp.LJI());
            sb2.append('_');
            if (iMGreetCardInsertExp.LJI()) {
                dLJIIIIZZ = iMGreetCardInsertExp.LIZIZ().LJIIL();
            } else {
                dLJIIIIZZ = C2247381Cqz.LJIIIIZZ();
            }
            sb2.append(dLJIIIIZZ);
            sb2.append('_');
            if (iMGreetCardInsertExp.LJI()) {
                dLJII = iMGreetCardInsertExp.LIZIZ().LJIILJJIL();
            } else {
                dLJII = C2247381Cqz.LJII();
            }
            sb2.append(dLJII);
            sb2.append('_');
            if (iMGreetCardInsertExp.LJI()) {
                dLJIIIZ = iMGreetCardInsertExp.LIZIZ().LJIILIIL();
            } else {
                dLJIIIZ = C2247381Cqz.LJIIIZ();
            }
            sb2.append(dLJIIIZ);
            sb2.append('_');
            sb2.append(iMGreetCardInsertExp.LJ());
            sb2.append('_');
            sb2.append(iMGreetCardInsertExp.LIZIZ().LJIIJJI());
            sb2.append('_');
            sb2.append(iMGreetCardInsertExp.LIZIZ().LJIIJ());
            sb2.append('_');
            if (iMGreetCardInsertExp.LJI()) {
                iLJIIJ = iMGreetCardInsertExp.LIZIZ().LJIILLIIL();
            } else {
                iLJIIJ = C2247381Cqz.LJIIJ();
            }
            sb2.append(iLJIIJ);
            sb2.append('_');
            if (iMGreetCardInsertExp.LJI()) {
                iLJIIJJI = iMGreetCardInsertExp.LIZIZ().LJIILL();
            } else {
                iLJIIJJI = C2247381Cqz.LJIIJJI();
            }
            sb2.append(iLJIIJJI);
            sb2.append('_');
            sb2.append(iMGreetCardInsertExp.LIZIZ().LIZ());
            sb2.append('_');
            sb2.append(iMGreetCardInsertExp.LIZIZ().LIZJ());
            sb2.append('_');
            sb2.append(iMGreetCardInsertExp.LIZIZ().LIZIZ());
            sb2.append('_');
            sb2.append(iMGreetCardInsertExp.LIZIZ().LJI());
            sb2.append('_');
            sb2.append(iMGreetCardInsertExp.LIZIZ().LJFF());
            strRelease = sb2.toString();
        } else {
            C2247381Cqz c2247381Cqz = C2247381Cqz.LIZJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(C2247381Cqz.LJIIL());
            sb3.append('_');
            sb3.append(C2247381Cqz.LJIIIIZZ());
            sb3.append('_');
            sb3.append(C2247381Cqz.LJII());
            sb3.append('_');
            sb3.append(C2247381Cqz.LJIIIZ());
            sb3.append('_');
            sb3.append(C2247381Cqz.LIZLLL());
            sb3.append('_');
            sb3.append(C2247381Cqz.LJ());
            sb3.append('_');
            sb3.append(C2247381Cqz.LJFF());
            sb3.append('_');
            sb3.append(C2247381Cqz.LJI());
            sb3.append('_');
            sb3.append(C2247381Cqz.LJIIJ());
            sb3.append('_');
            sb3.append(C2247381Cqz.LJIIJJI());
            sb3.append('_');
            sb3.append(C2247381Cqz.LIZJ());
            strRelease = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("IMGreetCard IMGreetCardInsertExp.value = ");
        sb4.append(iMGreetCardInsertExp.LIZIZ());
        IMLog.LIZ(StringBuilderCache.release(sb4));
        return strRelease2;
    }

    public final boolean LIZLLL() {
        int iIntValue;
        Integer intOrNull;
        if (!LJIILJJIL()) {
            return false;
        }
        LJJIJ();
        long jLJJIII = C1754050vdY.LJ().LJJIII() * 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMGreetCard isItTimeToInsertToRecommend 下次展示时间 = ");
        sb.append(C192315105m.LIZ(jLJJIII));
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        if (System.currentTimeMillis() < jLJJIII) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMGreetCard isItTimeToInsertToRecommend 还没到下次展示时间 = ");
            sb2.append(C192315105m.LIZ(jLJJIII));
            C1682500tm9.LIZ(StringBuilderCache.release(sb2));
        } else {
            int i = LIZIZ - C1754050vdY.LJ().LIZ.getInt("im_greet_card_show_count_one_day", 0);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("IMGreetCard isItTimeToInsertToRecommend 总次数 当天还能展示次数 = ");
            sb3.append(i);
            sb3.append(" 配置值为");
            IMGreetCardInsertExp iMGreetCardInsertExp = IMGreetCardInsertExp.LIZJ;
            sb3.append(iMGreetCardInsertExp.LIZJ());
            C1682500tm9.LIZ(StringBuilderCache.release(sb3));
            if (i > 0) {
                int i2 = LIZLLL - C1754050vdY.LJ().LIZ.getInt("im_greet_card_show_count_one_day_in_recommend", 0);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("IMGreetCard isItTimeToInsertToRecommend 推荐页 当天还能展示次数 = ");
                sb4.append(i2);
                sb4.append(" 配置值为");
                sb4.append(iMGreetCardInsertExp.LIZIZ().LJI());
                C1682500tm9.LIZ(StringBuilderCache.release(sb4));
                if (i2 > 0) {
                    int iLJ = RelationService.INSTANCE.abService().LJ();
                    if (iMGreetCardInsertExp.LJI()) {
                        iIntValue = iMGreetCardInsertExp.LIZIZ().LJIIIIZZ();
                    } else {
                        String str = C2247381Cqz.LIZJ.LIZIZ().get("im_greet_card_insert_count_one_feed_in_recommend");
                        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                            iIntValue = intOrNull.intValue();
                        } else {
                            iIntValue = 1;
                        }
                    }
                    if (iLJ < iIntValue) {
                        return true;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("IMGreetCard feed tryCreateIMGreetCardFakeAwemeInRecommend: insertedCount=");
                    sb5.append(iLJ);
                    sb5.append(" 超过 一次内能在推荐页插入打招呼卡片的次数 maxShowTimesOneDayInRecommend=");
                    sb5.append(iIntValue);
                    sb5.append(", return");
                    C1682500tm9.LIZJ(StringBuilderCache.release(sb5));
                }
            }
        }
        C1682500tm9.LIZJ("IMGreetCard feed 主页卡片单独频控  canInsertIMGreetCardInRecommend ，return");
        return false;
    }

    public static EntryLightInteractionConf LJIIIIZZ(String str) {
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = LightInteractionService.LIZIZ.LJIIIIZZ("feed_hello_card", str);
        if (entryLightInteractionConfLJIIIIZZ == null) {
            return new EntryLightInteractionConf();
        }
        return entryLightInteractionConfLJIIIIZZ;
    }

    public static void LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        aweme.appendMobParam("im_greet_single_card_unique_key", string);
    }

    public static void LJJI(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetWeakNegative reason： ");
        sb.append(source);
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        C1754050vdY.LJ().LIZ.storeInt("key_familiar_feed_im_greet_weak_negative_feedback", 0);
    }

    public static void LJIIJJI(User user) {
        String str;
        List<String> urlList;
        UrlModel urlModel = user.avatar168x168;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
        } else {
            str = null;
        }
        String uid = user.getUid();
        if (uid != null && !StringsKt__StringsKt.isBlank(uid) && str != null && !StringsKt__StringsKt.isBlank(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uid=");
            sb.append(uid);
            sb.append(", nickname=");
            String nickname = user.getNickname();
            if (nickname == null) {
                nickname = "";
            }
            sb.append(nickname);
            new Pair(str, StringBuilderCache.release(sb));
        }
    }

    public final boolean LIZJ(double d) {
        int i = C1754050vdY.LJ().LIZ.getInt("key_familiar_feed_im_greet_card_inserted_count", 0);
        int i2 = C1754050vdY.LJ().LIZ.getInt("key_familiar_feed_recommend_user_card_inserted_count", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canInsertIMGreetCard imGreetShowCount = ");
        sb.append(i);
        sb.append("  recUserShowCount = ");
        sb.append(i2);
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        double d2 = 1.0d - d;
        if (d == 1.0d) {
            C1682500tm9.LIZ("canInsertIMGreetCard imGreetProbability == 1.0 true");
            return true;
        }
        if (d2 == 1.0d) {
            C1682500tm9.LIZ("canInsertIMGreetCard recUserProbability == 1.0 false");
            return false;
        }
        double d3 = i * d2;
        double d4 = i2 * d;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("canInsertIMGreetCard insertRecUser:");
        sb2.append(d4);
        sb2.append(" insertIMGreet:");
        sb2.append(d3);
        C1682500tm9.LIZ(StringBuilderCache.release(sb2));
        if (d3 == d4) {
            if (Math.random() >= d2) {
                return false;
            }
            return true;
        }
        if (d3 > d4) {
            return false;
        }
        return true;
    }

    public final boolean LJIILIIL(int i) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            IMLog.i("IMGreetCard 未成年人模式");
            return false;
        }
        IMGreetCardInsertExp iMGreetCardInsertExp = IMGreetCardInsertExp.LIZJ;
        if (!iMGreetCardInsertExp.LJII()) {
            IMLog.i("FamiliarFeedCreateGroupCard IMGreetCard", "【打招呼】不满足自身实验");
            return false;
        }
        if (!LJIILL()) {
            return false;
        }
        if (!LJIIL()) {
            IMLog.i("FamiliarFeedCreateGroupCard IMGreetCard", "【打招呼】不满足朋友页频控");
            return false;
        }
        int iLIZLLL = iMGreetCardInsertExp.LIZLLL();
        if (i >= iLIZLLL) {
            IMLog.i("FamiliarFeedCreateGroupCard", "【打招呼】不满足 一次内能在朋友页插入打招呼卡片的次数");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMGreetCard tryCreateIMGreetCardFakeAweme: insertedCount=");
            sb.append(i);
            sb.append(" 超过 maxShowTimesOneDayInFamiliar=");
            sb.append(iLIZLLL);
            sb.append(", return");
            C1682500tm9.LIZJ(StringBuilderCache.release(sb));
            return false;
        }
        return true;
    }

    public final void LJJIIZ(int i) {
        C1754050vdY.LJ().LIZ.storeLong("key_familiar_feed_im_greet_next_insert_timestamp", Long.valueOf(LJIIIZ(this, i)).longValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMGreetCard updateNextInsertTime 更新下次展示时间 = ");
        sb.append(C192315105m.LIZ(C1754050vdY.LJ().LJJIII() * 1000));
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        C1754050vdY.LJ().LIZ.storeInt("im_greet_card_show_count_one_day", 0);
        C1754050vdY.LJ().LIZ.storeInt("im_greet_card_show_count_one_day_in_recommend", 0);
        C1754050vdY.LJ().LIZ.storeInt("im_greet_card_show_count_one_day_in_familiar", 0);
    }

    public final void LJJIIZI(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (IMGreetCardInsertExp.LIZJ.LJII()) {
            Set<String> set = LJFF;
            if (!set.contains(aid)) {
                int i = C1754050vdY.LJ().LIZ.getInt("key_familiar_feed_recommend_user_card_inserted_count", 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateRecommendUserCardShow count = ");
                sb.append(i);
                C1682500tm9.LIZ(StringBuilderCache.release(sb));
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                c1754050vdYLJ.LIZ.storeInt("key_familiar_feed_recommend_user_card_inserted_count", c1754050vdYLJ.LIZ.getInt("key_familiar_feed_recommend_user_card_inserted_count", 0) + 1);
                set.add(aid);
                return;
            }
            return;
        }
        C1754050vdY.LJ().LIZ.storeInt("key_familiar_feed_recommend_user_card_inserted_count", 0);
    }

    public static void LJJIII(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Set<String> set = LJFF;
        if (!set.contains(aid)) {
            int i = C1754050vdY.LJ().LIZ.getInt("key_familiar_feed_im_greet_card_inserted_count", 0);
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.LIZ.storeInt("key_familiar_feed_im_greet_card_inserted_count", c1754050vdYLJ.LIZ.getInt("key_familiar_feed_im_greet_card_inserted_count", 0) + 1);
            set.add(aid);
            if (IMGreetCardInsertExp.LIZJ.LJI()) {
                C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                c1754050vdYLJ2.LIZ.storeInt("key_familiar_feed_im_user_profile_candidate_data_index", c1754050vdYLJ2.LJJIIZ() + 1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateIMGreetCardShow count = ");
                sb.append(i);
                sb.append(" 朋友主页卡 index 为 ");
                sb.append(C1754050vdY.LJ().LJJIIZ());
                C1682500tm9.LIZ(StringBuilderCache.release(sb));
                return;
            }
            C1754050vdY c1754050vdYLJ3 = C1754050vdY.LJ();
            c1754050vdYLJ3.LIZ.storeInt("key_familiar_feed_im_greet_single_candidate_data_index", c1754050vdYLJ3.LJJIIJ() + 1);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateIMGreetCardShow count = ");
            sb2.append(i);
            sb2.append(" 单人 index 为 ");
            sb2.append(C1754050vdY.LJ().LJJIIJ());
            C1682500tm9.LIZ(StringBuilderCache.release(sb2));
        }
    }

    public static long LJIIIZ(C2247371Cqy c2247371Cqy, int i) {
        c2247371Cqy.getClass();
        Calendar calendar = Calendar.getInstance();
        if (calendar.get(11) < 8) {
            calendar.add(6, i - 1);
        } else {
            calendar.add(6, i);
        }
        calendar.set(11, 8);
        calendar.set(12, 0);
        calendar.set(13, 0);
        return calendar.getTimeInMillis() / 1000;
    }

    public final Aweme LJJIFFI(int i, int i2) {
        if (IMGreetCardMigrateNewExperiment.LIZ()) {
            return null;
        }
        IMGreetCardInsertExp iMGreetCardInsertExp = IMGreetCardInsertExp.LIZJ;
        if (!iMGreetCardInsertExp.LJII()) {
            IMLog.e("FamiliarFeedCreateGroupCard IMGreetCard", "【打招呼】不满足自身实验");
            return null;
        }
        if (!LJIIZILJ()) {
            IMLog.e("FamiliarFeedCreateGroupCard IMGreetCard", "【打招呼】不满足meetCommonCondition");
            return null;
        }
        if (!LJIIL()) {
            IMLog.e("FamiliarFeedCreateGroupCard IMGreetCard", "【打招呼】不满足朋友页频控");
            return null;
        }
        int iLIZLLL = iMGreetCardInsertExp.LIZLLL();
        if (i2 >= iLIZLLL) {
            IMLog.e("FamiliarFeedCreateGroupCard", "【打招呼】不满足 一次内能在朋友页插入打招呼卡片的次数");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMGreetCard tryCreateIMGreetCardFakeAweme: insertedCount=");
            sb.append(i2);
            sb.append(" 超过 maxShowTimesOneDayInFamiliar=");
            sb.append(iLIZLLL);
            sb.append(", return");
            C1682500tm9.LIZJ(StringBuilderCache.release(sb));
            return null;
        }
        return LJ(i, "homepage_familiar");
    }

    public static Aweme LJ(int i, String str) {
        User user;
        User user2;
        String uid;
        if (IMGreetCardInsertExp.LIZJ.LJI()) {
            List<User> listLIZIZ = LJFF().LIZIZ(i, str);
            if (listLIZIZ != null) {
                user2 = (User) CollectionsKt___CollectionsKt.first((List) listLIZIZ);
                if (user2 != null) {
                    LJIIJJI(user2);
                    String uid2 = user2.getUid();
                    if (uid2 != null) {
                        Aweme aweme = new Aweme();
                        aweme.setAwemeType(6099);
                        LIZIZ(aweme);
                        aweme.setAuthor(user2);
                        aweme.setAid(C2247271Cqo.LIZ(uid2));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("IMGreetCard createIMGreetCardFakeAweme aid = ");
                        sb.append(aweme.getAid());
                        sb.append(", user = ");
                        sb.append(user2.getUid());
                        C1682500tm9.LIZ(StringBuilderCache.release(sb));
                        return aweme;
                    }
                }
            } else {
                user2 = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMGreetCard createIMGreetCardFakeAweme 失败，user:");
            sb2.append(user2);
            sb2.append(", user?.uid:");
            if (user2 != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            sb2.append(uid);
            C1682500tm9.LIZ(StringBuilderCache.release(sb2));
        } else {
            List<User> listLIZ = LJFF().LIZ(i);
            if (listLIZ != null && (user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
                LJIIJJI(user);
                String uid3 = user.getUid();
                if (uid3 != null) {
                    Aweme aweme2 = new Aweme();
                    aweme2.setAwemeType(6099);
                    LIZIZ(aweme2);
                    aweme2.setAuthor(user);
                    aweme2.setAid(C2247271Cqo.LIZ(uid3));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("IMGreetCard 插入单卡Aweme aid = ");
                    sb3.append(aweme2.getAid());
                    sb3.append(", user = ");
                    sb3.append(user.getUid());
                    IMLog.LIZ(StringBuilderCache.release(sb3));
                    return aweme2;
                }
            }
        }
        return null;
    }

    public final void LJJIIJ(String str, Function0<Unit> updateRecCardCount) {
        Intrinsics.checkNotNullParameter(updateRecCardCount, "updateRecCardCount");
        if (str != null) {
            Set<String> set = LJ;
            if (!set.contains(str)) {
                set.add(str);
                LJJIJ();
                int i = C1754050vdY.LJ().LIZ.getInt("im_greet_card_show_count_one_day", 0) + 1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FamiliarFeedInsertIMGreetCardManager  updateLeftCountsAfterCardImpression 一天内可展示的打招呼卡片 已展示次数 ");
                sb.append(i);
                C1682500tm9.LIZ(StringBuilderCache.release(sb));
                C1754050vdY.LJ().LIZ.storeInt("im_greet_card_show_count_one_day", i);
                int i2 = C1754050vdY.LJ().LIZ.getInt("im_greet_card_show_count_one_day_in_familiar", 0) + 1;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("FamiliarFeedInsertIMGreetCardManager  updateLeftCountsAfterCardImpression 朋友页 一天内可展示的打招呼卡片 已展示次数 ");
                sb2.append(i2);
                C1682500tm9.LIZ(StringBuilderCache.release(sb2));
                C1754050vdY.LJ().LIZ.storeInt("im_greet_card_show_count_one_day_in_familiar", i2);
                IMGreetCardInsertExp iMGreetCardInsertExp = IMGreetCardInsertExp.LIZJ;
                if (i > iMGreetCardInsertExp.LIZIZ().LIZ()) {
                    C1682500tm9.LIZ("updateLeftCountsAfterCardImpression 需要占用总的推人次数");
                    RelationService.INSTANCE.getFeedRecUserCardCommonKeva().LIZIZ(str);
                } else if (i2 > iMGreetCardInsertExp.LIZIZ().LIZIZ()) {
                    C1682500tm9.LIZ("updateLeftCountsAfterCardImpression 需要占用朋友页加总推人次数");
                    updateRecCardCount.invoke();
                } else {
                    C1682500tm9.LIZ("updateLeftCountsAfterCardImpression 无需占用总推人次数");
                }
                int i3 = C1754050vdY.LJ().LIZ.getInt("im_greet_card_show_count_one_day_in_recommend", 0);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("IMGreetCard updateLeftCountsAfterCardImpressionInRecommend 推荐页 一天内可展示的打招呼卡片 已展示次数 ");
                sb3.append(i3);
                C1682500tm9.LIZ(StringBuilderCache.release(sb3));
                if ((i >= LIZIZ || i2 >= LIZJ) && i3 >= LIZLLL) {
                    LJJIIZ(1);
                    C1754050vdY.LJ().LIZ.storeInt("im_greet_card_show_count_one_day_in_recommend", 0);
                    C1754050vdY.LJ().LIZ.storeInt("im_greet_card_show_count_one_day_in_familiar", 0);
                }
                FamiliarTabService.INSTANCE.getFamiliarFeedNonVideoContentControlManager().LIZIZ(str);
            }
        }
    }

    public final void LJJIIJZLJL(String str, Function0<Unit> updateRecCardCount) {
        Intrinsics.checkNotNullParameter(updateRecCardCount, "updateRecCardCount");
        if (str != null) {
            Set<String> set = LJ;
            if (!set.contains(str)) {
                set.add(str);
                LJJIJ();
                int i = C1754050vdY.LJ().LIZ.getInt("im_greet_card_show_count_one_day", 0) + 1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMGreetCard updateLeftCountsAfterCardImpressionInRecommend 一天内可展示的打招呼卡片 已展示次数 ");
                sb.append(i);
                C1682500tm9.LIZ(StringBuilderCache.release(sb));
                C1754050vdY.LJ().LIZ.storeInt("im_greet_card_show_count_one_day", i);
                int i2 = C1754050vdY.LJ().LIZ.getInt("im_greet_card_show_count_one_day_in_recommend", 0) + 1;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMGreetCard updateLeftCountsAfterCardImpressionInRecommend 推荐页 一天内可展示的打招呼卡片 已展示次数 ");
                sb2.append(i2);
                C1682500tm9.LIZ(StringBuilderCache.release(sb2));
                C1754050vdY.LJ().LIZ.storeInt("im_greet_card_show_count_one_day_in_recommend", i2);
                IMGreetCardInsertExp iMGreetCardInsertExp = IMGreetCardInsertExp.LIZJ;
                if (i > iMGreetCardInsertExp.LIZIZ().LIZ()) {
                    C1682500tm9.LIZ("updateLeftCountsAfterCardImpressionInRecommend 需要占用推人次数");
                    RelationService.INSTANCE.getFeedRecUserCardCommonKeva().LIZIZ(str);
                } else if (i2 > iMGreetCardInsertExp.LIZIZ().LIZJ()) {
                    C1682500tm9.LIZ("updateLeftCountsAfterCardImpressionInRecommend 需要占feed页加总推人次数");
                    updateRecCardCount.invoke();
                } else {
                    C1682500tm9.LIZ("updateLeftCountsAfterCardImpressionInRecommend 无需占用推人次数");
                }
                int i3 = C1754050vdY.LJ().LIZ.getInt("im_greet_card_show_count_one_day_in_familiar", 0);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("FamiliarFeedInsertIMGreetCardManager  updateLeftCountsAfterCardImpressionInRecommend 朋友页 一天内可展示的打招呼卡片 已展示次数 ");
                sb3.append(i3);
                C1682500tm9.LIZ(StringBuilderCache.release(sb3));
                if ((i >= LIZIZ || i2 >= LIZLLL) && i3 >= LIZJ) {
                    LJJIIZ(1);
                    C1754050vdY.LJ().LIZ.storeInt("im_greet_card_show_count_one_day_in_recommend", 0);
                    C1754050vdY.LJ().LIZ.storeInt("im_greet_card_show_count_one_day_in_familiar", 0);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("FamiliarFeedInsertIMGreetCardManager  updateLeftCountsAfterCardImpressionInRecommend 更新后 推荐页次数 ");
                    sb4.append(C1754050vdY.LJ().LIZ.getInt("im_greet_card_show_count_one_day_in_recommend", 0));
                    sb4.append(" 朋友页次数 ");
                    sb4.append(C1754050vdY.LJ().LIZ.getInt("im_greet_card_show_count_one_day_in_familiar", 0));
                    C1682500tm9.LIZ(StringBuilderCache.release(sb4));
                }
            }
        }
    }

    public static void LJIJ(String enterFrom, User user, String isOnLine) {
        String uid;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(isOnLine, "isOnLine");
        if (user != null && (uid = user.getUid()) != null) {
            Set<String> set = LJII;
            if (!set.contains(uid)) {
                LJIJI(enterFrom, uid, "show", isOnLine);
                set.add(uid);
            }
        }
    }

    public static void LJIJI(String enterFrom, String recUserId, String eventType, String isOnLine) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(recUserId, "recUserId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(isOnLine, "isOnLine");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hello_card", MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", enterFrom), TuplesKt.to("rec_user_id", recUserId), TuplesKt.to("event_type", eventType), TuplesKt.to("is_red_hello_button", String.valueOf(0)), TuplesKt.to("card_type", "big"), TuplesKt.to("is_video_show", String.valueOf(1)), TuplesKt.to("is_online", isOnLine)), "com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.FamiliarFeedInsertIMGreetCardManager", "com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.FamiliarFeedInsertIMGreetCardManager", "mobHelloCard", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "0");
    }

    public final void LJIL(int i, String enterFrom, String str, String str2, String isOnLine, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(isOnLine, "isOnLine");
        if (str == null) {
            return;
        }
        if (z) {
            Set<String> set = LJIIIZ;
            if (!set.contains(str) && i == 3) {
                if (str2 == null) {
                    str2 = "";
                }
                LJIJI(enterFrom, str2, FreeSpaceBox.TYPE, isOnLine);
            }
            IMGreetCardInsertExp iMGreetCardInsertExp = IMGreetCardInsertExp.LIZJ;
            if (iMGreetCardInsertExp.LJI()) {
                if (i != 1 && i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            Set<String> set2 = LJIIIIZZ;
                            if (!set2.contains(str) && iMGreetCardInsertExp.LIZIZ().LJIIJ() != 0) {
                                set2.add(str);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("更新退场天数 - 以后再说 ");
                                sb.append(iMGreetCardInsertExp.LIZIZ().LJIIJ());
                                C1682500tm9.LIZ(StringBuilderCache.release(sb));
                                LJJIIZ(iMGreetCardInsertExp.LIZIZ().LJIIJ() + 1);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    Set<String> set3 = LJIIIIZZ;
                    if (set3.contains(str) || iMGreetCardInsertExp.LIZIZ().LJIIJJI() == 0) {
                        return;
                    }
                    set3.add(str);
                    set.add(str);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("更新退场天数 - skip ");
                    sb2.append(iMGreetCardInsertExp.LIZIZ().LJIIJJI());
                    C1682500tm9.LIZ(StringBuilderCache.release(sb2));
                    LJJIIZ(iMGreetCardInsertExp.LIZIZ().LJIIJJI() + 1);
                    return;
                }
                Set<String> set4 = LJIIJ;
                if (set4.contains(str) || iMGreetCardInsertExp.LJ() == 0) {
                    return;
                }
                set4.add(str);
                LJIIIIZZ.add(str);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("更新退场天数 - 关闭或者长按 ");
                sb3.append(iMGreetCardInsertExp.LJ());
                C1682500tm9.LIZ(StringBuilderCache.release(sb3));
                LJJIIZ(iMGreetCardInsertExp.LJ() + 1);
                return;
            }
            if (i != 1 && i != 2) {
                if (i == 3 || i == 4) {
                    Set<String> set5 = LJIIIIZZ;
                    if (set5.contains(str)) {
                        return;
                    }
                    set5.add(str);
                    if (i == 3) {
                        set.add(str);
                    }
                    C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                    c1754050vdYLJ.LIZ.storeInt("key_familiar_feed_im_greet_weak_negative_feedback", c1754050vdYLJ.LIZ.getInt("key_familiar_feed_im_greet_weak_negative_feedback", 0) + 1);
                }
            } else {
                Set<String> set6 = LJIIJ;
                if (set6.contains(str)) {
                    return;
                }
                set6.add(str);
                LJIIIIZZ.add(str);
                C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                c1754050vdYLJ2.LIZ.storeInt("key_familiar_feed_im_greet_weak_negative_feedback", c1754050vdYLJ2.LIZ.getInt("key_familiar_feed_im_greet_weak_negative_feedback", 0) + 1);
                C1754050vdY c1754050vdYLJ3 = C1754050vdY.LJ();
                c1754050vdYLJ3.LIZ.storeInt("key_familiar_feed_im_greet_strong_negative_feedback", c1754050vdYLJ3.LIZ.getInt("key_familiar_feed_im_greet_strong_negative_feedback", 0) + 1);
            }
            int i2 = C1754050vdY.LJ().LIZ.getInt("key_familiar_feed_im_greet_weak_negative_feedback", 0);
            int i3 = C1754050vdY.LJ().LIZ.getInt("key_familiar_feed_im_greet_strong_negative_feedback", 0);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("IMGreetCard updateReduceIMGreet weakCount = ");
            sb4.append(i2);
            sb4.append(", strongCount = ");
            sb4.append(i3);
            sb4.append(' ');
            C1682500tm9.LIZ(StringBuilderCache.release(sb4));
            if (i2 >= C2247381Cqz.LJFF()) {
                LJJIIZ(C2247381Cqz.LJI() + 1);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("IMGreetCard updateReduceIMGreet weakExit = ");
                sb5.append(C2247381Cqz.LJI());
                C1682500tm9.LIZJ(StringBuilderCache.release(sb5));
                C1754050vdY.LJ().LIZ.storeInt("key_familiar_feed_im_greet_weak_negative_feedback", 0);
            }
            if (i3 < C2247381Cqz.LIZLLL()) {
                return;
            }
            LJJIIZ(C2247381Cqz.LJ() + 1);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("IMGreetCard updateReduceIMGreet strongExit = ");
            sb6.append(C2247381Cqz.LJ());
            C1682500tm9.LIZJ(StringBuilderCache.release(sb6));
            C1754050vdY.LJ().LIZ.storeInt("key_familiar_feed_im_greet_strong_negative_feedback", 0);
            return;
        }
        Set<String> set7 = LJIIIZ;
        if (set7.contains(str)) {
            return;
        }
        set7.add(str);
        LJJI("未进行快速滑动，重置弱反馈");
    }
}
