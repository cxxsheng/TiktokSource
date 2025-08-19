package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.livecommerce.playback.list.repository.PlaybackPromotionListDataSource;
import com.bytedance.android.livesdk.livecommerce.playback.list.repository.PlaybackPromotionListRequest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OGX, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OGX extends C1AJ9<Integer, C0OGW> {
    public final C0OGK LIZ;
    public final PlaybackPromotionListRequest LIZIZ;
    public final C0OGQ LIZJ;
    public final MutableLiveData<PlaybackPromotionListDataSource> LIZLLL;
    public InterfaceC620690OGa LJ;

    @Override // X.C1AJ9
    public final C1AJ8<Integer, C0OGW> LIZ() {
        PlaybackPromotionListDataSource playbackPromotionListDataSource = new PlaybackPromotionListDataSource(this.LIZ, this.LJ, this.LIZIZ, this.LIZJ);
        this.LIZLLL.postValue(playbackPromotionListDataSource);
        return playbackPromotionListDataSource;
    }

    public C0OGX(C0OGK vm, PlaybackPromotionListRequest params, C0OGQ disposableScope) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZ = vm;
        this.LIZIZ = params;
        this.LIZJ = disposableScope;
        this.LIZLLL = new MutableLiveData<>();
        this.LJ = C0OH6.LIZ(C2400341Ir7.LIZ().LIZ().LIZ.LJI);
    }
}
