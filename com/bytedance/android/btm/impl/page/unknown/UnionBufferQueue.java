package com.bytedance.android.btm.impl.page.unknown;

import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes47.dex */
public final class UnionBufferQueue {
    public static UnionBufferBtm LIZ;

    public static boolean LIZ(UnionData unionData) {
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIL() != 1) {
            return false;
        }
        ALogger.INSTANCE.btmUnknown("UnionBufferQueue_consume", false, new ALambdaS870S0100000_39(unionData, 15));
        if (unionData.getUnionStep() > 0) {
            return false;
        }
        UnionBufferBtm unionBufferBtm = LIZ;
        if (unionBufferBtm != null) {
            if (Intrinsics.areEqual(unionBufferBtm.getPageId(), unionData.getPageId())) {
                return false;
            }
            unionData.setUnionStep(unionBufferBtm.getUnionStep() + 1);
            unionData.setUnionPre(unionBufferBtm.getBtm());
            if (!(unionData instanceof UnknownPageInfo)) {
                unionData = null;
            }
            UnknownPageInfo unknownPageInfo = (UnknownPageInfo) unionData;
            if (unknownPageInfo != null) {
                unknownPageInfo.setBufferBtm(unionBufferBtm.getBufferBtm());
            }
            return true;
        }
        unionData.setUnionStep(1);
        unionData.setUnionPre(null);
        return false;
    }

    public static void LIZIZ(UnionData unionData, BufferBtm bufferBtm) {
        String pageBtm;
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZJ().LJJIL() != 1) {
            return;
        }
        ALogger.INSTANCE.btmUnknown("UnionBufferQueue_set", false, new ALambdaS564S0200000_39(unionData, bufferBtm, 8));
        if (unionData.getUnionStep() >= 1 && (pageBtm = unionData.getPageBtm()) != null && pageBtm.length() != 0) {
            Regex regex = BtmFormatUtils.LIZ;
            String pageBtm2 = unionData.getPageBtm();
            if (pageBtm2 == null) {
                Intrinsics.throwNpe();
            }
            String strLIZ = BtmFormatUtils.LIZ(pageBtm2);
            if (unionData instanceof UnknownPageInfo) {
                ((UnknownPageInfo) unionData).getMountBtmIds().add(strLIZ);
            }
            Lazy lazy = UnionChainRecorder.LIZ;
            String unionPre = unionData.getUnionPre();
            if (btmSetting.LIZIZ().LIZJ().LJJIL() == 1 && strLIZ != null && unionPre != null) {
                Map<String, String> synchronizedMap = UnionChainRecorder.LIZLLL;
                Intrinsics.checkExpressionValueIsNotNull(synchronizedMap, "synchronizedMap");
                synchronizedMap.put(strLIZ, unionPre);
            }
            LIZ = new UnionBufferBtm(strLIZ, unionData.getUnionStep(), unionData.getPageId(), bufferBtm);
        }
    }
}
