package com.bytedance.android.bcm.impl.chain;

import X.C14W9;
import X.C2303321Ez1;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.bcm.impl.BcmRecorder;
import com.bytedance.android.bcm.impl.model.BcmPageInfo;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes47.dex */
public final class BcmChainProvider {
    public static final BcmChainProvider LIZ = new BcmChainProvider();

    public static String LJ(String str, boolean z) {
        if (z) {
            return null;
        }
        String str2 = BtmPageRecorder.LIZ;
        BtmPageInfo btmPageInfoLJ = BtmPageRecorder.LJ(str);
        if (btmPageInfoLJ != null && btmPageInfoLJ.getJumpWithToken()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.bcm.api.model.BcmRawChain LIZ(com.bytedance.android.btm.api.model.PageFinder r15, java.util.List<java.lang.String> r16, int r17) {
        /*
            r14 = this;
            r11 = r17
            if (r11 > 0) goto L6
            r11 = 20
        L6:
            r5 = 0
            r3 = r15
            if (r3 == 0) goto L1e
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L1e
            java.lang.String r0 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LIZ
            java.lang.String r0 = com.bytedance.android.btm.impl.page.BtmPageFinder.LIZ
            java.lang.Object r0 = com.bytedance.android.btm.impl.page.BtmPageFinder.LIZ(r3)
            com.bytedance.android.btm.impl.page.model.PageInfo r9 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LJII(r0)
            if (r9 != 0) goto L28
        L1e:
            java.lang.String r0 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LIZ
            java.lang.Object r0 = X.C20308514Rs.LIZ()
            com.bytedance.android.btm.impl.page.model.PageInfo r9 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LJII(r0)
        L28:
            r2 = 0
            r1 = 1
            r6 = r16
            r8 = r14
            if (r9 != 0) goto L6a
            java.lang.String r0 = X.C20308514Rs.LIZLLL
            if (r0 == 0) goto L5e
            int r0 = r0.length()
            if (r0 == 0) goto L5e
            r4 = 3017(0xbc9, float:4.228E-42)
            java.lang.String r7 = ""
            r8.getClass()
            r3 = r3
            r5 = r5
            r6 = r6
            r8 = r5
            LJFF(r3, r4, r5, r6, r7, r8)
            com.bytedance.android.btm.impl.setting.BtmSetting r0 = com.bytedance.android.btm.impl.setting.BtmSetting.LIZLLL
            X.1Ez3 r0 = r0.LIZIZ()
            X.1Eyu r0 = r0.LIZJ()
            int r0 = r0.LJIJJLI()
            if (r0 != r1) goto L5d
            java.lang.String r0 = X.C20308514Rs.LIZLLL
            com.bytedance.android.bcm.api.model.BcmRawChain r5 = LIZIZ(r0, r6, r11, r5, r2)
        L5d:
            return r5
        L5e:
            r4 = 3006(0xbbe, float:4.212E-42)
            java.lang.String r7 = ""
            r8.getClass()
            r8 = r5
            LJFF(r3, r4, r5, r6, r7, r8)
            return r5
        L6a:
            java.lang.String r0 = r9.getPageBtm()
            if (r0 == 0) goto L79
            int r0 = r9.getStep()
            if (r0 <= r1) goto L79
            r9.getBtmPre()
        L79:
            r13 = 0
            r10 = r6
            r12 = r3
            com.bytedance.android.bcm.api.model.BcmRawChain r5 = r8.LIZJ(r9, r10, r11, r12, r13)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.bcm.impl.chain.BcmChainProvider.LIZ(com.bytedance.android.btm.api.model.PageFinder, java.util.List, int):com.bytedance.android.bcm.api.model.BcmRawChain");
    }

    public final BcmRawChain LIZLLL(int i, String str, List list, boolean z) {
        boolean z2;
        boolean z3 = true;
        if (C2303321Ez1.LJFF.LIZJ().LIZJ(str) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (str != null && str.length() != 0) {
            z3 = false;
        }
        if (!z3 && !z2) {
            if (i <= 0) {
                i = 20;
            }
            return LIZIZ(str, list, i, null, z);
        }
        LJFF(null, 3017, null, list, "", str);
        return LIZ(null, list, i);
    }

    public static BcmRawChain LIZIZ(String str, List list, int i, BcmRawChain bcmRawChain, boolean z) {
        String btmShowId;
        if (bcmRawChain == null) {
            bcmRawChain = new BcmRawChain();
        }
        JSONArray jSONArray = new JSONArray();
        while (str != null) {
            jSONArray.put(str);
            if (Intrinsics.areEqual(BtmFormatUtils.LJI(str), "a0.b0.c0.d0") || bcmRawChain.getList().size() >= i) {
                break;
            }
            List<BcmRawChain.Item> list2 = bcmRawChain.getList();
            boolean z2 = BcmRecorder.LIZ;
            C14W9 c14w9LJ = BcmRecorder.LJ(str);
            String str2 = BtmPageRecorder.LIZ;
            BtmPageInfo btmPageInfoLJ = BtmPageRecorder.LJ(str);
            if (btmPageInfoLJ != null) {
                btmShowId = btmPageInfoLJ.getBtmShowId();
            } else {
                btmShowId = null;
            }
            list2.add(LJII(str, c14w9LJ, btmShowId, list, LJ(str, z)));
            str = C2303321Ez1.LJFF.LIZJ().LIZJ(str);
        }
        ALogger.INSTANCE.bcm("BcmChainProvider_getBcmRawChainByBtmId", false, new ALambdaS526S0200000_1(list, jSONArray, 1));
        return bcmRawChain;
    }

    public static BcmRawChain.Item LJII(String str, C14W9 c14w9, String str2, List list, String str3) {
        BcmParams bcmParams;
        BcmParams bcmParams2;
        BcmRawChain.Item item = new BcmRawChain.Item();
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZJ().LJJIIZ() != 1) {
            item.LIZ = BtmFormatUtils.LIZJ(str);
        }
        item.setBtm(BtmFormatUtils.LJI(str));
        item.LIZJ = str2;
        if (btmSetting.LIZIZ().LIZJ().LIZIZ() != 1) {
            str3 = null;
        }
        item.LIZLLL = str3;
        if (c14w9 != null) {
            BcmParams bcmParams3 = new BcmParams();
            BcmParams bcmParams4 = new BcmParams();
            for (Object obj : list) {
                Map<String, ? extends BcmParams> map = c14w9.LIZ;
                if (map != null) {
                    bcmParams = map.get(obj);
                } else {
                    bcmParams = null;
                }
                bcmParams3.merge(bcmParams);
                Map<String, ? extends BcmParams> map2 = c14w9.LIZIZ;
                if (map2 != null) {
                    bcmParams2 = map2.get(obj);
                } else {
                    bcmParams2 = null;
                }
                bcmParams4.merge(bcmParams2);
            }
            BcmRawChain.Item.Content content = new BcmRawChain.Item.Content();
            content.LIZ = bcmParams3;
            content.LIZIZ = bcmParams4;
            item.LJ = content;
        }
        return item;
    }

    public final BcmRawChain LIZJ(PageInfo pageInfo, List<String> list, int i, PageFinder pageFinder, boolean z) {
        C14W9 c14w9Snapshot;
        BcmRawChain bcmRawChain = new BcmRawChain();
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJIILLIIL() == 1) {
            if (!(pageInfo instanceof BcmPageInfo)) {
                BtmMonitor.LJ(1128, pageInfo, null, null, null, null, 252);
            }
            List<BcmRawChain.Item> list2 = bcmRawChain.getList();
            String pageBtm = pageInfo.getPageBtm();
            if (pageInfo instanceof BcmPageInfo) {
                c14w9Snapshot = ((BcmPageInfo) pageInfo).snapshot();
            } else {
                c14w9Snapshot = null;
            }
            list2.add(LJII(pageBtm, c14w9Snapshot, pageInfo.getPageShowId(), list, LJ(null, z)));
            LIZIZ(pageInfo.getBtmPre(), list, i, bcmRawChain, z);
            if (bcmRawChain.getList().size() < 2) {
                getClass();
                LJFF(pageFinder, 3005, pageInfo, list, "", null);
            }
        } else if (pageInfo instanceof BcmPageInfo) {
            bcmRawChain.getList().add(LJII(pageInfo.getPageBtm(), ((BcmPageInfo) pageInfo).snapshot(), pageInfo.getPageShowId(), list, LJ(null, z)));
            LIZIZ(pageInfo.getBtmPre(), list, i, bcmRawChain, z);
            if (bcmRawChain.getList().size() < 2) {
                getClass();
                LJFF(pageFinder, 3005, pageInfo, list, "", null);
                return bcmRawChain;
            }
        }
        return bcmRawChain;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003c A[PHI: r4
      0x003c: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:18:0x0039, B:7:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0014 A[PHI: r4
      0x0014: PHI (r4v3 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:18:0x0039, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(final com.bytedance.android.btm.api.model.PageFinder r9, int r10, final com.bytedance.android.btm.impl.page.model.PageInfo r11, final java.util.List r12, java.lang.String r13, final java.lang.String r14) {
        /*
            java.lang.String r0 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LIZ
            java.lang.Object r0 = X.C20308514Rs.LIZ()
            com.bytedance.android.btm.impl.page.model.PageInfo r1 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LJII(r0)
            java.lang.String r0 = "null"
            if (r1 == 0) goto L38
            java.lang.String r4 = r1.getPageBtm()
            if (r4 == 0) goto L38
        L14:
            java.lang.String r5 = r1.getClassName()
            if (r5 == 0) goto L3c
        L1a:
            r8 = 0
            r2 = r11
            if (r2 == 0) goto L2f
            java.lang.String r0 = r2.getBtmPre()
        L22:
            java.lang.String r1 = com.bytedance.android.btm.impl.util.BtmFormatUtils.LJI(r0)
            java.lang.String r0 = "a0.b0.c0.d0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3e
            return
        L2f:
            if (r1 == 0) goto L36
            java.lang.String r0 = r1.getBtmPre()
            goto L22
        L36:
            r0 = r8
            goto L22
        L38:
            r4 = r0
            if (r1 == 0) goto L3c
            goto L14
        L3c:
            r5 = r0
            goto L1a
        L3e:
            r7 = 0
            if (r2 == 0) goto L45
            java.lang.String r8 = r2.getPageBtm()
        L45:
            com.bytedance.android.bcm.impl.chain.BcmChainProvider$monitorChainErr$1 r0 = new com.bytedance.android.bcm.impl.chain.BcmChainProvider$monitorChainErr$1
            r6 = r14
            r3 = r12
            r1 = r9
            r0.<init>()
            r11 = 116(0x74, float:1.63E-43)
            r6 = r13
            r5 = r10
            r9 = r7
            r10 = r0
            X.C2304061F0n.LIZIZ(r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.bcm.impl.chain.BcmChainProvider.LJFF(com.bytedance.android.btm.api.model.PageFinder, int, com.bytedance.android.btm.impl.page.model.PageInfo, java.util.List, java.lang.String, java.lang.String):void");
    }
}
