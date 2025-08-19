package X;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0nA0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428210nA0 extends AbstractC1428230nA2 {
    @Override // X.AbstractC1428230nA2
    public final boolean LIZ(long j, Map<String, ? extends Object> map) {
        return j == 6;
    }

    @Override // X.AbstractC1428230nA2
    public final boolean LIZIZ(List data, final ViewPager viewPager, final int i) {
        boolean z;
        List<String> runningInteractPluginIds;
        C1424950n4k c1424950n4kJ;
        Integer num;
        Intrinsics.checkNotNullParameter(data, "data");
        List<String> list = LiveEffectContext.LJII;
        boolean z2 = !C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZLLL).isEmpty();
        InterfaceC1424960n4l interfaceC1424960n4l = (InterfaceC1424960n4l) C1486650ogG.LIZLLL(InterfaceC1424960n4l.class);
        if (interfaceC1424960n4l != null && (c1424950n4kJ = interfaceC1424960n4l.j()) != null && c1424950n4kJ.LIZ && (num = c1424950n4kJ.LIZIZ) != null && num.intValue() == 7) {
            z = true;
        } else {
            z = false;
        }
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService != null && (runningInteractPluginIds = iBroadcastService.getRunningInteractPluginIds()) != null && (!runningInteractPluginIds.isEmpty())) {
            z = true;
        }
        if (!z2 && !z) {
            return false;
        }
        if (viewPager == null || viewPager.getCurrentItem() == i) {
            return true;
        }
        TimonTransmit.android_view_View_post(viewPager, new Runnable() { // from class: X.0nA1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                viewPager.setCurrentItem(i);
            }
        });
        return true;
    }
}
