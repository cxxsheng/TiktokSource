package X;

import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import org.json.JSONObject;

/* renamed from: X.0tXF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673260tXF implements Observer<Object> {
    public final int a;
    public final /* synthetic */ LokiComponent b;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        ILokiBus iLokiBusLIZ;
        C191Z c191z = this.b.B;
        if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
            iLokiBusLIZ.LJ("feed_video_play_status", new JSONObject().put("status", this.a));
        }
    }

    public C1673260tXF(LokiComponent lokiComponent, int i) {
        this.b = lokiComponent;
        this.a = i;
    }
}
