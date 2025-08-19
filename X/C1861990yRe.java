package X;

import android.os.Looper;
import bolts.Task;
import com.bytedance.im.core.db.model.UnreadLoadMetrics;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.im.sdk.providedservices.BusinessSessionProxyManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMBusinessSessionService;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.DmtSameLogicProxy;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1861990yRe {
    public static volatile C1861990yRe LJIILIIL;
    public volatile int LIZ;
    public volatile boolean LIZIZ;
    public volatile int LIZJ;
    public volatile int LIZLLL;
    public volatile int LJ;
    public volatile int LJFF;
    public volatile int LJI;
    public Task LJII;
    public boolean LJIIIIZZ;
    public final C1714830ucI LJIIIZ;
    public UnreadLoadMetrics LJIIJ;
    public InterfaceC1715060ucf LJIIJJI = new C1862010yRg(this);
    public final C1862020yRh LJIIL = new InterfaceC20413214nP() { // from class: X.0yRh
        /* JADX WARN: Code restructure failed: missing block: B:11:0x004e, code lost:
        
            if (X.C1723450uqC.LIZ().LJIJJ() == false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
        
            r2 = new java.util.HashMap();
            r1 = com.bytedance.memoryx.StringBuilderCache.get();
            X.C1859830yOA.LJIIIIZZ().getClass();
            r1.append(X.C1859830yOA.LJ());
            r1.append("");
            r2.put("canPageConversation", com.bytedance.memoryx.StringBuilderCache.release(r1));
            r1 = com.bytedance.memoryx.StringBuilderCache.get();
            X.C1723450uqC.LIZ().getClass();
            r1.append(X.C20433614qh.LJ().LJLL());
            r1.append("");
            r2.put("allLoaded", com.bytedance.memoryx.StringBuilderCache.release(r1));
            r1 = com.bytedance.memoryx.StringBuilderCache.get();
            r1.append(X.C1859830yOA.LJIIIIZZ().c);
            r1.append("");
            r2.put("pageLoaded", com.bytedance.memoryx.StringBuilderCache.release(r1));
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.UNREAD, "IMSessionUnreadManager_onUpdate", r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x00b8, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0020, code lost:
        
            if (X.C20433614qh.LJ().LJLL() != false) goto L6;
         */
        @Override // X.InterfaceC20413214nP
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(com.bytedance.im.core.db.model.UnreadLoadMetrics r5) {
            /*
                r4 = this;
                X.0yRe r0 = r4.LIZ
                r0.LJIIJ = r5
                X.0yOA r0 = X.C1859830yOA.LJIIIIZZ()
                r0.getClass()
                boolean r0 = X.C1859830yOA.LJ()
                if (r0 != 0) goto L3e
                X.14qf r0 = X.C1723450uqC.LIZ()
                r0.getClass()
                com.bytedance.im.core.model.IConversationListModel r0 = X.C20433614qh.LJ()
                boolean r0 = r0.LJLL()
                if (r0 == 0) goto L51
            L22:
                com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.UNREAD
                java.lang.String r1 = "IMSessionUnreadManager_onUpdate1"
                r0 = 0
                com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r1, r0)
                X.0yRe r0 = r4.LIZ
                X.0ucI r0 = r0.LJIIIZ
                com.ss.android.ugc.aweme.im.thread.ImHandler r1 = r0.LIZJ
                r0 = 2
                r1.sendEmptyMessage(r0)
                X.0yRe r0 = r4.LIZ
                com.bytedance.im.core.db.model.UnreadLoadMetrics r1 = r0.LJIIJ
                java.lang.String r0 = "unread_count_refresh"
                r1.LIZ(r0)
                return
            L3e:
                X.0yOA r0 = X.C1859830yOA.LJIIIIZZ()
                boolean r0 = r0.c
                if (r0 != 0) goto L22
                X.14qf r0 = X.C1723450uqC.LIZ()
                boolean r0 = r0.LJIJJ()
                if (r0 == 0) goto L51
                goto L22
            L51:
                java.util.HashMap r2 = new java.util.HashMap
                r2.<init>()
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                X.0yOA r0 = X.C1859830yOA.LJIIIIZZ()
                r0.getClass()
                boolean r0 = X.C1859830yOA.LJ()
                r1.append(r0)
                java.lang.String r3 = ""
                r1.append(r3)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r0 = "canPageConversation"
                r2.put(r0, r1)
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                X.14qf r0 = X.C1723450uqC.LIZ()
                r0.getClass()
                com.bytedance.im.core.model.IConversationListModel r0 = X.C20433614qh.LJ()
                boolean r0 = r0.LJLL()
                r1.append(r0)
                r1.append(r3)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r0 = "allLoaded"
                r2.put(r0, r1)
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                X.0yOA r0 = X.C1859830yOA.LJIIIIZZ()
                boolean r0 = r0.c
                r1.append(r0)
                r1.append(r3)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r0 = "pageLoaded"
                r2.put(r0, r1)
                com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.UNREAD
                java.lang.String r0 = "IMSessionUnreadManager_onUpdate"
                com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1862020yRh.LIZ(com.bytedance.im.core.db.model.UnreadLoadMetrics):void");
        }
    };

    public static C1861990yRe LJFF() {
        if (LJIILIIL == null) {
            synchronized (C1861990yRe.class) {
                if (LJIILIIL == null) {
                    LJIILIIL = new C1861990yRe();
                }
            }
        }
        return LJIILIIL;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0yRh] */
    public C1861990yRe() {
        Looper looper = NoticeSessionUtilsKt.LIZIZ.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        this.LJIIIZ = new C1714830ucI(looper, this.LJIIJJI);
        this.LIZ = -1;
    }

    public final int LIZLLL() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getSocialNotice().LJJZZIII();
        return platformAbility.getAwemeNotice().LJJIFFI(new int[99]) + this.LIZJ + this.LIZLLL + this.LJ + this.LJI + this.LJFF;
    }

    public final void LIZ(boolean z) {
        LIZIZ(z, new TraceLog());
    }

    public final void LJIIIIZZ(int i) {
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("csbbox unread = ");
        sb.append(i);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.LJFF = i;
        LIZ(false);
    }

    public final void LJII(int i) {
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("");
        map.put("businessUnreadCount", StringBuilderCache.release(sb));
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "IMSessionUnreadManager_setBusinessUnreadCount", map);
        this.LJI = i;
        if (IMBusinessSessionService.createIIMBusinessSessionServicebyMonsterPlugin(false).isShowEcomSession(IIMBusinessSessionService.Source.ECOM)) {
            C1862000yRf.LIZ.set(i);
        }
        LIZ(false);
    }

    public final void LJIIIZ(int i) {
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("");
        map.put("consultBoxUnreadCount", StringBuilderCache.release(sb));
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "IMSessionUnreadManager_setConsultBoxUnreadCount", map);
        this.LIZJ = i;
        C1862000yRf.LIZIZ.set(i);
        LIZ(false);
    }

    public final void LJIIJ(int i) {
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("");
        map.put("staffBoxUnreadCount", StringBuilderCache.release(sb));
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "IMSessionUnreadManager_setStaffBoxUnreadCount", map);
        this.LIZLLL = i;
        C1862000yRf.LIZJ.set(i);
        LIZ(false);
    }

    public final void LJIIJJI(int i) {
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("");
        map.put("workBenchUnreadCount", StringBuilderCache.release(sb));
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "IMSessionUnreadManager_setWorkBenchUnreadCount", map);
        this.LJ = i;
        LIZ(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final void LJI(int i) {
        TraceLog traceLog = new TraceLog();
        boolean z = this.LIZIZ;
        int i2 = -1;
        ?? r3 = z;
        r3 = z;
        if (C20861016dR.LIZJ() && !z) {
            r3 = -1;
        }
        HashMap map = new HashMap();
        map.put("mUnreadCount", Integer.valueOf(this.LIZ));
        map.put("mUnReadDmLikeDotShow", Boolean.valueOf(this.LIZIZ));
        map.put("postUnreadDot", Integer.valueOf((int) r3));
        map.put("unReadStrangerDotCount", Integer.valueOf(i));
        map.put("opId", Long.valueOf(traceLog.LIZ));
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "IMSessionUnreadManager_postAllUnreadCount", map);
        if (i <= 0) {
            i = -1;
        }
        DmtSameLogicProxy dmtSameLogicProxy = C1754270vdu.LIZ().getDmtSameLogicProxy();
        if (dmtSameLogicProxy != null) {
            int i3 = this.LIZ;
            if (r3 != 0) {
                i2 = r3;
            }
            dmtSameLogicProxy.postAllUnreadCount(i3, i2, i, traceLog);
        }
    }

    public static long LJ(List labels) {
        Conversation conversationLJII;
        if (PlatformAbility.LIZIZ.getAwemeNotice().isMsgTabDowngradeExpOpen()) {
            AtomicInteger atomicInteger = C1862000yRf.LIZ;
            Intrinsics.checkNotNullParameter(labels, "labelList");
            Map<String, UnReadCountInfo> mapLJIJ = C1723450uqC.LIZ().LJIJ();
            if (mapLJIJ.isEmpty()) {
                return 0L;
            }
            int i = 0;
            for (Map.Entry<String, UnReadCountInfo> entry : mapLJIJ.entrySet()) {
                UnReadCountInfo value = entry.getValue();
                if (value != null && value.LIZ(labels) && ((conversationLJII = C1723450uqC.LIZ().LJII(entry.getKey())) == null || !PlatformAbility.LIZIZ.getAwemeNotice().LJJIJIIJIL(C1862000yRf.LJFF(conversationLJII)))) {
                    i += (int) value.LIZ;
                }
            }
            return i;
        }
        C1723450uqC.LIZ().getClass();
        Intrinsics.checkNotNullParameter(labels, "labels");
        return C20433614qh.LJ().r(labels);
    }

    public final int LIZJ(String str) {
        int iLJIJI;
        int i;
        if (!C1723450uqC.LIZ().LJIJJ()) {
            int noticeCountByGroup = PlatformAbility.LIZIZ.getAwemeNotice().getNoticeCountByGroup(99);
            HashMap map = new HashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("");
            map.put("label", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(noticeCountByGroup);
            sb2.append("");
            map.put("count", StringBuilderCache.release(sb2));
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "IMSessionUnreadManager_getImUnreadTotalWithoutLabels hasCalcUnreadCount=false return group=99 count", map);
            return noticeCountByGroup;
        }
        if (IMBusinessSessionService.createIIMBusinessSessionServicebyMonsterPlugin(false).isShowEcomSession(IIMBusinessSessionService.Source.ECOM)) {
            iLJIJI = ((int) C1723450uqC.LIZ().LJIJI(str)) + this.LJI;
        } else {
            iLJIJI = (int) C1723450uqC.LIZ().LJIJI(str);
        }
        if (!BusinessSessionProxyManager.INSTANCE.flowExpOpen()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getAwemeNotice().setNoticeUnReadCount(platformAbility.getSocialNotice().LJJJLIIL(), 0, true);
        }
        if (this.LIZJ > 0) {
            i = this.LIZJ + iLJIJI;
        } else {
            i = iLJIJI;
        }
        if (this.LIZLLL > 0) {
            i += this.LIZLLL;
        }
        HashMap map2 = new HashMap();
        map2.put("total", String.valueOf(i));
        map2.put("pureImCount", String.valueOf(iLJIJI));
        map2.put("mConsultBoxUnreadCount", String.valueOf(this.LIZJ));
        map2.put("mStaffBoxUnreadCount", String.valueOf(this.LIZLLL));
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "IMSessionUnreadManager_getImUnreadTotalWithoutLabels", map2);
        DefaultMessageTabFlavorService.LJIJI().LJIIIZ(i);
        return i;
    }

    public final void LIZIZ(boolean z, TraceLog traceLog) {
        String str;
        if (IMKevaConfig.get().getMsgTabInfoListContainsRubbishTab()) {
            str = "6-无效消息";
        } else {
            str = null;
        }
        int iLIZJ = LIZJ(str);
        HashMap map = new HashMap();
        map.put("force", Boolean.valueOf(z));
        map.put("mUnreadCount", Integer.valueOf(this.LIZ));
        map.put("newUnreadCount", Integer.valueOf(iLIZJ));
        map.put("opId", Long.valueOf(traceLog.LIZ));
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        IMLog2.LJIIJ(iMModuleTag, "IMSessionUnreadManager_changeUnreadCount1", map);
        this.LIZ = iLIZJ;
        if (!z) {
            int noticeCountByGroup = PlatformAbility.LIZIZ.getAwemeNotice().getNoticeCountByGroup(99);
            HashMap map2 = new HashMap();
            map2.put("currentUnreadCount", Integer.valueOf(noticeCountByGroup));
            map2.put("opId", Long.valueOf(traceLog.LIZ));
            IMLog2.LJIIJ(iMModuleTag, "IMSessionUnreadManager_changeUnreadCount2", map2);
            if (noticeCountByGroup == iLIZJ) {
                return;
            }
        }
        HashMap map3 = new HashMap();
        map3.put("mUnreadCount", Integer.valueOf(this.LIZ));
        map3.put("opId", Long.valueOf(traceLog.LIZ));
        IMLog2.LJIIJ(iMModuleTag, "IMSessionUnreadManager_changeUnreadCount2", map3);
        DmtSameLogicProxy dmtSameLogicProxy = C1754270vdu.LIZ().getDmtSameLogicProxy();
        if (dmtSameLogicProxy != null) {
            dmtSameLogicProxy.postUnreadCount(this.LIZ, "IM changeUnreadCount", traceLog);
        }
        EventBusWrapper.post(new Object() { // from class: X.0yRq
        });
    }
}
