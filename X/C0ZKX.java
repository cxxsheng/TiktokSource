package X;

import Y.AObjectS160S0100000_22;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.platformplayer.subcamera.SubStreamState;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZKX, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZKX {
    public final ILivePlayerClient LIZ;
    public final C0ZKL LIZIZ;
    public final DataCenter LIZJ;
    public SubStreamState LIZLLL;
    public long LJ;
    public boolean LJFF;
    public final AObjectS160S0100000_22 LJI;
    public final AObjectS160S0100000_22 LJII;

    public final void LIZ(SubStreamState state) {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        IRoomEventHub eventHub2;
        MutableLiveData<String> playerMediaError;
        IRoomEventHub eventHub3;
        MutableLiveData<String> playerMediaError2;
        Intrinsics.checkNotNullParameter(state, "state");
        String strValueOf = "";
        if (Intrinsics.areEqual(state, SubStreamState.SubStreamOut.INSTANCE)) {
            ILivePlayerClient iLivePlayerClient = this.LIZ;
            if (iLivePlayerClient != null && (eventHub3 = iLivePlayerClient.getEventHub()) != null && (playerMediaError2 = eventHub3.getPlayerMediaError()) != null) {
                playerMediaError2.removeObserver(this.LJII);
            }
            C0ZKL c0zkl = this.LIZIZ;
            c0zkl.LJJLIL = false;
            c0zkl.LJJLJ = "";
        } else if (state instanceof SubStreamState.SubStreamLoading) {
            ILivePlayerClient iLivePlayerClient2 = this.LIZ;
            if (iLivePlayerClient2 != null && (eventHub2 = iLivePlayerClient2.getEventHub()) != null && (playerMediaError = eventHub2.getPlayerMediaError()) != null) {
                playerMediaError.observe(this.LIZ.getLifecycleOwner(), this.LJII);
            }
            ILivePlayerClient iLivePlayerClient3 = this.LIZ;
            if (iLivePlayerClient3 != null && (eventHub = iLivePlayerClient3.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
                firstFrame.observe(this.LIZ.getLifecycleOwner(), this.LJI);
            }
            C0ZKL c0zkl2 = this.LIZIZ;
            boolean z = this.LJFF;
            c0zkl2.LJJLIL = z;
            if (z) {
                strValueOf = String.valueOf(this.LJ);
            }
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            c0zkl2.LJJLJ = strValueOf;
        } else if (state instanceof SubStreamState.SubStreamShowing) {
            C0ZKL c0zkl3 = this.LIZIZ;
            c0zkl3.LJJLIL = true;
            String strValueOf2 = String.valueOf(this.LJ);
            Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
            c0zkl3.LJJLJ = strValueOf2;
        } else if (state instanceof SubStreamState.SubStreamError) {
            ToastUtil.centerToast("当前内容展示异常，已自动切换");
        }
        this.LIZJ.lambda$put$1("cmd_current_sub_camera_state", state);
        this.LIZLLL = state;
    }

    public C0ZKX(ILivePlayerClient iLivePlayerClient, C0ZKL roomSession, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = iLivePlayerClient;
        this.LIZIZ = roomSession;
        this.LIZJ = dataCenter;
        this.LIZLLL = SubStreamState.SubStreamOut.INSTANCE;
        this.LJI = new AObjectS160S0100000_22(this, 28);
        this.LJII = new AObjectS160S0100000_22(this, 27);
    }
}
