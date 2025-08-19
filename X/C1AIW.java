package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.SimpleScrollStateObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1AIW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AIW extends SimpleScrollStateObserver {
    public volatile int o = 2;
    public Function0<Unit> p;

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.SimpleScrollStateObserver, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJ() {
        super.LJIJ();
        this.o = 0;
        Function0<Unit> function0 = this.p;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.SimpleScrollStateObserver, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final Rect getLocation() {
        View viewLJJLIIIJLLLLLLLZ;
        InterfaceC20184713re interfaceC20184713reInvoke = this.j.invoke();
        if (interfaceC20184713reInvoke != null) {
            viewLJJLIIIJLLLLLLLZ = interfaceC20184713reInvoke.LJJLIIIJLLLLLLLZ();
        } else {
            viewLJJLIIIJLLLLLLLZ = null;
        }
        if (viewLJJLIIIJLLLLLLLZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJLIIIJLLLLLLLZ, LJJIIZ());
            LJJIIZI().set(LJJIIZ()[0], (LJJIIZ()[1] + (viewLJJLIIIJLLLLLLLZ.getHeight() / 2)) - 1, LJJIIZ()[0] + viewLJJLIIIJLLLLLLLZ.getWidth(), LJJIIZ()[1] + (viewLJJLIIIJLLLLLLLZ.getHeight() / 2));
        } else {
            LJJIIZI().set(0, 0, 0, 0);
        }
        return LJJIIZI();
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.SimpleScrollStateObserver, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJLI(int i) {
        super.LJIJJLI(i);
        this.o = 1;
    }
}
