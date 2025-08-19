package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.notice.NoticeServiceServiceImpl;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15t7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20703415t7 extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return UGCMonitor.TYPE_VIDEO;
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(ScanResult data) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            NoticeServiceServiceImpl.LJJIJLIJ().LJJIJ(currentActivity, data.LJI, data.LJII);
            return true;
        }
        return true;
    }
}
