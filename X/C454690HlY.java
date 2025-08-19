package X;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.video.qos.CUCCQOSSpeedUpConfig;
import com.ss.android.ugc.aweme.video.qos.QOSCredential;
import com.ss.android.ugc.aweme.video.qos.QOSSpeedUpApi;
import com.ss.android.ugc.aweme.video.qos.QOSTokenConfig;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HlY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454690HlY implements InterfaceC454720Hlb {
    public static final List<String> LJI = Arrays.asList("46000", "46002", "46004", "46007");
    public static final List<String> LJII = Arrays.asList("46001", "46006", "46009");
    public static final List<String> LJIIIIZZ = Arrays.asList("46003", "46005", "46011");
    public final CUCCQOSSpeedUpConfig LIZ;
    public List<String> LIZIZ;
    public List<String> LIZJ;
    public long LIZLLL;
    public QOSCredential LJ;
    public String LJFF = "";

    public static String LIZ(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(759853497);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static Enumeration LIZIZ(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(759853497);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public C454690HlY() {
        int i;
        CUCCQOSSpeedUpConfig cUCCQOSSpeedUpConfig = (CUCCQOSSpeedUpConfig) ABManager.getInstance().getValueSafely(true, "qos_config", 31744, CUCCQOSSpeedUpConfig.class, null);
        this.LIZ = cUCCQOSSpeedUpConfig;
        if (cUCCQOSSpeedUpConfig == null) {
            i = 0;
        } else {
            i = cUCCQOSSpeedUpConfig.qosIpCounts;
        }
        this.LIZIZ = new ArrayList(i);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("CUCCQOSSpeedUpManager");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0HlZ
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void LJI(Message message) throws ExecutionException, InterruptedException, NoSuchAlgorithmException, InvalidKeyException {
                C454690HlY c454690HlY;
                CUCCQOSSpeedUpConfig cUCCQOSSpeedUpConfig2;
                List<String> list;
                List<String> list2;
                super.handleMessage(message);
                int i2 = message.what;
                if (i2 == 1) {
                    Pair pair = (Pair) message.obj;
                    C454690HlY c454690HlY2 = this.r;
                    String str = (String) pair.first;
                    Object obj = pair.second;
                    CUCCQOSSpeedUpConfig cUCCQOSSpeedUpConfig3 = c454690HlY2.LIZ;
                    if (cUCCQOSSpeedUpConfig3 != null && cUCCQOSSpeedUpConfig3.qosIpCounts >= 1 && (list2 = cUCCQOSSpeedUpConfig3.qosHosts) != null && !list2.isEmpty()) {
                        Iterator<String> it = c454690HlY2.LIZ.qosHosts.iterator();
                        while (it.hasNext()) {
                            if (str.contains(it.next())) {
                                ArrayList arrayList = new ArrayList(c454690HlY2.LIZIZ);
                                c454690HlY2.LIZJ = arrayList;
                                if (arrayList.contains(obj)) {
                                    if (System.currentTimeMillis() - c454690HlY2.LIZLLL > 1800000) {
                                        ((ArrayList) c454690HlY2.LIZJ).remove(((ArrayList) c454690HlY2.LIZJ).indexOf(obj));
                                        ((ArrayList) c454690HlY2.LIZJ).add(obj);
                                        c454690HlY2.LIZJ(c454690HlY2.LIZJ);
                                        return;
                                    } else {
                                        c454690HlY2.LIZIZ.remove(c454690HlY2.LIZIZ.indexOf(obj));
                                        c454690HlY2.LIZIZ.add(obj);
                                        return;
                                    }
                                }
                                while (((ArrayList) c454690HlY2.LIZJ).size() >= c454690HlY2.LIZ.qosIpCounts) {
                                    ((ArrayList) c454690HlY2.LIZJ).remove(0);
                                }
                                ((ArrayList) c454690HlY2.LIZJ).add(obj);
                                c454690HlY2.LIZJ(c454690HlY2.LIZJ);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                if (i2 != 2 || (cUCCQOSSpeedUpConfig2 = (c454690HlY = this.r).LIZ) == null || cUCCQOSSpeedUpConfig2.qosIpCounts < 1 || (list = cUCCQOSSpeedUpConfig2.qosHosts) == null || list.isEmpty() || c454690HlY.LJ != null) {
                    return;
                }
                String str2 = QOSTokenConfig.LIZIZ;
                if (!TextUtils.isEmpty(str2)) {
                    c454690HlY.LJ = (QOSCredential) GsonProtectorUtils.fromJson(new Gson(), str2, QOSCredential.class);
                }
                if (c454690HlY.LJ != null) {
                    return;
                }
                QOSCredential qOSCredentialLIZJ = QOSSpeedUpApi.LIZJ();
                c454690HlY.LJ = qOSCredentialLIZJ;
                if (qOSCredentialLIZJ == null) {
                    return;
                }
                String serviceCredential = GsonProtectorUtils.toJson(new Gson(), c454690HlY.LJ);
                Intrinsics.checkNotNullParameter(serviceCredential, "serviceCredential");
                Object value = QOSTokenConfig.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((Keva) value).storeString("qosServiceCredential", serviceCredential);
            }
        };
        QmiHandler.setName2(transmitHandler, "CUCCQOSSpeedUpManager_<init>_handler");
        transmitHandler.obtainMessage(2).sendToTarget();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.util.List<java.lang.String> r23) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        /*
            Method dump skipped, instructions count: 685
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C454690HlY.LIZJ(java.util.List):void");
    }
}
