package X;

import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendContainerFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0jwB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1304320jwB implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TeenRecommendContainerFragment a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;

    public RunnableC1304320jwB(TeenRecommendContainerFragment teenRecommendContainerFragment, String str, int i) {
        this.a = teenRecommendContainerFragment;
        this.b = str;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TeenRecommendContainerFragment teenRecommendContainerFragment = this.a;
        String str = this.b;
        int i = this.c;
        FragmentTabHost fragmentTabHost = teenRecommendContainerFragment.g;
        if (fragmentTabHost == null) {
            Worker.postMain(new RunnableC1304320jwB(teenRecommendContainerFragment, str, i));
        } else {
            if (teenRecommendContainerFragment.h > i) {
                return;
            }
            fragmentTabHost.setCurrentTabByTag(str);
        }
    }
}
