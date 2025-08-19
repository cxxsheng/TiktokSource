package X;

import com.ss.android.ugc.network.observer.NetworkState;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cTc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017530cTc {
    public final NetworkState LIZ;
    public final HashMap<String, HashMap<String, Object>> LIZIZ;

    public C1017530cTc(NetworkState networkState, HashMap<String, HashMap<String, Object>> detailMap) {
        Intrinsics.checkNotNullParameter(networkState, "networkState");
        Intrinsics.checkNotNullParameter(detailMap, "detailMap");
        this.LIZ = networkState;
        this.LIZIZ = detailMap;
    }
}
