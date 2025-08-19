package X;

import android.app.Service;
import android.content.Context;
import android.util.Log;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IDispatcher;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.services.SCXService0;
import com.bytedance.scx.services.SCXService1;
import com.bytedance.scx.utils.SCXMonitor;
import com.bytedance.scx.utils.ScxPool;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12S3, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12S3 {
    public static final Class<? extends Service>[] LJI = {SCXService0.class, SCXService1.class};
    public static final String[] LJII = {":scx0", ":scx1"};
    public final Context LIZ;
    public String LIZIZ;
    public String LIZJ;
    public BdpIPC LIZLLL;
    public final Object LJ;
    public final CopyOnWriteArrayList<C12SV> LJFF;

    public final BdpIPC LIZIZ() {
        synchronized (this.LJ) {
            BdpIPC bdpIPC = this.LIZLLL;
            if (bdpIPC != null && bdpIPC.isConnected()) {
                return bdpIPC;
            }
            BdpIPC bdpIPCLIZ = this.LIZLLL;
            if (bdpIPCLIZ == null) {
                bdpIPCLIZ = LIZ(this.LIZ);
                this.LIZLLL = bdpIPCLIZ;
            }
            bdpIPCLIZ.bind();
            return bdpIPCLIZ;
        }
    }

    public final BdpIPC LIZ(final Context context) {
        C19802412Tb.LIZ("SCXProcessInfo", "prepareIpc");
        BdpIPC.Builder bdpIpcBuilder = ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getBdpIpcBuilder(context);
        bdpIpcBuilder.dispatcher(new IDispatcher() { // from class: X.0vmX
            @Override // com.bytedance.bdp.bdpbase.ipc.IDispatcher
            public final void enqueue(Runnable runnable) {
                Lazy lazy = ScxPool.LIZ;
                Intrinsics.checkNotNull(runnable);
                ScxPool.LIZ(runnable);
            }
        });
        String str = this.LIZJ;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceClassName");
            str = null;
        }
        bdpIpcBuilder.className(str);
        final BdpIPC bdpIPCBuild = bdpIpcBuilder.build();
        bdpIPCBuild.setBindCallback(new BdpIPC.BindCallback() { // from class: X.12S4
            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public final void onUnBind() {
                C19802412Tb.LIZ("SCXProcessInfo", "prepareIpc onUnBind");
            }

            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public final void binderDied() {
                C19802412Tb.LIZIZ("SCXProcessInfo", "prepareIpc binderDied");
                C12S3 c12s3 = this;
                Iterator<C12SV> it = c12s3.LJFF.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(c12s3);
                }
                bdpIPCBuild.unbind();
            }

            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public final boolean isBindEnable() {
                Context context2 = context;
                String str2 = this.LIZIZ;
                String str3 = null;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("processName");
                    str2 = null;
                }
                boolean zCheckProcessExist = ProcessUtil.checkProcessExist(context2, str2);
                if (!zCheckProcessExist) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("process:");
                    String str4 = this.LIZIZ;
                    if (str4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("processName");
                    } else {
                        str3 = str4;
                    }
                    sb.append(str3);
                    sb.append(" not exist");
                    SCXMonitor.LIZ("prepareIpc_isBindEnable", StringBuilderCache.release(sb));
                }
                return zCheckProcessExist;
            }

            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public final void onBind(boolean z) {
                C19802412Tb.LIZ("SCXProcessInfo", "prepareIpc onBind");
                C12S3 c12s3 = this;
                Iterator<C12SV> it = c12s3.LJFF.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(c12s3);
                }
            }

            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public final void onRemoteCallException(boolean z, Exception exc, String str2, String str3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isMonitorEvent:");
                sb.append(z);
                sb.append(", className:");
                sb.append(str2);
                sb.append(", methodName:");
                sb.append(str3);
                sb.append(", e:");
                sb.append(Log.getStackTraceString(exc));
                SCXMonitor.LIZ("onRemoteCallException", StringBuilderCache.release(sb));
            }
        });
        Intrinsics.checkNotNull(bdpIPCBuild);
        return bdpIPCBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C12S3(com.bytedance.scx.core.ServiceInfo r5) {
        /*
            r4 = this;
            r4.<init>()
            com.bytedance.scx.core.SCXMgr r0 = com.bytedance.scx.core.SCXMgr.LIZ
            kotlin.Lazy r0 = com.bytedance.scx.core.SCXMgr.LIZIZ
            java.lang.Object r3 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            android.content.ContextWrapper r3 = (android.content.ContextWrapper) r3
            r4.LIZ = r3
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r4.LJ = r0
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r4.LJFF = r0
            r2 = 0
            if (r5 == 0) goto L97
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r0 = r5.getServiceClassName()
            int r0 = r0.length()
            if (r0 <= 0) goto L97
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r0 = r5.getProcess()
            int r0 = r0.length()
            if (r0 <= 0) goto L97
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r3.getPackageName()
            r1.append(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r0 = r5.getProcess()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.LIZIZ = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r0 = r5.getServiceClassName()
            r4.LIZJ = r0
        L63:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "init, serviceClassName:"
            r2.append(r0)
            java.lang.String r0 = r4.LIZJ
            r1 = 0
            if (r0 != 0) goto L77
            java.lang.String r0 = "serviceClassName"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        L77:
            r2.append(r0)
            java.lang.String r0 = ", processName:"
            r2.append(r0)
            java.lang.String r0 = r4.LIZIZ
            if (r0 != 0) goto L95
            java.lang.String r0 = "processName"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L88:
            r2.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "SCXProcessInfo"
            X.C19802412Tb.LIZ(r0, r1)
            return
        L95:
            r1 = r0
            goto L88
        L97:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r3.getPackageName()
            r1.append(r0)
            java.lang.String[] r0 = X.C12S3.LJII
            r0 = r0[r2]
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.LIZIZ = r0
            java.lang.Class<? extends android.app.Service>[] r0 = X.C12S3.LJI
            r0 = r0[r2]
            java.lang.String r1 = r0.getName()
            java.lang.String r0 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r4.LIZJ = r1
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12S3.<init>(com.bytedance.scx.core.ServiceInfo):void");
    }
}
