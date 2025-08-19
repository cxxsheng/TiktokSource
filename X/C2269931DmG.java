package X;

import android.os.Binder;
import android.os.RemoteCallbackList;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.CallbackRequest;
import com.bytedance.bdp.bdpbase.ipc.MethodInvoker;
import com.bytedance.bdp.bdpbase.ipc.Response;
import com.bytedance.bdp.bdpbase.util.ClassLoaderUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* renamed from: X.1DmG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269931DmG extends AbstractC2269961DmJ {
    public final Object LIZLLL = new Object();
    public final ConcurrentHashMap<String, MethodInvoker> LIZIZ = new ConcurrentHashMap<>();
    public final RemoteCallbackList<InterfaceC2269841Dm7> LIZJ = new RemoteCallbackList<>();
    public final ConcurrentHashMap<Method, Pair<String, String>> LJ = new ConcurrentHashMap<>();

    public final void LIZLLL(Object obj, boolean z) {
        Class<?> clsLJIJJ = C2270161Dmd.LJIJJ(obj);
        String simpleName = clsLJIJJ.getSimpleName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle implement object of: ");
        sb.append(simpleName);
        sb.append(", register: ");
        sb.append(z);
        BdpLogger.i("IPC_Invoker", StringBuilderCache.release(sb));
        LJ(obj, simpleName, z, clsLJIJJ.getDeclaredMethods());
    }

    public final Object LIZJ(final long j, String str) {
        final int callingPid = Binder.getCallingPid();
        final Class<?> cls = this.LIZ.get(str);
        int i = 0;
        if (cls != null) {
            C2270161Dmd.LJIJI(cls);
            Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(ClassLoaderUtil.getApplicationClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: X.1DmH
                /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
                
                    r11 = (X.InterfaceC2269841Dm7) r2.getBroadcastItem(r1);
                 */
                /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x01ad  */
                @Override // java.lang.reflect.InvocationHandler
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invoke(java.lang.Object r33, java.lang.reflect.Method r34, java.lang.Object[] r35) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 530
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2269941DmH.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
                }
            });
            if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
                synchronized (this.LIZLLL) {
                    InterfaceC2269841Dm7 interfaceC2269841Dm7 = null;
                    try {
                        int iBeginBroadcast = this.LIZJ.beginBroadcast();
                        RemoteCallbackList<InterfaceC2269841Dm7> remoteCallbackList = this.LIZJ;
                        while (true) {
                            if (i >= iBeginBroadcast) {
                                break;
                            }
                            if (((Integer) remoteCallbackList.getBroadcastCookie(i)).intValue() == callingPid) {
                                interfaceC2269841Dm7 = (InterfaceC2269841Dm7) remoteCallbackList.getBroadcastItem(i);
                                break;
                            }
                            i++;
                        }
                        this.LIZJ.finishBroadcast();
                    } catch (IllegalStateException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.bdp.ip.Invoker", "handleCallbackWrapper", "java/lang/IllegalStateException", ProfileManager.VERSION);
                        this.LIZJ.finishBroadcast();
                    }
                    if (interfaceC2269841Dm7 != null) {
                        C1296110jiw.LIZ.LIZ(interfaceC2269841Dm7, objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance, j);
                    }
                }
                return objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCallbackProxy error class =");
            sb.append(str);
            BdpLogger.e("IPC_Invoker", StringBuilderCache.release(sb));
            return objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Can't find callback class: ");
        sb2.append(str);
        sb2.append(" map = ");
        sb2.append(this.LIZ);
        BdpLogger.e("IPC_Invoker", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Can't find callback class: ");
        sb3.append(str);
        throw new IllegalStateException(StringBuilderCache.release(sb3));
    }

    public final void LJ(Object obj, String str, boolean z, Method[] methodArr) {
        for (Method method : methodArr) {
            if (!method.isBridge()) {
                String strLJIJ = C2270161Dmd.LJIJ(method);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('-');
                sb.append(strLJIJ);
                String strRelease = StringBuilderCache.release(sb);
                if (z) {
                    if (!this.LIZIZ.containsKey(strRelease)) {
                        synchronized (this.LIZIZ) {
                            if (!this.LIZIZ.containsKey(strRelease)) {
                                MethodInvoker methodInvoker = new MethodInvoker(obj, method, false);
                                LIZ(method, true);
                                if (this.LIZIZ.putIfAbsent(strRelease, methodInvoker) != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("Key conflict with class:");
                                    sb2.append(str);
                                    sb2.append(" method:");
                                    sb2.append(strLJIJ);
                                    sb2.append(". Please try another class/method name.");
                                    String strRelease2 = StringBuilderCache.release(sb2);
                                    BdpLogger.e("IPC_Invoker", strRelease2);
                                    if (C2270161Dmd.LJIIIZ()) {
                                        throw new IllegalStateException(strRelease2);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    synchronized (this.LIZIZ) {
                        LIZ(method, false);
                        this.LIZIZ.remove(strRelease);
                    }
                }
            }
        }
    }

    public static void LIZIZ(CallbackRequest callbackRequest, Response response, long j, String str, String str2, long j2, long j3) throws JSONException {
        long transactResponseCost;
        long transactRequestCost;
        boolean z;
        Response response2 = response;
        if (response2 != null) {
            transactResponseCost = response2.getTransactResponseCost();
            transactRequestCost = response2.getTransactRequestCost();
            if (response2.isDispatched()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Remote callback dispatched, callback response: ");
                sb.append(response2.getStatusMessage());
                sb.append(", request: ");
                sb.append(callbackRequest.toString());
                BdpLogger.i("IPC_Invoker", StringBuilderCache.release(sb));
            } else if (!response2.isSuccess()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Execute remote callback fail: ");
                sb2.append(response2);
                sb2.append(", callback request");
                sb2.append(callbackRequest.LIZIZ());
                BdpLogger.e("IPC_Invoker", StringBuilderCache.release(sb2));
                String str3 = callbackRequest.a;
                String str4 = callbackRequest.b;
                int statusCode = response2.getStatusCode();
                boolean z2 = C2270161Dmd.LIZ;
                if (statusCode != 400 && statusCode != 401) {
                    C2270161Dmd.LJIILJJIL(C2269951DmI.LIZ(statusCode, true), str3, str4, null);
                }
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Execute remote callback error, return null response, request: ");
            sb3.append(callbackRequest.toString());
            BdpLogger.e("IPC_Invoker", StringBuilderCache.release(sb3));
            response2 = new Response(j, null, "unknown callback error", true, 505);
            C2270161Dmd.LJIILJJIL("client_response_callback_null", str, str2, null);
            transactResponseCost = -1;
            transactRequestCost = -1;
        }
        String strLIZ = callbackRequest.LIZ();
        if (!response2.isSuccess() && response2.getStatusCode() != 401) {
            z = false;
        } else {
            z = true;
        }
        C2270161Dmd.LJIILL(strLIZ, z, j2, j3, transactRequestCost, transactResponseCost);
        if (!response2.isSuccess()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Execute remote callback fail: ");
            sb4.append(response2);
            sb4.append(", callback request");
            sb4.append(callbackRequest.LIZIZ());
            BdpLogger.e("IPC_Invoker", StringBuilderCache.release(sb4));
            String str5 = callbackRequest.a;
            String str6 = callbackRequest.b;
            int statusCode2 = response2.getStatusCode();
            if (statusCode2 != 400 && statusCode2 != 401) {
                C2270161Dmd.LJIILJJIL(C2269951DmI.LIZ(statusCode2, true), str5, str6, null);
            }
        }
    }
}
