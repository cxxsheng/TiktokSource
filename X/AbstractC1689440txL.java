package X;

import com.ss.android.ugc.aweme.feed.trackevent.TrackVVHNode$awemeModel$1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0txL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1689440txL<T> implements InterfaceC2205808dp {
    public final Function0<T> a;

    public abstract void LIZ(C03B7 c03b7, T t2);

    public AbstractC1689440txL(TrackVVHNode$awemeModel$1 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = provider;
    }

    @Override // X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        T tInvoke = this.a.invoke();
        if (tInvoke != null) {
            LIZ(params, tInvoke);
        }
    }
}
