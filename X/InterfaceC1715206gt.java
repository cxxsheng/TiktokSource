package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastOptionResolutionStrategyInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;

/* renamed from: X.06gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1715206gt {
    C1640706Nu LIZ();

    InterfaceC1162204Zt<Boolean> LIZIZ(DataCenter dataCenter);

    Boolean LIZJ(DataCenter dataCenter);

    void LIZLLL(long j);

    boolean LJFF();

    NextLiveData<Boolean> LJII(DataCenter dataCenter);

    boolean LJIIIIZZ(DataCenter dataCenter);

    C1778706r8 LJIIIZ(DataCenter dataCenter);

    InterfaceC1162204Zt<Boolean> LJIIJ(DataCenter dataCenter);

    InterfaceC1162204Zt<Boolean> LJIIJJI(DataCenter dataCenter);

    Boolean LJIILIIL(DataCenter dataCenter);

    void LJIILJJIL();

    C1768306pS LJIILL();

    Class<? extends ViewModel> LJIILLIIL();

    void LJIIZILJ();

    boolean LJIJ();

    void LJIJI(boolean z);

    void LJIJJ(DataCenter dataCenter, KVData kVData);

    InterfaceC1162204Zt<String> LJIL(DataCenter dataCenter);

    void LJJ(DataCenter dataCenter, boolean z);

    void LJJI();

    Boolean LJJIFFI(DataCenter dataCenter);

    InterfaceC1162204Zt<Boolean> castScreenMode(DataCenter dataCenter);

    boolean isByteMatchCasting(DataCenter dataCenter);

    LiveCastOptionResolutionStrategyInfo liveClarityStrategy();

    boolean liveIconOpt();

    void pause();
}
