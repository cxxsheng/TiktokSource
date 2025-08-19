package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0387, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0387 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ VideoItemParams b;
    public final /* synthetic */ Map<String, String> c;

    public AnonymousClass0387(FragmentActivity fragmentActivity, VideoItemParams videoItemParams, Map<String, String> map) {
        this.a = fragmentActivity;
        this.b = videoItemParams;
        this.c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1IUN.LIZJ.LLLZZIL(this.a, this.b, this.c);
    }
}
