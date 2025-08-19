package com.bytedance.android.btm.impl.util;

import X.C2303921Ezz;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SchemaPathUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(PageInfo pageInfo, BufferBtm bufferBtm) {
        if (pageInfo.getBtmPreSetFromSourceBtmToken() && bufferBtm != null && (!Intrinsics.areEqual(pageInfo.getBtmPre(), bufferBtm.getBtm()))) {
            C2303921Ezz.LIZ(new ALambdaS575S0200000_50(pageInfo, bufferBtm, 16));
        }
    }

    public static void LIZ(PageInfo pageInfo, String str) {
        Map<String, BtmPageInfo> map;
        BtmPageInfo btmPageInfo;
        if (pageInfo != null) {
            pageInfo.setBtmPreSetFromSourceBtmToken(true);
            pageInfo.setUpdateBySourceBtmTokenInThisDisplay(true);
        }
        String str2 = BtmPageRecorder.LIZ;
        if (str != null && str.length() != 0 && BtmSetting.LIZLLL.LIZIZ().LIZJ().LIZIZ() == 1 && (btmPageInfo = (map = BtmPageRecorder.LJIIIZ).get(str)) != null) {
            map.put(str, btmPageInfo.copy(btmPageInfo.btmShowId, btmPageInfo.pageBtm, btmPageInfo.pageId, btmPageInfo.instanceId, btmPageInfo.lastBtmShowId, true, btmPageInfo.step, btmPageInfo.nodeId, btmPageInfo.treeId));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final java.lang.Object r24, final java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.util.SchemaPathUtil.LIZJ(java.lang.Object, java.lang.String):void");
    }
}
