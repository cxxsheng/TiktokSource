package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Qa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2156108Qa<T> implements Observer<T> {
    public final FeedPlayListener a;

    public AbstractC2156108Qa(FeedPlayListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }
}
