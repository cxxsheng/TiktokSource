package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C1u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311230C1u {
    public static C307980BvV LIZ;

    public static void LIZ() {
        C307980BvV c307980BvV = LIZ;
        if (c307980BvV != null) {
            c307980BvV.onDestory();
        }
        LIZ = null;
    }

    public static C307980BvV LIZIZ(LifecycleOwner lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (LIZ == null) {
            LIZ = new C307980BvV(lifecycle);
        }
        C307980BvV c307980BvV = LIZ;
        Intrinsics.checkNotNull(c307980BvV, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.store.TalkRoomStore");
        return c307980BvV;
    }

    public static Object LIZJ(String key) {
        C307970BvU c307970BvU;
        Intrinsics.checkNotNullParameter(key, "key");
        C307980BvV c307980BvV = LIZ;
        if (c307980BvV != null && (c307970BvU = c307980BvV.LIZIZ) != null) {
            return c307970BvU.LIZ(key);
        }
        return null;
    }

    public static void LIZLLL(String key, Observer observer) {
        C307970BvU c307970BvU;
        Intrinsics.checkNotNullParameter(key, "key");
        C307980BvV c307980BvV = LIZ;
        if (c307980BvV != null && (c307970BvU = c307980BvV.LIZIZ) != null) {
            c307970BvU.LIZIZ(key, observer);
        }
    }
}
