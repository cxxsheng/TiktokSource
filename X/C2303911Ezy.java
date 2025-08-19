package X;

import android.os.Bundle;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.BufferQueue;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import java.util.List;

/* renamed from: X.1Ezy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303911Ezy {
    public static void LIZ(Object obj, Bundle bundle) {
        List<String> targetPagesBtm;
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJIZ() != 1 || bundle != null) {
            return;
        }
        String str = BtmPageRecorder.LIZ;
        C1F0A c1f0aLJFF = BtmPageRecorder.LJFF(obj);
        if (c1f0aLJFF == null || BtmPageRecorder.LJII(obj) != null) {
            return;
        }
        BufferBtm bufferBtmLJIIIIZZ = BufferQueue.LJIIIIZZ(null);
        if (bufferBtmLJIIIIZZ != null && (targetPagesBtm = bufferBtmLJIIIIZZ.getTargetPagesBtm()) != null && (!targetPagesBtm.isEmpty())) {
            return;
        }
        c1f0aLJFF.LIZJ = BufferQueue.LJIIIZ(null, null);
    }
}
