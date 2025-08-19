package X;

import android.app.Application;
import android.content.Context;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.monitor.BdpExceptionMonitor;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IDispatcher;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.minigame.merge.appbase.ipc.MiniGameMainIpcService;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.process.callback.IpcCallbackManagerProxy;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* renamed from: X.0Ivs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486570Ivs {
    public final Set<InterfaceC486600Ivv> LIZ = new CopyOnWriteArraySet();
    public final BdpIPC LIZIZ;

    public C486570Ivs() {
        Context applicationContext = BdpBaseApp.getApplication().getApplicationContext();
        BdpIPC.Builder bdpIpcBuilder = BaseInvCallerUtil.getIpcDelegate().getBdpIpcBuilder(applicationContext);
        bdpIpcBuilder.packageName(applicationContext.getPackageName());
        bdpIpcBuilder.className(MiniGameMainIpcService.class.getName());
        bdpIpcBuilder.dispatcher(new IDispatcher() { // from class: X.0Ivu
            @Override // com.bytedance.bdp.bdpbase.ipc.IDispatcher
            public final void enqueue(Runnable runnable) {
                BdpPool.execute(BdpTask.TaskType.IO, runnable);
            }
        });
        BdpIPC bdpIPCBuild = bdpIpcBuilder.build();
        this.LIZIZ = bdpIPCBuild;
        bdpIPCBuild.setBindCallback(new BdpIPC.BindCallback() { // from class: X.0Ivt
            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public final void onUnBind() {
            }

            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public final boolean isBindEnable() {
                Application application = BdpBaseApp.getApplication();
                return ProcessUtil.checkProcessExist(application, application.getPackageName());
            }

            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public final void binderDied() {
                if (isBindEnable()) {
                    this.LIZ.LIZIZ.bind();
                    return;
                }
                C0JTV.LIZLLL("ServiceBindManager", "Host process has been killed.");
                IpcCallbackManagerProxy.getInstance().onCallProcessDead("hostProcess");
                C486570Ivs c486570Ivs = this.LIZ;
                c486570Ivs.getClass();
                synchronized (C486570Ivs.class) {
                    Iterator it = ((CopyOnWriteArraySet) c486570Ivs.LIZ).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC486600Ivv) it.next()).onDied();
                    }
                }
            }

            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public final void onBind(boolean z) {
                C486570Ivs c486570Ivs = this.LIZ;
                c486570Ivs.getClass();
                synchronized (C486570Ivs.class) {
                    Iterator it = ((CopyOnWriteArraySet) c486570Ivs.LIZ).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC486600Ivv) it.next()).onAlive(z);
                    }
                }
            }

            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public final void onRemoteCallException(boolean z, Exception exc, String str, String str2) {
                if (!z) {
                    JSONObject jSONObject = new JSONObject();
                    C482950Iq2.LIZIZ(null, null, null, jSONObject);
                    BdpExceptionMonitor.reportIPCCustomException(null, null, "ServiceBindManager_onRemoteCallException", str, str2, exc, null, jSONObject);
                }
            }
        });
    }

    public final void LIZ(InterfaceC486600Ivv interfaceC486600Ivv) {
        AppBrandLogger.d("ServiceBindManager", "registerHostProcessLifeListener:", interfaceC486600Ivv);
        if (interfaceC486600Ivv == null) {
            return;
        }
        synchronized (C486570Ivs.class) {
            ((CopyOnWriteArraySet) this.LIZ).add(interfaceC486600Ivv);
        }
    }

    public final void LIZIZ(InterfaceC486600Ivv interfaceC486600Ivv) {
        AppBrandLogger.d("ServiceBindManager", "unregisterHostProcessLifeListener:", interfaceC486600Ivv);
        if (interfaceC486600Ivv == null) {
            return;
        }
        synchronized (C486570Ivs.class) {
            ((CopyOnWriteArraySet) this.LIZ).remove(interfaceC486600Ivv);
        }
    }
}
