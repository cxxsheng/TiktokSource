package X;

import android.content.Context;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EVT, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EVT {
    public final LinkedList<C1EVW> LIZ;
    public long LIZIZ;

    public final void LIZ(float f) {
        int size = this.LIZ.size() - 1;
        for (int i = 0; i < size; i++) {
            if (f <= this.LIZ.get(i).LIZ && f > this.LIZ.get(i + 1).LIZ) {
                this.LIZIZ = this.LIZ.get(i).LIZIZ;
                return;
            }
        }
        this.LIZIZ = this.LIZ.get(r1.size() - 1).LIZIZ;
    }

    public C1EVT(float f, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        float fLIZ = C08H5.LIZ(64.0f, context);
        LinkedList<C1EVW> linkedList = new LinkedList<>();
        this.LIZ = linkedList;
        linkedList.add(new C1EVW(10000000 / fLIZ, 10000000L));
        linkedList.add(new C1EVW(1000000 / fLIZ, 1000000L));
        linkedList.add(new C1EVW(500000 / fLIZ, 500000L));
        linkedList.add(new C1EVW(100000 / fLIZ, 100000L));
        linkedList.add(new C1EVW(50000 / fLIZ, 50000L));
        linkedList.add(new C1EVW(20000 / fLIZ, 20000L));
        linkedList.add(new C1EVW(10000 / fLIZ, ImSdkSlowDbOpCostLimitSettings.DEFAULT));
        linkedList.add(new C1EVW(3000 / fLIZ, PageSessionHandleDelay.DEFAULT));
        linkedList.add(new C1EVW(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL / fLIZ, 2000L));
        linkedList.add(new C1EVW(1000 / fLIZ, 1000L));
        linkedList.add(new C1EVW(LivePhotoEditExperiments.DEFAULT / fLIZ, 500L));
        linkedList.add(new C1EVW(CameraPositionSearchWaitTime.DEFAULT / fLIZ, 200L));
        linkedList.add(new C1EVW(100 / fLIZ, 100L));
        LIZ(f);
    }
}
