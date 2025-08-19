package X;

import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;

/* renamed from: X.13Qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20049813Qf implements InterfaceC20067413Wz {
    public final TransmitHandler a;
    public final InterfaceC20049613Qd b;

    public /* synthetic */ boolean LIZLLL(PlayerCommand playerCommand) {
        return false;
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJ() {
    }

    @Override // X.C13X4
    public /* synthetic */ Map LJIIIIZZ() {
        return null;
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJIIIZ() {
    }

    @Override // X.C13X4
    public /* synthetic */ Map LJIIJ() {
        return null;
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJIILIIL() {
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJIILJJIL(Surface surface) {
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJIIZILJ(Surface surface) {
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJIJI() {
    }

    @Override // X.C13X4
    public /* synthetic */ Map LJIL() {
        return null;
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJJ(Map map) {
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJJII() {
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJJIL() {
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJJIZ() {
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJJJIL() {
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJJJJI() {
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJJJJIZL() {
    }

    @Override // X.C13X4
    public /* synthetic */ Map LJJJJJ() {
        return null;
    }

    @Override // X.InterfaceC20067413Wz
    public final /* synthetic */ void LJJJJLI(boolean z) {
    }

    @Override // X.C13X4
    public /* synthetic */ Map LJJJJLL() {
        return null;
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJJJJZ() {
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJJL() {
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJJLIIIIJ() {
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJJLIIIJILLIZJL(boolean z) {
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void LJJLIIIJJIZ(Map map) {
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ int getOrder() {
        return 0;
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ boolean isEnable() {
        return true;
    }

    @Override // X.InterfaceC20067413Wz
    public /* synthetic */ void onSeekStart() {
    }

    public Object execCommand(PlayerCommand playerCommand) {
        return playerCommand.LIZ();
    }

    public C20049813Qf(InterfaceC20049613Qd interfaceC20049613Qd) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseTTPlayerHelper_<init>_mainHandler");
        this.a = transmitHandler;
        this.b = interfaceC20049613Qd;
    }
}
