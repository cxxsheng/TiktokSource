package X;

import com.bytedance.im.core.model.csbbox.CSBBox;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.csbbox.CSBBoxHelper;
import com.ss.android.ugc.aweme.im.sdk.csbbox.ICSBBoxApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.CSBBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BizStickTopCommonAbility;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yOF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859880yOF {
    public static int LIZJ() {
        C1859830yOA.LJIIIIZZ().getClass();
        AbstractC1861480yQp abstractC1861480yQpLJII = C1859830yOA.LJII("csb_box");
        if (abstractC1861480yQpLJII != null && (abstractC1861480yQpLJII instanceof CSBBoxSessionInteract)) {
            CSBBoxSessionInteract cSBBoxSessionInteract = (CSBBoxSessionInteract) abstractC1861480yQpLJII;
            if (cSBBoxSessionInteract.f10753m.LIZJ() == UnreadState.UnreadStyle.Number) {
                return cSBBoxSessionInteract.f10753m.LIZLLL();
            }
            return 0;
        }
        return 0;
    }

    @JvmStatic
    public static void LIZ() {
        C1859830yOA.LJIIIIZZ().getClass();
        AbstractC1861480yQp abstractC1861480yQpLJII = C1859830yOA.LJII("csb_box");
        if (abstractC1861480yQpLJII == null) {
            IMLog2.LIZ(IMModuleTag.CSBBox, "no box cell, no need clear dot", null);
            return;
        }
        if (abstractC1861480yQpLJII instanceof CSBBoxSessionInteract) {
            CSBBoxSessionInteract cSBBoxSessionInteract = (CSBBoxSessionInteract) abstractC1861480yQpLJII;
            if (cSBBoxSessionInteract.f10753m.LIZJ() == UnreadState.UnreadStyle.Dot && cSBBoxSessionInteract.f10753m.LIZLLL() > 0) {
                IMLog2.LJIIJ(IMModuleTag.CSBBox, "box cell exist dot, need update dot status", null);
                ICSBBoxApi iCSBBoxApi = CSBBoxHelper.LIZ;
                cSBBoxSessionInteract.f10753m = CSBBoxHelper.LIZJ(cSBBoxSessionInteract.l);
                TraceLog traceLog = new TraceLog(System.currentTimeMillis());
                traceLog.LIZIZ("checkAndClearUnreadDot", true);
                C1859830yOA.LJIIIIZZ().getClass();
                C1859830yOA.LJIIL(abstractC1861480yQpLJII, traceLog);
            }
        }
    }

    @JvmStatic
    public static void LIZIZ(String trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteCSBBox ");
        sb.append(trace);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ(trace, true);
        C1859830yOA.LJIIIIZZ().getClass();
        C1859830yOA.LJFF("csb_box", traceLog);
        ICSBBoxApi iCSBBoxApi = CSBBoxHelper.LIZ;
        IMLog2.LJIIJ(iMModuleTag, "clear csb box unread count", null);
        C1865790yXm.LJIJ(0);
        C1861990yRe.LJFF().LJIIIIZZ(0);
    }

    @JvmStatic
    public static void LIZLLL(CSBBox cSBBox, String source) {
        boolean z;
        Long lValueOf;
        Long lValueOf2;
        long jLongValue;
        Intrinsics.checkNotNullParameter(source, "source");
        long jLongValue2 = 0;
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ(source, true);
        IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSessionData ");
        sb.append(cSBBox);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (BizStickTopCommonAbility.e && !BizStickTopCommonAbility.c) {
            ConcurrentHashMap<String, Integer> concurrentHashMap = BizStickTopCommonAbility.f;
            if (concurrentHashMap.isEmpty()) {
                IMKevaConfig.Companion.getClass();
                Map<String, Integer> bizSessionStickTopStatus = C1750190vXK.LIZ().getBizSessionStickTopStatus();
                if (bizSessionStickTopStatus != null && (!bizSessionStickTopStatus.isEmpty())) {
                    concurrentHashMap.putAll(bizSessionStickTopStatus);
                    IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "拉本地置顶数据", null);
                }
            }
            ConcurrentHashMap<String, Long> concurrentHashMap2 = BizStickTopCommonAbility.g;
            if (concurrentHashMap2.isEmpty()) {
                IMKevaConfig.Companion.getClass();
                Map<String, Long> bizSessionDeleteStatus = C1750190vXK.LIZ().getBizSessionDeleteStatus();
                if (bizSessionDeleteStatus != null && (!bizSessionDeleteStatus.isEmpty())) {
                    concurrentHashMap2.putAll(bizSessionDeleteStatus);
                    IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "拉本地删除数据", null);
                }
            }
            ConcurrentHashMap<String, Long> concurrentHashMap3 = BizStickTopCommonAbility.h;
            if (concurrentHashMap3.isEmpty()) {
                IMKevaConfig.Companion.getClass();
                Map<String, Long> bizSessionHideStatus = C1750190vXK.LIZ().getBizSessionHideStatus();
                if (bizSessionHideStatus != null && (!bizSessionHideStatus.isEmpty())) {
                    concurrentHashMap3.putAll(bizSessionHideStatus);
                    IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "拉本地不显示数据", null);
                }
            }
            BizStickTopCommonAbility.c = true;
        }
        int iLIZLLL = 0;
        if (cSBBox != null) {
            ICSBBoxApi iCSBBoxApi = CSBBoxHelper.LIZ;
            if (!CSBBoxHelper.LJ(cSBBox.LJIIIIZZ()) && !CSBBoxHelper.LJFF(cSBBox.LJIIIIZZ())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("create csb box: ");
                sb2.append(cSBBox);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
                CSBBoxSessionInteract cSBBoxSessionInteract = new CSBBoxSessionInteract(cSBBox);
                C1859830yOA.LJIIIIZZ().getClass();
                C1859830yOA.LJIIL(cSBBoxSessionInteract, traceLog);
                UnreadState countState = cSBBoxSessionInteract.f10753m;
                Intrinsics.checkNotNullParameter(countState, "countState");
                if (countState.LIZJ() == UnreadState.UnreadStyle.Number) {
                    iLIZLLL = countState.LIZLLL();
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("set csb box uread number count：");
                sb3.append(iLIZLLL);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb3));
                C1865790yXm.LJIJ(iLIZLLL);
                C1861990yRe.LJFF().LJIIIIZZ(iLIZLLL);
                return;
            }
        }
        Pair[] pairArr = new Pair[5];
        if (cSBBox == null) {
            z = true;
        } else {
            z = false;
        }
        pairArr[0] = TuplesKt.to("no_box", Boolean.valueOf(z));
        if (cSBBox != null) {
            lValueOf = Long.valueOf(cSBBox.LJ());
        } else {
            lValueOf = null;
        }
        pairArr[1] = TuplesKt.to("lastMsgCreateTime", lValueOf);
        if (cSBBox != null) {
            lValueOf2 = Long.valueOf(cSBBox.LJIIIIZZ());
        } else {
            lValueOf2 = null;
        }
        pairArr[2] = TuplesKt.to("updateTime", lValueOf2);
        Long l = BizStickTopCommonAbility.h.get("pigeon_csb");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        pairArr[3] = TuplesKt.to("hide_time", Long.valueOf(jLongValue));
        Long l2 = BizStickTopCommonAbility.g.get("pigeon_csb");
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        pairArr[4] = TuplesKt.to("delete_time", Long.valueOf(jLongValue2));
        IMLog2.LJIIJ(iMModuleTag, "updateSessionData cannot show csbBox", MapsKt__MapsKt.mapOf(pairArr));
        IMLog2.LJIIJ(iMModuleTag, "delete csb box", null);
        LIZIZ(source);
    }
}
