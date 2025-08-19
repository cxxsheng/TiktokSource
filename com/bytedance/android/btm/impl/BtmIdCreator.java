package com.bytedance.android.btm.impl;

import X.C20308514Rs;
import X.C2303321Ez1;
import X.InterfaceC2303751Ezi;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.util.LazySet;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS114S0110000_50;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class BtmIdCreator {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final LazySet LIZLLL;
    public static final LazySet LJ;
    public static final BtmIdCreator LJFF;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmIdCreator.class), "enterPageCallback", "getEnterPageCallback()Lcom/bytedance/android/btm/impl/EnterPageCallback;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmIdCreator.class), "createBtmIdCallback", "getCreateBtmIdCallback()Lcom/bytedance/android/btm/impl/CreateBtmIdCallback;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        LJFF = new BtmIdCreator();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BtmIdCreator_");
        sb.append("createBtmIdBeforeEnterPage");
        LIZIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BtmIdCreator_");
        sb2.append("createBtmIdBeforeSendEvent");
        LIZJ = StringBuilderCache.release(sb2);
        LIZLLL = new LazySet(AFLambdaS348S0000000_50.get$arr$(104));
        LJ = new LazySet(AFLambdaS348S0000000_50.get$arr$(102));
    }

    public final String LIZJ(BtmItem btmItem) {
        String strLIZLLL;
        if (btmItem.getEnterPage()) {
            strLIZLLL = LIZLLL(btmItem, "createBtmId", false, null, false);
        } else {
            strLIZLLL = (String) LJ(btmItem, "createBtmId").getFirst();
        }
        InterfaceC2303751Ezi interfaceC2303751Ezi = (InterfaceC2303751Ezi) LJ.getValue(this, LIZ[1]);
        if (interfaceC2303751Ezi != null) {
            interfaceC2303751Ezi.LIZJ(btmItem, strLIZLLL);
        }
        return strLIZLLL;
    }

    public static Pair LJ(BtmItem btmItem, String str) {
        List<String> listLJIILIIL;
        ALogger.INSTANCE.btmUtilsAsync(LIZJ, new ALambdaS873S0100000_42(btmItem, 2));
        String str2 = BtmPageRecorder.LIZ;
        Object objLIZIZ = BtmPageRecorder.LIZIZ(btmItem);
        PageInfo pageInfoLJII = BtmPageRecorder.LJII(objLIZIZ);
        boolean z = false;
        if (pageInfoLJII == null && (listLJIILIIL = BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIILIIL()) != null) {
            Iterator<String> it = listLJIILIIL.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) btmItem.getBtm(), (CharSequence) it.next(), false, 2, (Object) null)) {
                    String str3 = BtmPageRecorder.LIZ;
                    pageInfoLJII = BtmPageRecorder.LJII(C20308514Rs.LIZ());
                    z = true;
                    break;
                }
            }
        }
        LIZ(btmItem, objLIZIZ, pageInfoLJII, false, str, Boolean.valueOf(z));
        if (pageInfoLJII != null) {
            LJFF.getClass();
            return new Pair(LJFF(btmItem, pageInfoLJII), Boolean.valueOf(z));
        }
        return new Pair("", Boolean.valueOf(z));
    }

    public static String LJFF(BtmItem btmItem, PageInfo pageInfo) {
        Regex regex = BtmFormatUtils.LIZ;
        String strLIZ = BtmFormatUtils.LIZ(btmItem.getBtm());
        String str = BtmPageRecorder.LIZ;
        BtmPageRecorder.LJIILIIL(strLIZ, pageInfo, btmItem);
        String btmPre = pageInfo.getBtmPre();
        if (btmPre != null && btmPre.length() != 0) {
            C2303321Ez1.LJFF.LIZJ().LJ(strLIZ, btmPre, true);
        } else {
            ALogger.INSTANCE.btmUtils(LIZJ, false, AFLambdaS348S0000000_50.get$arr$(103));
        }
        String pageBtm = pageInfo.getPageBtm();
        if (pageBtm == null || pageBtm.length() == 0) {
            pageInfo.parsePageBtm(btmItem.getBtm());
        }
        return strLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c A[PHI: r12
      0x002c: PHI (r12v7 java.lang.String) = (r12v4 java.lang.String), (r12v8 java.lang.String) binds: [B:54:0x015d, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0161 A[PHI: r12
      0x0161: PHI (r12v5 java.lang.String) = (r12v4 java.lang.String), (r12v7 java.lang.String) binds: [B:54:0x015d, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.android.btm.api.model.BtmItem r22, com.bytedance.android.btm.impl.page.model.PageInfo r23, java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.BtmIdCreator.LIZIZ(com.bytedance.android.btm.api.model.BtmItem, com.bytedance.android.btm.impl.page.model.PageInfo, java.lang.Object):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(31:23|(1:(5:134|30|(1:32)|33|(23:61|(1:65)|66|(1:68)|69|(1:71)(1:88)|72|(1:74)(1:87)|(1:76)(1:86)|77|(1:85)(1:81)|(1:83)|84|89|(1:91)(1:92)|147|93|(1:95)|98|(8:100|149|101|145|102|(2:141|104)|105|112)|113|(8:116|143|117|(1:119)(1:120)|121|(1:123)|(1:125)|128)|(1:139)(1:(2:132|133)(1:151)))(6:38|(1:40)|41|(2:43|(6:45|(1:60)|47|(2:49|(1:51))|52|(3:54|(1:56)|57))(0))|58|59))(1:28))(1:135)|29|30|(0)|33|(1:35)|61|(2:63|65)|66|(0)|69|(0)(0)|72|(0)(0)|(0)(0)|77|(2:79|85)(0)|(0)|84|89|(0)(0)|147|93|(0)|98|(0)|113|(8:116|143|117|(0)(0)|121|(0)|(0)|128)|(0)|139) */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x022d, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x022e, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, "c.b.a.bt.im.BtmIdCreator", "createBtmIdBeforeEnterPageInner", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0293 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02d6 A[Catch: all -> 0x02e7, TryCatch #1 {all -> 0x02e7, blocks: (B:117:0x029c, B:121:0x02af, B:123:0x02d6, B:125:0x02df), top: B:143:0x029c }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02df A[Catch: all -> 0x02e7, TRY_LEAVE, TryCatch #1 {all -> 0x02e7, blocks: (B:117:0x029c, B:121:0x02af, B:123:0x02d6, B:125:0x02df), top: B:143:0x029c }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0227 A[Catch: all -> 0x022d, TRY_LEAVE, TryCatch #3 {all -> 0x022d, blocks: (B:93:0x0222, B:95:0x0227), top: B:147:0x0222 }] */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, com.bytedance.android.btm.impl.page.model.PageInfo] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.bytedance.android.btm.impl.page.model.PageInfo] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL(com.bytedance.android.btm.api.model.BtmItem r33, java.lang.String r34, boolean r35, com.bytedance.android.bcm.api.model.BcmParams r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 805
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.BtmIdCreator.LIZLLL(com.bytedance.android.btm.api.model.BtmItem, java.lang.String, boolean, com.bytedance.android.bcm.api.model.BcmParams, boolean):java.lang.String");
    }

    public static void LIZ(BtmItem btmItem, Object obj, PageInfo pageInfo, boolean z, String str, Boolean bool) {
        int i;
        try {
            BtmMonitor btmMonitor = BtmMonitor.LIZJ;
            BtmMonitor.LIZ(btmItem, str, obj, pageInfo);
            if (obj != null || !(!Intrinsics.areEqual(bool, Boolean.TRUE))) {
                if (pageInfo == null) {
                    if (obj != null) {
                        IMonitor.DefaultImpls.monitor$default(btmMonitor, 1007, btmItem.toString(), null, null, false, new ALambdaS174S1100000_50(btmItem, obj.getClass().getName(), 1), 28, null);
                        return;
                    }
                } else {
                    LIZIZ(btmItem, pageInfo, obj);
                    return;
                }
            }
            if (btmItem.getEnterPage()) {
                i = 2022;
            } else {
                i = 2023;
            }
            IMonitor.DefaultImpls.monitor$default(btmMonitor, i, btmItem.toString(), null, null, false, new ALambdaS114S0110000_50(btmItem, z, 0), 28, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bt.im.BtmIdCreator", "ch", "java/lang/Exception", ProfileManager.VERSION);
            BtmMonitor btmMonitor2 = BtmMonitor.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createBtm check error : ");
            sb.append(e.getMessage());
            IMonitor.DefaultImpls.monitor$default(btmMonitor2, 1022, StringBuilderCache.release(sb), null, null, false, 28, null);
        }
    }
}
