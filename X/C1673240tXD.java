package X;

import com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import org.json.JSONObject;

/* renamed from: X.0tXD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673240tXD implements Observer<Object> {
    public final int a;
    public final /* synthetic */ AsyncLokiComponent b;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.b.LJLIIIL("feed_video_play_status", new JSONObject().put("status", this.a));
    }

    public C1673240tXD(AsyncLokiComponent asyncLokiComponent, int i) {
        this.b = asyncLokiComponent;
        this.a = i;
    }
}
