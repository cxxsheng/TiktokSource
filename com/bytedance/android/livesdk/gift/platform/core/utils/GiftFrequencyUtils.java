package com.bytedance.android.livesdk.gift.platform.core.utils;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1635920sZ1;
import X.C1638910sdq;
import X.C1641370sho;
import X.C1646440spz;
import X.C1649330sue;
import X.C1650630swk;
import X.C20936016pX;
import X.InterfaceC1486810ogW;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes27.dex */
public final class GiftFrequencyUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(173));

    public static void LIZ(IGiftMessage iGiftMessage, Long l) {
        long totalCount;
        Object objLJFF;
        String idString;
        IBaseUser iBaseUserM51;
        List<Long> listLIZIZ;
        Intrinsics.checkNotNullParameter(iGiftMessage, "<this>");
        if (l != null) {
            totalCount = l.longValue();
        } else {
            totalCount = iGiftMessage.getTotalCount();
        }
        Lazy lazy = LIZ;
        if (((C1635920sZ1) lazy.getValue()).LIZJ()) {
            List<Integer> listLIZLLL = C1646440spz.LIZ().LIZLLL();
            if (listLIZLLL != null && !listLIZLLL.contains(Integer.valueOf(C1649330sue.LJIL()))) {
                return;
            }
            List<Long> listLIZIZ2 = C1646440spz.LIZ().LIZIZ();
            if ((listLIZIZ2 != null && !listLIZIZ2.isEmpty() && (listLIZIZ = C1646440spz.LIZ().LIZIZ()) != null && !listLIZIZ.contains(Long.valueOf(iGiftMessage.getGiftId()))) || C1641370sho.LJ()) {
                return;
            }
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftReceiverRepoService.class);
            } else {
                objLJFF = null;
            }
            GiftReceiverRepoService giftReceiverRepoService = (GiftReceiverRepoService) objLJFF;
            if ((giftReceiverRepoService != null && giftReceiverRepoService.LJJII(((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString())) || totalCount <= 0 || totalCount % (((C1635920sZ1) lazy.getValue()).LIZ() + 1) != 0 || Random.Default.nextInt(0, 100) > ((C1635920sZ1) lazy.getValue()).LJ()) {
                return;
            }
            iGiftMessage.setBannedDisplayEffects(iGiftMessage.getBannedDisplayEffects() | 4);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BigGift Is Frequency, GiftId = ");
            sb.append(iGiftMessage.getGiftId());
            sb.append(", rate is ");
            sb.append(((C1635920sZ1) lazy.getValue()).LJ());
            C1638910sdq.LIZIZ("GiftFrequencyUtils", StringBuilderCache.release(sb));
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM == null || (iBaseUserM51 = interfaceC1642330sjM.m51()) == null || (idString = iBaseUserM51.getIdString()) == null) {
                idString = "";
            }
            Pair[] pairArr = {TuplesKt.to("user_id", idString), TuplesKt.to("gift_id", String.valueOf(iGiftMessage.getGiftId()))};
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF2 = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF2 != null) {
                ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_gift_effect_discard", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }
}
