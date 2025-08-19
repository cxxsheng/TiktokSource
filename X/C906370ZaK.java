package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZaK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906370ZaK implements InterfaceC906490ZaW {
    public final IRoomEventHub LIZ;

    public final MutableLiveData<Boolean> LIZ() {
        return this.LIZ.getPlayPrepared();
    }

    public final MutableLiveData<Boolean> LIZIZ() {
        return this.LIZ.getPlaying();
    }

    public final MutableLiveData<Boolean> LIZJ() {
        return this.LIZ.getStallEnd();
    }

    public final MutableLiveData<Boolean> LIZLLL() {
        return this.LIZ.getStallStart();
    }

    @Override // X.InterfaceC906490ZaW
    public final MutableLiveData<String> getSeiUpdate() {
        return this.LIZ.getSeiUpdate();
    }

    public C906370ZaK(IRoomEventHub real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }
}
