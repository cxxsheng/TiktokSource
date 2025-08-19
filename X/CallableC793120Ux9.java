package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.api.FeedActionApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.Callable;

/* renamed from: X.0Ux9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class CallableC793120Ux9<V> implements Callable {
    public final /* synthetic */ Aweme a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public CallableC793120Ux9(int i, int i2, Aweme aweme) {
        this.a = aweme;
        this.b = i;
        this.c = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String strLJIIJJI;
        if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
            strLJIIJJI = C1006140cBF.LIZJ();
        } else {
            strLJIIJJI = C1006140cBF.LJIIJJI();
        }
        return FeedActionApi.LIZJ(this.b, this.c, this.a.getAid(), strLJIIJJI);
    }
}
