package X;

import com.bytedance.android.livesdk.feed.drawerfeed.autoplay.DrawerFeedPreviewHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1EN4, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EN4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DrawerFeedPreviewHelper a;

    public C1EN4(DrawerFeedPreviewHelper drawerFeedPreviewHelper) {
        this.a = drawerFeedPreviewHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LIZJ();
        this.a.LIZLLL();
    }
}
