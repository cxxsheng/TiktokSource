package com.bytedance.android.btm.impl;

import X.C1F0A;
import X.C1F0T;
import X.C2303951F0c;
import X.InterfaceC2303931F0a;
import android.os.SystemClock;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.HybridContainerFinder;
import com.bytedance.android.btm.impl.page.PageWoods;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFilterReason;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.layer1_outer.NativeStateWriter;
import com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.btm.impl.pageshow.EnterPageLog;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.startnode.StartNodeManager;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS135S1000000_47;
import kotlin.jvm.internal.ALambdaS30S1100100_50;
import kotlin.jvm.internal.ALambdaS40S2000000_11;
import kotlin.jvm.internal.ALambdaS77S2100000_39;
import kotlin.jvm.internal.ALambdaS90S1000000_39;
import kotlin.text.Regex;

/* loaded from: classes47.dex */
public final class RegisterBtmPageHelper {
    public static final String LIZ;
    public static final String LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RegisterBtmPageHelper_");
        sb.append("handleViewV2");
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("RegisterBtmPageHelper_");
        sb2.append("handleV2core");
        LIZIZ = StringBuilderCache.release(sb2);
    }

    public static void LIZJ(Object obj, String str, ResumeFilterReason resumeFilterReason) {
        PageInfo pageInfoCurrent;
        int i = C2303951F0c.LIZ[resumeFilterReason.ordinal()];
        InterfaceC2303931F0a interfaceC2303931F0aLJIIJJI = null;
        PageInfo pageInfoCopy = null;
        if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5) {
            String str2 = BtmPageRecorder.LIZ;
            PageInfo pageInfoLJII = BtmPageRecorder.LJII(obj);
            if (pageInfoLJII != null) {
                pageInfoCopy = pageInfoLJII.copy();
            }
            BtmMonitor btmMonitor = BtmMonitor.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("btm = ");
            sb.append(str);
            sb.append(", reason = ");
            sb.append(resumeFilterReason);
            BtmMonitor.LJFF(btmMonitor, 1120, StringBuilderCache.release(sb), obj, pageInfoCopy, false, false, null, false, null, null, 1008);
            return;
        }
        String str3 = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
        if (pageInfoStackLJIIIIZZ == null || (pageInfoCurrent = pageInfoStackLJIIIIZZ.current()) == null) {
            return;
        }
        C1F0T c1f0tLIZ = PageWoods.LIZ(obj);
        if (c1f0tLIZ != null) {
            interfaceC2303931F0aLJIIJJI = c1f0tLIZ.LJIIJJI(obj);
        }
        boolean z = BtmPageLifecycleCallbackV2.LIZ;
        ResumeFuncOrigin resumeFuncOrigin = ResumeFuncOrigin.HybridRegister;
        BtmPageLifecycleCallbackV2.LJII(obj, pageInfoStackLJIIIIZZ, pageInfoCurrent, interfaceC2303931F0aLJIIJJI, c1f0tLIZ, resumeFuncOrigin);
        pageInfoCurrent.onlyResume(resumeFuncOrigin);
        EnterPageLog.LIZIZ(pageInfoCurrent, resumeFuncOrigin);
    }

    public static void LIZ(Object obj, String str, String str2) {
        String name = obj.getClass().getName();
        String str3 = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
        ALogger aLogger = ALogger.INSTANCE;
        String str4 = LIZIZ;
        aLogger.btmUtils(str4, false, new ALambdaS40S2000000_11(name, str, 0));
        if (pageInfoStackLJIIIIZZ != null) {
            if (!pageInfoStackLJIIIIZZ.isContainer()) {
                Lazy lazy = BtmMonitor.LIZ;
                BtmMonitor.LJ(1126, pageInfoStackLJIIIIZZ.current(), null, null, new ALambdaS90S1000000_39(str, 2), null, 188);
                return;
            }
            PageInfo pageInfoCurrent = pageInfoStackLJIIIIZZ.current();
            String pageBtm = pageInfoCurrent.getPageBtm();
            if (pageBtm != null && pageBtm.length() != 0) {
                Regex regex = BtmFormatUtils.LIZ;
                if (!BtmFormatUtils.LJFF(pageInfoCurrent.getPageBtm(), str)) {
                    String str5 = HybridContainerFinder.LIZ;
                    if (!HybridContainerFinder.LIZIZ(obj)) {
                        Lazy lazy2 = BtmMonitor.LIZ;
                        BtmMonitor.LJ(2011, pageInfoCurrent, null, null, new ALambdaS90S1000000_39(str, 3), null, 188);
                    }
                    pageInfoStackLJIIIIZZ.onFEJump(obj, str, false, null);
                    return;
                }
                aLogger.btmUtils(str4, false, new ALambdaS135S1000000_47(str, 1));
                return;
            }
            aLogger.btmUtils(str4, false, AFLambdaS348S0000000_50.get$arr$(114));
            pageInfoCurrent.parsePageBtm(str);
            if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJJ() == 1 && pageInfoStackLJIIIIZZ.getPageState() != BtmPageLifecycle.State.RESUMED) {
                return;
            }
            EnterPageLog.LIZIZ(pageInfoCurrent, ResumeFuncOrigin.HybridRegister);
            return;
        }
        C1F0A c1f0aLJFF = BtmPageRecorder.LJFF(obj);
        if (c1f0aLJFF != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - c1f0aLJFF.LIZ;
            BtmPageLifecycle.State state = c1f0aLJFF.LIZIZ;
            if (jElapsedRealtime > BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIJ() || state != BtmPageLifecycle.State.RESUMED) {
                IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 2015, null, obj, null, false, new ALambdaS30S1100100_50(jElapsedRealtime, state, str, 1), 26, null);
            }
        }
        BtmSDK.INSTANCE.getDepend().registerPageInstance(obj, str, str2);
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZIZ().LJJIII() == 1) {
            NativeStateWriter.LJ(obj);
        }
        String str6 = FilterDispatcher.LIZ;
        ResumeFilterReason resumeFilterReasonLJ = FilterDispatcher.LJ(obj, ResumeFuncOrigin.HybridRegister);
        int iLJJ = btmSetting.LIZIZ().LIZIZ().LJJ();
        if (iLJJ != 1) {
            if (iLJJ != 2 || resumeFilterReasonLJ == null) {
                StartNodeManager.LJ(obj, true);
            } else {
                LIZJ(obj, str, resumeFilterReasonLJ);
            }
        } else if (resumeFilterReasonLJ == null) {
            StartNodeManager.LJ(obj, true);
        }
        aLogger.btmUtils(str4, false, new ALambdaS77S2100000_39(name, str, resumeFilterReasonLJ, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(android.view.View r19, java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.RegisterBtmPageHelper.LIZIZ(android.view.View, java.lang.String, java.lang.String):boolean");
    }
}
