package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.helper.HighlightPlayHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.model.DeliveryResponse;
import com.ss.android.ugc.aweme.payment.util.paymentUtil.LVideoAdsDataBuilder;
import com.ss.android.ugc.aweme.payment.util.paymentUtil.PaymentBaseDataBuilder;
import com.ss.android.ugc.aweme.payment.util.paymentUtil.PaymentPaidDataBuilder;
import com.ss.android.ugc.aweme.payment.util.paymentUtil.PaymentType;
import com.ss.android.ugc.aweme.payment.util.paymentUtil.PlayletAdsDataBuilder;
import com.ss.android.ugc.aweme.payment.util.paymentUtil.PlayletAheadDataBuilder;
import com.ss.android.ugc.aweme.payment.util.paymentUtil.PlayletVipCardDataBuilder;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.AdEpisodeAwardInfo;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import com.ss.ugc.aweme.LVideoAdPreviewConfig;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoHighLight;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0u6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695390u6w {
    public static final List<InterfaceC1695490u76> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1695490u76[]{PaymentBaseDataBuilder.LIZ, LVideoAdsDataBuilder.LIZ, PlayletAdsDataBuilder.LIZ, PaymentPaidDataBuilder.LIZ, PlayletVipCardDataBuilder.LIZ, PlayletAheadDataBuilder.LIZ, new InterfaceC1695490u76() { // from class: X.0u73
        @Override // X.InterfaceC1695490u76
        public final boolean LIZ(Set<? extends PaymentType> types) {
            Intrinsics.checkNotNullParameter(types, "types");
            return types.contains(PaymentType.LVIDEO_VIP);
        }

        @Override // X.InterfaceC1695490u76
        public final C1695330u6q LIZIZ(Aweme aweme, C1695330u6q paymentData) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(paymentData, "paymentData");
            C1695500u77 c1695500u77 = new C1695500u77();
            c1695500u77.LIZ = C1693090u3E.LJIJI(aweme);
            paymentData.LJIIIIZZ = c1695500u77;
            return paymentData;
        }
    }});

    public static DeliveryResponse LIZ(C1693640u47 payResult) {
        Intrinsics.checkNotNullParameter(payResult, "payResult");
        DeliveryResponse deliveryResponse = new DeliveryResponse();
        deliveryResponse.LIZ = payResult.LIZ;
        List<Integer> list = payResult.LJFF;
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        deliveryResponse.LIZIZ = list;
        return deliveryResponse;
    }

    public static C1695330u6q LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (C1693080u3D.LIZLLL(aweme) && aweme.isCopyRightLongVideo()) {
            linkedHashSet.add(PaymentType.LVIDEO_IAP);
        }
        if (C1693080u3D.LJIIJ(aweme)) {
            linkedHashSet.add(PaymentType.LVIDEO_IAA);
        }
        if (C1693080u3D.LIZLLL(aweme)) {
            linkedHashSet.add(PaymentType.PLAYLET_IAP);
        }
        if (C1693080u3D.LIZJ(aweme) || C1693090u3E.LJIIL(aweme)) {
            linkedHashSet.add(PaymentType.PLAYLET_IAA);
        }
        if (C1693080u3D.LJIILL(aweme) && !C1693080u3D.LIZJ(aweme)) {
            linkedHashSet.add(PaymentType.PLAYLET_VIP_CARD);
        }
        if (C1693080u3D.LJIILJJIL(aweme)) {
            linkedHashSet.add(PaymentType.PLAYLET_AHEAD);
        }
        if (C1693080u3D.LJIILIIL(aweme)) {
            linkedHashSet.add(PaymentType.LVIDEO_VIP);
        }
        C1695330u6q c1695330u6q = new C1695330u6q();
        for (InterfaceC1695490u76 interfaceC1695490u76 : LIZ) {
            if (interfaceC1695490u76.LIZ(linkedHashSet)) {
                interfaceC1695490u76.LIZIZ(aweme, c1695330u6q);
            }
        }
        return c1695330u6q;
    }

    public static Pair LIZJ(Aweme aweme) {
        boolean z;
        long jLIZLLL;
        LVideoHighLight lVideoHighLight;
        EpisodeInfoStructNew episodeInfoStructNew;
        long j;
        if (aweme != null && C1693080u3D.LIZLLL(aweme)) {
            z = true;
        } else {
            z = false;
        }
        long j2 = 0;
        if (!z && (aweme == null || !C1693080u3D.LJIIJ(aweme) || !C1693090u3E.LJIILLIIL(aweme))) {
            return new Pair(0L, 0L);
        }
        if (C1693080u3D.LIZLLL(aweme)) {
            PreviewConfig previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme);
            if (previewConfigLIZIZ != null) {
                j = previewConfigLIZIZ.startTime;
            } else {
                j = 0;
            }
            PreviewConfig previewConfigLIZIZ2 = C1693090u3E.LIZIZ(aweme);
            if (previewConfigLIZIZ2 != null) {
                j2 = previewConfigLIZIZ2.endTime;
            }
            jLIZLLL = j2;
            j2 = j;
        } else {
            int iLIZJ = HighlightPlayHelper.LIZJ(aweme);
            if (iLIZJ != 2) {
                if (iLIZJ != 3) {
                    jLIZLLL = LIZLLL(0L, aweme);
                } else {
                    LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
                    if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                        j2 = episodeInfoStructNew.seekTsMsec;
                    }
                    jLIZLLL = LIZLLL(j2, aweme);
                }
            } else {
                LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
                if (lVideoBriefStruct2 != null && (lVideoHighLight = lVideoBriefStruct2.highLightInfo) != null) {
                    j2 = lVideoHighLight.startTimeMsec;
                }
                jLIZLLL = LIZLLL(j2, aweme);
            }
        }
        return new Pair(Long.valueOf(j2), Long.valueOf(jLIZLLL));
    }

    public static long LIZLLL(long j, Aweme aweme) {
        LVideoAdChargeInfo lVideoAdChargeInfo;
        LVideoAdPreviewConfig lVideoAdPreviewConfig;
        if (aweme != null && (lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) != null && (lVideoAdPreviewConfig = lVideoAdChargeInfo.previewConfig) != null) {
            return j + (lVideoAdPreviewConfig.previewDuration * 1000);
        }
        return 0L;
    }

    public static void LJ(Aweme aweme, C1695330u6q newPaymentData) {
        Integer num;
        List<AdEpisodeAwardInfo> mutableList;
        Long l;
        Long l2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(newPaymentData, "newPaymentData");
        Integer numValueOf = null;
        if (!StringsKt__StringsJVMKt.equals$default(aweme.getAid(), newPaymentData.LIZ, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateLVideoAdData return cuz aid=");
            sb.append(aweme.getAid());
            sb.append(", paymentAid=");
            sb.append(newPaymentData.LIZ);
            ALog.i("PaymentDataUtil", StringBuilderCache.release(sb));
            return;
        }
        LVideoAdChargeInfo lVideoAdChargeInfo = aweme.lvideoAdChargeConfig;
        if (lVideoAdChargeInfo != null) {
            C1695420u6z c1695420u6z = newPaymentData.LJI;
            if (c1695420u6z != null && (l2 = c1695420u6z.LJIILL) != null) {
                lVideoAdChargeInfo.unlockType = l2.longValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateLVideoAdData: unlockType=");
                sb2.append(lVideoAdChargeInfo.unlockType);
                ALog.i("PaymentDataUtil", StringBuilderCache.release(sb2));
            }
            C1695420u6z c1695420u6z2 = newPaymentData.LJI;
            if (c1695420u6z2 != null && (l = c1695420u6z2.LJIIJ) != null) {
                long jLongValue = l.longValue();
                lVideoAdChargeInfo.remainedCanWatchDuration = jLongValue;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("updateLVideoAdData: remainWatchDuration=");
                sb3.append(jLongValue);
                ALog.i("PaymentDataUtil", StringBuilderCache.release(sb3));
            }
            C1695420u6z c1695420u6z3 = newPaymentData.LJI;
            if (c1695420u6z3 != null && (num = c1695420u6z3.LJIIIZ) != null) {
                lVideoAdChargeInfo.remainedAdCount = num.intValue();
                List<AdEpisodeAwardInfo> list = lVideoAdChargeInfo.awards;
                if (list != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                    if (mutableList != null) {
                        for (long size = mutableList.size() - lVideoAdChargeInfo.remainedAdCount; size > 0; size--) {
                            try {
                                if (!(!mutableList.isEmpty())) {
                                    break;
                                }
                                CollectionsKt__MutableCollectionsKt.removeFirst(mutableList);
                            } catch (UnsupportedOperationException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.uti.PaymentDataUtil", "updateLVideoAdData", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
                                ALog.i("PaymentDataUtil", String.valueOf(e.getStackTrace()));
                            }
                        }
                    }
                } else {
                    mutableList = null;
                }
                lVideoAdChargeInfo.awards = mutableList;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("updateLVideoAdData: remainAdCount=");
                sb4.append(lVideoAdChargeInfo.remainedAdCount);
                sb4.append(", awardsSize=");
                List<AdEpisodeAwardInfo> list2 = lVideoAdChargeInfo.awards;
                if (list2 != null) {
                    numValueOf = Integer.valueOf(list2.size());
                }
                sb4.append(numValueOf);
                ALog.i("PaymentDataUtil", StringBuilderCache.release(sb4));
            }
        }
    }

    public static void LJFF(Aweme aweme, int i, C1695530u7A c1695530u7A, long j, boolean z) {
        C1695410u6y c1695410u6y;
        String strLIZJ;
        int iIntValue;
        String strLJI;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        C2237431Caw c2237431CawLIZIZ;
        C2237431Caw c2237431CawLIZIZ2;
        List<C1695410u6y> listLIZIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AdChargeConfig adChargeConfig = aweme.adChargeConfig;
        if (adChargeConfig != null) {
            Integer numLIZ = null;
            String strLIZJ2 = null;
            urlModelLIZLLL = null;
            UrlModel urlModelLIZLLL = null;
            if (c1695530u7A != null && (listLIZIZ = c1695530u7A.LIZIZ()) != null) {
                c1695410u6y = (C1695410u6y) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ);
            } else {
                c1695410u6y = null;
            }
            String aid = aweme.getAid();
            if (c1695410u6y != null) {
                strLIZJ = c1695410u6y.LIZJ();
            } else {
                strLIZJ = null;
            }
            int iIntValue5 = 0;
            if (!StringsKt__StringsJVMKt.equals$default(aid, strLIZJ, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateVideoAdData return cuz aid=");
                sb.append(aweme.getAid());
                sb.append(", next Ad contentId=");
                if (c1695410u6y != null) {
                    strLIZJ2 = c1695410u6y.LIZJ();
                }
                sb.append(strLIZJ2);
                ALog.i("AdsVideoPaymentDataUtil", StringBuilderCache.release(sb));
                return;
            }
            if (c1695410u6y != null) {
                int i2 = adChargeConfig.afterFinishedCount;
                Integer numLIZ2 = c1695410u6y.LIZ();
                if (numLIZ2 != null) {
                    iIntValue = numLIZ2.intValue();
                } else {
                    iIntValue = 0;
                }
                if (i2 < iIntValue) {
                    C1695570u7E c1695570u7ELJ = c1695530u7A.LJ();
                    if (c1695570u7ELJ != null && (c2237431CawLIZIZ2 = c1695570u7ELJ.LIZIZ()) != null) {
                        strLJI = c2237431CawLIZIZ2.LJI();
                    } else {
                        strLJI = null;
                    }
                    adChargeConfig.detainmentText = strLJI;
                    C1695570u7E c1695570u7ELJ2 = c1695530u7A.LJ();
                    if (c1695570u7ELJ2 != null && (c2237431CawLIZIZ = c1695570u7ELJ2.LIZIZ()) != null) {
                        urlModelLIZLLL = c2237431CawLIZIZ.LIZLLL();
                    }
                    adChargeConfig.coverUrl = urlModelLIZLLL;
                    adChargeConfig.sendUniqId = c1695410u6y.LJII();
                    adChargeConfig.sign = c1695410u6y.LJI();
                    adChargeConfig.cursor = j;
                    adChargeConfig.hasMore = z;
                    Integer numLJFF = c1695410u6y.LJFF();
                    if (numLJFF != null) {
                        iIntValue2 = numLJFF.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    adChargeConfig.requiredCount = iIntValue2;
                    Integer numLJ = c1695410u6y.LJ();
                    if (numLJ != null) {
                        iIntValue3 = numLJ.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    adChargeConfig.finishedCount = iIntValue3;
                    if (i > 0 && adChargeConfig.finishedProgress != i) {
                        adChargeConfig.finishedProgress = i;
                    }
                    Integer numLIZ3 = c1695410u6y.LIZ();
                    if (numLIZ3 != null) {
                        iIntValue4 = numLIZ3.intValue();
                    } else {
                        iIntValue4 = 0;
                    }
                    adChargeConfig.afterFinishedCount = iIntValue4;
                    Integer numLIZIZ = c1695410u6y.LIZIZ();
                    if (numLIZIZ != null) {
                        iIntValue5 = numLIZIZ.intValue();
                    }
                    adChargeConfig.afterFinishedProgress = iIntValue5;
                    adChargeConfig.adAwardKey = c1695530u7A.LIZ();
                    return;
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateVideoAdData return, current finished count=");
            sb2.append(adChargeConfig.afterFinishedCount);
            sb2.append(", new finished count=");
            if (c1695410u6y != null) {
                numLIZ = c1695410u6y.LIZ();
            }
            sb2.append(numLIZ);
            ALog.i("AdsVideoPaymentDataUtil", StringBuilderCache.release(sb2));
        }
    }
}
