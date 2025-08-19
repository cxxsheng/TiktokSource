package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0vUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748590vUk {
    public static String LJIIJ = "";
    public static String LJIIJJI = "";
    public String LIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public long LJFF;
    public int LJI;
    public String LJIIIZ;
    public int LIZIZ = -1;
    public Integer LJII = 0;
    public Integer LJIIIIZZ = 0;

    public final void LIZ(C970260bFN dataContext, String str) {
        int iIntValue;
        boolean z;
        long jLongValue;
        C1747810vTU c1747810vTU;
        Set mutableSet;
        Integer numValueOf;
        String str2;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pet elf mob ClientCacheMobBuilder client_cache_lynx_data_cost type");
        sb.append(this.LIZ);
        sb.append("  status");
        sb.append(this.LIZIZ);
        sb.append(" startTime");
        sb.append(this.LIZJ);
        sb.append(" endTime");
        sb.append(this.LIZLLL);
        sb.append(" cost");
        sb.append(this.LIZLLL - this.LIZJ);
        sb.append(" conversationShortId");
        sb.append(dataContext.LIZ.getConversationShortId());
        sb.append(" source");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        if (this.LIZ != null && this.LIZIZ != -1) {
            long j = this.LIZLLL;
            long j2 = this.LIZJ;
            if (j >= j2 && j - j2 <= 60000) {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("type", this.LIZ);
                c1849320y7D.LJIL(this.LIZIZ, "status");
                c1849320y7D.LJIL(this.LJI, "update_reason");
                c1849320y7D.LJIJJLI(this.LIZLLL - this.LIZJ, "cost");
                Integer num = this.LJII;
                int iIntValue2 = -10086;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -10086;
                }
                c1849320y7D.LJIL(iIntValue, "status_code");
                Integer num2 = this.LJIIIIZZ;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                }
                c1849320y7D.LJIL(iIntValue2, "error_code");
                c1849320y7D.LJJIFFI("message", this.LJIIIZ);
                C1866710yZG.LJFF("pet_elf_client_cache_lynx_data_cost", c1849320y7D.builder());
                if (Intrinsics.areEqual(str, "lynx ask to fetch")) {
                    Conversation conversation = dataContext.LIZ;
                    String strLIZLLL = null;
                    Integer numValueOf2 = null;
                    strLIZLLL = null;
                    if (Intrinsics.areEqual(this.LIZ, "invite")) {
                        C1747820vTV c1747820vTV = dataContext.LIZIZ.i;
                        if (c1747820vTV != null && (str2 = c1747820vTV.LIZIZ) != null && (arrayList = (ArrayList) GsonUtil.LJIIIIZZ(str2, new C1417550mso().getType())) != null) {
                            mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
                        } else {
                            mutableSet = null;
                        }
                        Set mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(StringsKt__StringsKt.split$default((CharSequence) LJIIJ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("pet elf mob ClientCacheMobBuilder tryMobClientLynxDataIsSame invite curInviteVersionSet");
                        sb2.append(mutableSet);
                        sb2.append(" openInviteVersionSet");
                        sb2.append(mutableSet2);
                        IMLog.i(StringBuilderCache.release(sb2));
                        if (mutableSet == null) {
                            if (!C1748690vUu.LIZIZ(mutableSet2)) {
                                numValueOf = null;
                            }
                            this.LJ = true;
                        } else {
                            numValueOf = Integer.valueOf(mutableSet.size());
                        }
                        if (mutableSet2 != null) {
                            numValueOf2 = Integer.valueOf(mutableSet2.size());
                        }
                        if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                            Intrinsics.checkNotNull(mutableSet);
                            if (mutableSet.containsAll(mutableSet2)) {
                                this.LJ = true;
                            }
                        }
                    } else {
                        C1748610vUm c1748610vUm = new C1748610vUm(0L, null, null, null, 0, null, null);
                        Long lValueOf = Long.valueOf(C20568815Tv.LIZIZ(C1737530vCu.LIZJ()));
                        lValueOf.longValue();
                        if (C1747830vTW.LIZIZ(dataContext.LIZIZ) != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Boolean.valueOf(z).booleanValue()) {
                            jLongValue = lValueOf.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        c1748610vUm.LJIIIZ(jLongValue);
                        c1748610vUm.LJIIJJI(C1747830vTW.LIZ(dataContext.LIZIZ));
                        C1747820vTV c1747820vTV2 = dataContext.LIZIZ.i;
                        if (c1747820vTV2 != null && (c1747810vTU = c1747820vTV2.LIZ) != null) {
                            strLIZLLL = c1747810vTU.LIZLLL();
                        }
                        c1748610vUm.LJIIL(strLIZLLL);
                        c1748610vUm.LJIIIIZZ(dataContext.LIZIZ.c);
                        IMKevaConfig.Companion.getClass();
                        c1748610vUm.LJIIJ(Integer.valueOf(C1750190vXK.LIZ().getLastPetGlobalVersion()));
                        C1748610vUm c1748610vUm2 = (C1748610vUm) GsonUtil.LJII(C1748610vUm.class, LJIIJJI);
                        if (c1748610vUm2 == null) {
                            c1748610vUm2 = new C1748610vUm(0L, null, null, null, 0, null, null);
                            c1748610vUm2.LJIIIZ(0L);
                            c1748610vUm2.LJIIJJI("");
                            c1748610vUm2.LJIIL("");
                            c1748610vUm2.LJIIIIZZ("");
                            c1748610vUm2.LJIIJ(0);
                        }
                        StringBuilder sb3 = new StringBuilder("pet elf mob ClientCacheMobBuilder tryMobClientLynxDataIsSame achieve 2 curAchieveVerion");
                        sb3.append(c1748610vUm);
                        sb3.append(" beforeFetchWater");
                        sb3.append(c1748610vUm2);
                        sb3.append("  ");
                        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
                        String conversationId = conversation.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                        sb3.append(iMKevaConfigLIZ.getPetElfFlameWaterLine(conversationId));
                        sb3.append("  openAchieveLynxVersion");
                        sb3.append(LJIIJJI);
                        IMLog.i(sb3.toString());
                        if (c1748610vUm.LIZJ() != 0 && c1748610vUm.LIZJ() == c1748610vUm2.LIZJ() && C1748690vUu.LIZ(c1748610vUm.LJ()) && Intrinsics.areEqual(c1748610vUm.LJ(), c1748610vUm2.LJ()) && C1748690vUu.LIZ(c1748610vUm.LJFF()) && Intrinsics.areEqual(c1748610vUm.LJFF(), c1748610vUm2.LJFF()) && C1748690vUu.LIZ(c1748610vUm.LIZIZ()) && Intrinsics.areEqual(c1748610vUm.LIZIZ(), c1748610vUm2.LIZIZ())) {
                            Map<String, String> mapLJI = c1748610vUm.LJI();
                            Map<String, String> mapLJI2 = c1748610vUm2.LJI();
                            if (((mapLJI == null || mapLJI.isEmpty()) && (mapLJI2 == null || mapLJI2.isEmpty())) || Intrinsics.areEqual(mapLJI, mapLJI2)) {
                                this.LJ = true;
                            }
                        }
                    }
                    C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D2.LJJIFFI("type", this.LIZ);
                    c1849320y7D2.LJIL(!this.LJ ? 1 : 0, "is_same");
                    C1866710yZG.LJFF("pet_elf_client_same_data_with_lynx_use", c1849320y7D2.builder());
                }
            }
        }
    }
}
