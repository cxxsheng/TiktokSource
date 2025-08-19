package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IDispatcher;
import com.bytedance.bdp.bdpbase.ipc.ITransfer;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.MethodInvoker;
import com.bytedance.bdp.bdpbase.ipc.Request;
import com.bytedance.bdp.bdpbase.ipc.annotation.ResponseCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;

/* renamed from: X.1DmL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269981DmL {
    public static final AtomicLong LJJIFFI = new AtomicLong();
    public final InterfaceC2270121DmZ LIZ;
    public final C2270021DmP LIZIZ;
    public final boolean LIZJ;
    public final Object[] LIZLLL;
    public final IDispatcher LJ;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final C2269901DmD LJIIIZ;
    public Request LJIIJ;
    public final IpcBaseCallback<Object> LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public final AtomicBoolean LJFF = new AtomicBoolean(false);
    public String LJIILLIIL = "target_binder_process_died";
    public long LJIJJ = -1;
    public long LJIJJLI = -1;
    public long LJIL = -1;
    public long LJJ = -1;
    public long LJJI = -1;
    public final long LJI = LJJIFFI.incrementAndGet();

    public final String LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteCall {id=");
        sb.append(this.LJI);
        sb.append(", methodName=");
        sb.append(this.LJIILJJIL);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0175 A[Catch: all -> 0x01a0, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {, blocks: (B:62:0x00f8, B:64:0x00fc, B:66:0x0100, B:68:0x0114, B:71:0x0175, B:70:0x0155), top: B:79:0x00f8, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.bdpbase.ipc.Response<?> LIZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2269981DmL.LIZ():com.bytedance.bdp.bdpbase.ipc.Response");
    }

    public final void LIZIZ(ITransfer iTransfer) throws JSONException, SecurityException {
        this.LJIIJ.setIsLocal(LJFF(iTransfer));
        this.LJIJJ = System.nanoTime() - this.LJIJ;
        LJ(iTransfer, this.LJIIJ);
    }

    public final void LIZLLL(boolean z) throws JSONException {
        C2270161Dmd.LJIILLIIL(this.LJIILJJIL, z, false, this.LJIJI, this.LJIJJ, this.LJIL, this.LJJ, this.LJJI, this.LJIJJLI);
    }

    public final boolean LJFF(ITransfer iTransfer) throws SecurityException {
        C2269901DmD c2269901DmD;
        if (this.LJII || iTransfer == null || (iTransfer instanceof BinderC2269921DmF)) {
            return true;
        }
        C2270021DmP c2270021DmP = this.LIZIZ;
        if (c2270021DmP != null && c2270021DmP.LJIIIZ && (c2269901DmD = this.LJIIIZ) != null) {
            IpcBaseCallback<Object> ipcBaseCallback = this.LJIIJJI;
            if (ipcBaseCallback != null) {
                long j = this.LJI;
                boolean z = C2270161Dmd.LIZ;
                Class<?>[] interfaces = ipcBaseCallback.getClass().getInterfaces();
                if (interfaces.length == 1) {
                    Class<?> cls = interfaces[0];
                    if (cls.getName().equals(IpcBaseCallback.class.getName())) {
                        String simpleName = cls.getSimpleName();
                        for (Method method : cls.getDeclaredMethods()) {
                            if (!method.isBridge()) {
                                String strLJIJ = C2270161Dmd.LJIJ(method);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(simpleName);
                                sb.append('-');
                                sb.append(j);
                                sb.append('-');
                                sb.append(strLJIJ);
                                String strRelease = StringBuilderCache.release(sb);
                                synchronized (c2269901DmD.LIZJ) {
                                    MethodInvoker methodInvoker = new MethodInvoker(ipcBaseCallback, method, method.isAnnotationPresent(ResponseCallback.class));
                                    Set<String> hashSet = c2269901DmD.LIZJ.get(Long.valueOf(j));
                                    if (hashSet == null) {
                                        hashSet = new HashSet<>();
                                    }
                                    hashSet.add(strRelease);
                                    c2269901DmD.LIZJ.put(Long.valueOf(j), hashSet);
                                    c2269901DmD.LIZ(method, true);
                                    if (c2269901DmD.LIZIZ.putIfAbsent(strRelease, methodInvoker) != null) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("Key conflict with class:");
                                        sb2.append(simpleName);
                                        sb2.append(" method:");
                                        sb2.append(strLJIJ);
                                        sb2.append(". Please try another class/method name.");
                                        throw new IllegalStateException(StringBuilderCache.release(sb2));
                                    }
                                }
                            }
                        }
                        return false;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("error when validateCallbackObject(), Interface '");
                    sb3.append(cls.getSimpleName());
                    sb3.append("' isn't 'IPCBaseCallback'");
                    String strRelease2 = StringBuilderCache.release(sb3);
                    BdpLogger.e("IPC_Utils", strRelease2);
                    throw new IllegalArgumentException(strRelease2);
                }
                throw new IllegalArgumentException("Remote object must extend just one interface.");
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("RemoteCall registerCallback, callback object of index ");
            sb4.append(this.LIZLLL.length - 1);
            sb4.append(" is null, may cause not find callback method, request{ id=");
            sb4.append(this.LJI);
            sb4.append(", method=");
            sb4.append(this.LJIILJJIL);
            sb4.append("}");
            BdpLogger.w("IPC_RemoteCall", StringBuilderCache.release(sb4));
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.bdpbase.ipc.Response<java.lang.Object> LJ(com.bytedance.bdp.bdpbase.ipc.ITransfer r22, com.bytedance.bdp.bdpbase.ipc.Request r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2269981DmL.LJ(com.bytedance.bdp.bdpbase.ipc.ITransfer, com.bytedance.bdp.bdpbase.ipc.Request):com.bytedance.bdp.bdpbase.ipc.Response");
    }

    public final void LIZJ(String str, String str2, String str3) throws JSONException {
        this.LJFF.set(true);
        if (this.LJIIJJI != null) {
            String strLIZIZ = C2269951DmI.LIZIZ(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error occur in ");
            sb.append(strLIZIZ);
            sb.append(", error message: ");
            sb.append(str2);
            this.LJIIJJI.onResponse(102, StringBuilderCache.release(sb), null);
        }
        if (!this.LIZJ && !str.equals("method_illegal_access") && !str.equals("method_invocation_fail")) {
            C2270161Dmd.LJIILJJIL(str, this.LJIIL, this.LJIILIIL, str3);
        }
        LIZLLL(false);
    }

    public C2269981DmL(C2270021DmP c2270021DmP, Object[] objArr, IDispatcher iDispatcher, C2270001DmN c2270001DmN, boolean z, C2269901DmD c2269901DmD, IpcBaseCallback ipcBaseCallback, long j, String str) {
        this.LIZ = c2270001DmN;
        this.LIZIZ = c2270021DmP;
        this.LIZJ = c2270021DmP.LJFF != -1;
        this.LIZLLL = objArr;
        this.LJ = iDispatcher;
        this.LJII = z;
        this.LJIIIIZZ = c2270021DmP.LJ;
        this.LJIIIZ = c2269901DmD;
        this.LJIIJJI = ipcBaseCallback;
        String str2 = c2270021DmP.LIZ;
        this.LJIIL = str2;
        String str3 = c2270021DmP.LIZJ;
        this.LJIILIIL = str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(str3);
        this.LJIILJJIL = StringBuilderCache.release(sb);
        this.LJIIZILJ = j;
        this.LJIILL = str;
    }
}
