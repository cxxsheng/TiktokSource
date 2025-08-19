package X;

import android.os.Binder;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.BdpIPCBinder;
import com.bytedance.bdp.bdpbase.ipc.ITransfer;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1DmF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class BinderC2269921DmF extends ITransfer.Stub implements BdpIPCBinder {
    public final C2269931DmG a = new C2269931DmG();

    @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPCBinder
    public final void registerObject(IpcInterface ipcInterface) {
        this.a.LIZLLL(ipcInterface, true);
    }

    @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPCBinder
    public final void unRegisterObject(IpcInterface ipcInterface) {
        this.a.LIZLLL(ipcInterface, false);
    }

    @Override // com.bytedance.bdp.bdpbase.ipc.ITransfer
    public final void register(InterfaceC2269841Dm7 interfaceC2269841Dm7) {
        int callingPid = Binder.getCallingPid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register callback:");
        sb.append(interfaceC2269841Dm7);
        sb.append(" pid:");
        sb.append(callingPid);
        BdpLogger.i("IPC_BdpIPCBinder", StringBuilderCache.release(sb));
        if (interfaceC2269841Dm7 != null) {
            this.a.LIZJ.register(interfaceC2269841Dm7, Integer.valueOf(callingPid));
        }
    }

    @Override // com.bytedance.bdp.bdpbase.ipc.ITransfer
    public final void unRegister(InterfaceC2269841Dm7 interfaceC2269841Dm7) {
        int callingPid = Binder.getCallingPid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unRegister callback:");
        sb.append(interfaceC2269841Dm7);
        sb.append(" pid:");
        sb.append(callingPid);
        BdpLogger.i("IPC_BdpIPCBinder", StringBuilderCache.release(sb));
        if (interfaceC2269841Dm7 != null) {
            this.a.LIZJ.unregister(interfaceC2269841Dm7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0129  */
    @Override // com.bytedance.bdp.bdpbase.ipc.ITransfer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.bdpbase.ipc.Response<java.lang.Object> execute(com.bytedance.bdp.bdpbase.ipc.Request r21) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.BinderC2269921DmF.execute(com.bytedance.bdp.bdpbase.ipc.Request):com.bytedance.bdp.bdpbase.ipc.Response");
    }
}
