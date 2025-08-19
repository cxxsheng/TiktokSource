package X;

import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.model.Conversation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yRT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1861880yRT extends AbstractC1861870yRS {
    public static final C1861880yRT LIZIZ = new C1861880yRT();

    public final List LIZ(List labelInfos, long j, int i) {
        Intrinsics.checkNotNullParameter(labelInfos, "labelInfos");
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<Conversation> listLJJJ = C20433614qh.LJIILIIL().LJJJ(labelInfos, false, j, 0L, i);
        C20433614qh.LJ().LLJJJJJIL(listLJJJ);
        SDKManager.o.getIIMUtilService().getIMPerfMonitor().s0(System.currentTimeMillis() - jCurrentTimeMillis, "get_target_conv_intersect");
        return listLJJJ;
    }
}
