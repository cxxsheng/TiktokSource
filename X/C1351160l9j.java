package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.player.AudioPlayMode;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1351160l9j extends ListenAwemeBasePresenter {
    public final void d0() {
        ListenAwemeFragmentVM listenAwemeFragmentVM;
        MutableLiveData<AudioPlayMode> mutableLiveData;
        AudioPlayMode value;
        C1400400mR9 c1400400mR9Y = Y();
        if (c1400400mR9Y != null && !c1400400mR9Y.e) {
            return;
        }
        ListenAwemeNewPlayer listenAwemeNewPlayerX = X();
        EntranceParam entranceParam = null;
        if (listenAwemeNewPlayerX != null && (listenAwemeFragmentVM = listenAwemeNewPlayerX.LJII) != null && (mutableLiveData = listenAwemeFragmentVM.r) != null && (value = mutableLiveData.getValue()) != null) {
            int i = C1351170l9k.LIZ[value.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ListenAwemeNewPlayer listenAwemeNewPlayerX2 = X();
                        if (listenAwemeNewPlayerX2 != null) {
                            listenAwemeNewPlayerX2.LJIILLIIL(AudioPlayMode.PLAY_IN_ORDER);
                        }
                        FragmentActivity fragmentActivityT = T();
                        if (fragmentActivityT != null) {
                            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivityT, fragmentActivityT.getString(R.string.__res_0x7f115105), null, null, 0, true, null, false, 220, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ListenAwemeNewPlayer listenAwemeNewPlayerX3 = X();
                if (listenAwemeNewPlayerX3 != null) {
                    listenAwemeNewPlayerX3.LJIILLIIL(AudioPlayMode.REPEAT);
                }
                FragmentActivity fragmentActivityT2 = T();
                if (fragmentActivityT2 == null) {
                    return;
                }
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivityT2, fragmentActivityT2.getString(R.string.__res_0x7f115102), null, null, 0, true, null, false, 220, null);
                return;
            }
            ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
            if (listenAwemeFragmentVMU != null) {
                entranceParam = listenAwemeFragmentVMU.a;
            }
            if (C1351150l9i.LIZ(entranceParam)) {
                ListenAwemeNewPlayer listenAwemeNewPlayerX4 = X();
                if (listenAwemeNewPlayerX4 != null) {
                    listenAwemeNewPlayerX4.LJIILLIIL(AudioPlayMode.PLAY_IN_REVERSE);
                }
                FragmentActivity fragmentActivityT3 = T();
                if (fragmentActivityT3 == null) {
                    return;
                }
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivityT3, fragmentActivityT3.getString(R.string.__res_0x7f115107), null, null, 0, true, null, false, 220, null);
                return;
            }
            ListenAwemeNewPlayer listenAwemeNewPlayerX5 = X();
            if (listenAwemeNewPlayerX5 != null) {
                listenAwemeNewPlayerX5.LJIILLIIL(AudioPlayMode.REPEAT);
            }
            FragmentActivity fragmentActivityT4 = T();
            if (fragmentActivityT4 == null) {
                return;
            }
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivityT4, fragmentActivityT4.getString(R.string.__res_0x7f115102), null, null, 0, true, null, false, 220, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public void Z(C20140813kZ c20140813kZ) {
        onBind(c20140813kZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1351160l9j(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }
}
