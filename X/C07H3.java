package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07H3, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07H3 implements C07P7 {
    @Override // X.C07P7
    public final String LIZ(DataCenter dataCenter) {
        return "";
    }

    @Override // X.C07P7
    public final void LIZIZ(ILivePlayerClient iLivePlayerClient, String str, NextLiveData<Boolean> nextLiveData, Map<String, String> map, DataCenter dataCenter) {
    }

    @Override // X.C07P7
    public final String LIZJ() {
        return "";
    }

    @Override // X.C07P7
    public final boolean LIZLLL(DataCenter dataCenter) {
        return false;
    }

    @Override // X.C07P7
    public final Disposable LJ(AbstractC904960ZVj session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return null;
    }

    @Override // X.C07P7
    public final boolean LJFF(LiveMode liveMode) {
        return false;
    }

    @Override // X.C07P7
    public final boolean LJI(DataCenter dataCenter) {
        return false;
    }

    @Override // X.C07P7
    public final boolean LJII(CameraPaidInfo cameraPaidInfo, String str) {
        return false;
    }

    @Override // X.C07P7
    public final long LJIIIIZZ(IRoom iRoom) {
        return 0L;
    }

    @Override // X.C07P7
    public final boolean LJIIIZ(long j, Room room) {
        return false;
    }

    @Override // X.C07P7
    public final String LJIIJ(DataCenter dataCenter) {
        return "";
    }

    @Override // X.C07P7
    public final CameraPaidInfo LJIIJJI(DataCenter dataCenter) {
        return null;
    }

    @Override // X.C07P7
    public final boolean LJIIL(DataCenter dataCenter) {
        return false;
    }

    @Override // X.C07P7
    public final void LJIILJJIL(IRoom iRoom, Map<String, String> map) {
    }

    @Override // X.C07P7
    public final void LJIILL(VSCameraInfo vSCameraInfo, Map map) {
    }

    @Override // X.C07P7
    public final boolean LJIILLIIL(IRoom iRoom, Bundle bundle) {
        return false;
    }

    @Override // X.C07P7
    public final String LJIIZILJ(List<Integer> list) {
        return "";
    }

    @Override // X.C07P7
    public final VSCameraInfo LJIJ(DataCenter dataCenter) {
        return null;
    }

    @Override // X.C07P7
    public final boolean LJIJI(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7) {
        return false;
    }

    @Override // X.C07P7
    public final boolean LJIJJ(Bundle bundle) {
        return false;
    }

    @Override // X.C07P7
    public final long LJIJJLI(long j, DataCenter dataCenter) {
        return 0L;
    }

    @Override // X.C07P7
    public final boolean LJIL(PaidLiveData paidLiveData, String str) {
        return false;
    }

    @Override // X.C07P7
    public final long LJJ(DataCenter dataCenter) {
        return 0L;
    }

    @Override // X.C07P7
    public final C289860BHp<Boolean> LJIILIIL() {
        return new C289860BHp<>("", Boolean.FALSE);
    }
}
