package X;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906300ZaD {
    public final WeakReference<ILivePlayerClient> LIZ;

    public final int hashCode() {
        ILivePlayerClient iLivePlayerClient = this.LIZ.get();
        if (iLivePlayerClient != null) {
            return iLivePlayerClient.hashCode();
        }
        return 0;
    }

    public C906300ZaD(ILivePlayerClient iLivePlayerClient) {
        this.LIZ = new WeakReference<>(iLivePlayerClient);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C906300ZaD.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.LiveMixedAudioChecker.WeakClientReference");
        if (Intrinsics.areEqual(this.LIZ.get(), ((C906300ZaD) obj).LIZ.get())) {
            return true;
        }
        return false;
    }
}
