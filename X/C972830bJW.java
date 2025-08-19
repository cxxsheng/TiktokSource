package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bJW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972830bJW<T> {
    public static final /* synthetic */ int LIZJ = 0;
    public final Function1<NearbyPageType, T> LIZ;
    public final HashMap<NearbyPageType, T> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C972830bJW(Function1<? super NearbyPageType, ? extends T> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LIZ = factory;
        this.LIZIZ = new HashMap<>();
    }

    public final synchronized T LIZ(NearbyPageType pageType, boolean z) {
        T tInvoke;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (!this.LIZIZ.containsKey(pageType) && z && (tInvoke = this.LIZ.invoke(pageType)) != null) {
            this.LIZIZ.put(pageType, tInvoke);
        }
        return this.LIZIZ.get(pageType);
    }
}
