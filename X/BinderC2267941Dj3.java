package X;

import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.benchmark.collection.service.ByteBenchProcessInterface;
import com.benchmark.collection.service.ByteBenchService;
import com.benchmark.port.nativePort.ApplogUtilsInvoker;
import com.benchmark.port.nativePort.LogcatInvoker;
import org.json.JSONObject;

/* renamed from: X.1Dj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class BinderC2267941Dj3 extends AbstractBinderC2267151Dhm {
    public final /* synthetic */ ByteBenchService b;

    @Override // X.InterfaceC2267141Dhl
    public final void LJJLIIIJJI() {
        if (this.b.mStatus == ByteBenchService.STATUS.START) {
            this.b.mByteBenchProcess.stopByteBench();
            this.b.mStatus = ByteBenchService.STATUS.STOP;
            InterfaceC2267171Dho interfaceC2267171Dho = this.b.mCallback;
            if (interfaceC2267171Dho != null) {
                interfaceC2267171Dho.onInfo(102, "stop");
                return;
            }
            return;
        }
        InterfaceC2267171Dho interfaceC2267171Dho2 = this.b.mCallback;
        if (interfaceC2267171Dho2 == null) {
            return;
        }
        interfaceC2267171Dho2.onError(102, -1, "stop failed");
    }

    public BinderC2267941Dj3(ByteBenchService byteBenchService) {
        this.b = byteBenchService;
    }

    @Override // X.InterfaceC2267141Dhl
    public final void LJJJJ(int i, String str, String str2, InterfaceC2267171Dho interfaceC2267171Dho) {
        ByteBenchService byteBenchService = this.b;
        byteBenchService.mCallback = interfaceC2267171Dho;
        ByteBenchService.STATUS status = byteBenchService.mStatus;
        ByteBenchService.STATUS status2 = ByteBenchService.STATUS.START;
        if (status != status2 && this.b.mStatus != ByteBenchService.STATUS.DESTROY) {
            ByteBenchService.STATUS status3 = this.b.mStatus;
            ByteBenchService.STATUS status4 = ByteBenchService.STATUS.INVALID;
            if (status3 == status4) {
                this.b.mByteBenchProcess = new ByteBenchProcessInterface();
                ByteBenchService byteBenchService2 = this.b;
                if (byteBenchService2.mByteBenchProcess.init(str, byteBenchService2.mInternalFile, byteBenchService2.mExternalFile, byteBenchService2.mRuntimeLibLoadingPath, byteBenchService2) < 0) {
                    C1784050wPw.LIZIZ("ByteBenchService");
                    this.b.mStatus = status4;
                    return;
                }
                this.b.mByteBenchProcess.setByteBenchCallback(interfaceC2267171Dho);
                C1784050wPw.LIZLLL("ByteBenchService", C2268001Dj9.LJIJI.LJIILL);
                LogcatInvoker.LIZ(C2268001Dj9.LJIJI.LJIILL);
                C1791950wcg.LIZ(new InterfaceC1791960wch() { // from class: X.1Dj2
                    @Override // X.InterfaceC1791960wch
                    public void onEvent(String str3, JSONObject jSONObject) {
                        try {
                            InterfaceC2267171Dho interfaceC2267171Dho2 = this.LIZ.b.mCallback;
                            if (interfaceC2267171Dho2 != null) {
                                interfaceC2267171Dho2.onEvent(str3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            }
                        } catch (RemoteException e) {
                            if (e.getMessage() != null) {
                                e.getMessage();
                                C1784050wPw.LJ("ByteBenchService");
                            }
                        }
                    }
                });
                ApplogUtilsInvoker.Init();
                this.b.mStatus = ByteBenchService.STATUS.INIT;
            }
            ByteBenchService byteBenchService3 = this.b;
            ByteBenchProcessInterface byteBenchProcessInterface = byteBenchService3.mByteBenchProcess;
            if (byteBenchProcessInterface == null) {
                InterfaceC2267171Dho interfaceC2267171Dho2 = byteBenchService3.mCallback;
                if (interfaceC2267171Dho2 != null) {
                    interfaceC2267171Dho2.onError(101, -1, "mByteBenchProcess is null, start failed");
                    return;
                }
                return;
            }
            int iLoadByteBench = byteBenchProcessInterface.loadByteBench(str2);
            if (iLoadByteBench != 0) {
                this.b.mStatus = status4;
                InterfaceC2267171Dho interfaceC2267171Dho3 = this.b.mCallback;
                if (interfaceC2267171Dho3 != null) {
                    interfaceC2267171Dho3.onError(101, iLoadByteBench, "init, loadByteBench start failed");
                    return;
                }
                return;
            }
            int iStartTest = this.b.mByteBenchProcess.startTest(i, str2);
            if (iStartTest < 0) {
                InterfaceC2267171Dho interfaceC2267171Dho4 = this.b.mCallback;
                if (interfaceC2267171Dho4 != null) {
                    interfaceC2267171Dho4.onError(101, iStartTest, "start native task failed");
                }
                this.b.mStatus = ByteBenchService.STATUS.INIT;
                return;
            }
            this.b.mStatus = status2;
            InterfaceC2267171Dho interfaceC2267171Dho5 = this.b.mCallback;
            if (interfaceC2267171Dho5 != null) {
                interfaceC2267171Dho5.onInfo(101, "start");
            }
        }
    }
}
