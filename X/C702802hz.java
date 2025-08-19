package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C702802hz<T> implements Observer {
    public static final C702802hz<T> a = new C702802hz<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Float f = (Float) obj;
        IPlayerManager iPlayerManagerLIZJ = C1690690tzM.LIZJ();
        Intrinsics.checkNotNull(f);
        ((FeedPlayerWrapperV3) iPlayerManagerLIZJ).LJIIJJI(f.floatValue(), f.floatValue());
    }
}
