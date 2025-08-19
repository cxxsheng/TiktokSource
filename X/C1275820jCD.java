package X;

import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.jato.JatoListener;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.JatoXLConfig;
import com.bytedance.common.jato.jit.JitBlock;
import com.bytedance.common.jato.jit.JitOptions;
import com.bytedance.common.jato.logcut.LogCut;

/* renamed from: X.0jCD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275820jCD implements BdpCpuSetService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService
    public final void bindBigCore() {
        Jato.bindBigCore();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService
    public final void disableClassVerify() {
        Jato.disableClassVerify();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService
    public final void lightJitBlockStart() {
        JitBlock.lightJitBlockStart();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService
    public final void lightJitBlockStop() {
        JitBlock.lightJitBlockStop();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService
    public final void logCutStart() {
        JatoXL.logCutStart();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService
    public final void resetCoreBind() {
        Jato.resetCoreBind();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService
    public final boolean isInited() {
        return JatoXL.isInited();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService
    public final void initJitBlock(boolean z) {
        JitBlock.initJitBlock(z);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService
    public final void startBlockGc(String str) {
        JatoXL.startBlockGc(str);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService
    public final void stopBlockGc(String str) {
        JatoXL.stopBlockGc(str);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService
    public final void setJitCompileInterval(int i) {
        JitBlock.setInterval(i);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService
    public final void initJatoXL(BdpCpuSetService.BdpJatoConfig bdpJatoConfig) {
        JatoXLConfig.Builder builder = new JatoXLConfig.Builder();
        builder.setContext(BdpBaseApp.getApplication());
        builder.setIsDebug(DebugUtil.DEBUG);
        builder.setExecutor(BdpPool.getCpuExecutor());
        builder.setUseLogCut(bdpJatoConfig.useLogCut);
        builder.setLogCutType(LogCut.LOGCUT_ALL_LOG);
        builder.setMonitor(new JatoListener() { // from class: X.02QW
            @Override // com.bytedance.common.jato.JatoListener
            public final void onDebugInfo(String str) {
                if (DebugUtil.DEBUG) {
                    BdpLogger.d("BdpCpuSetServiceImpl", str);
                }
            }

            @Override // com.bytedance.common.jato.JatoListener
            public final void onErrorInfo(String str, Throwable th) {
                BdpLogger.e("BdpCpuSetServiceImpl", str, th);
            }
        });
        JatoXL.init(builder.build());
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService
    public final void setCompilerOptionsExplicit(int i, boolean z) {
        JitOptions.setCompilerOptionsExplicit(i, z);
    }
}
