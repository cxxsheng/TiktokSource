package Y;

import X.C14L8;
import X.C1HBJ;
import X.C1HKV;
import android.content.Context;
import android.view.SurfaceHolder;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.LinkChain;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.keva.Keva;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.ability.camera.AVCameraParams;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVScanSettings;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class ACallableS74S0300000_51 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS74S0300000_51 aCallableS74S0300000_51) {
        LinkChain<?, ?> linkChainLJI;
        C1HBJ c1hbj = (C1HBJ) aCallableS74S0300000_51.l0;
        if (c1hbj != null) {
            ((PuppetValue) aCallableS74S0300000_51.l1).LIZ.LJ = c1hbj;
        } else {
            ((PuppetValue) aCallableS74S0300000_51.l1).LIZ.LIZLLL = aCallableS74S0300000_51.l2;
        }
        PuppetValue puppetValue = (PuppetValue) aCallableS74S0300000_51.l1;
        Flow flow = puppetValue.LIZ;
        flow.LJIJI = puppetValue.LJIIJ;
        flow.LJIJ = null;
        LinkChain<? super T, ?> linkChain = puppetValue.LJ;
        if (linkChain == 0 || (linkChainLJI = linkChain.LJI(flow)) == null) {
            return null;
        }
        linkChainLJI.LIZIZ(((PuppetValue) aCallableS74S0300000_51.l1).LIZ);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS74S0300000_51 aCallableS74S0300000_51) {
        synchronized (((ScanQRCodeActivityV2) aCallableS74S0300000_51.l2)) {
            ScanQRCodeActivityV2 scanQRCodeActivityV2 = (ScanQRCodeActivityV2) aCallableS74S0300000_51.l2;
            IQRCodeScanner iQRCodeScanner = scanQRCodeActivityV2.h;
            if (iQRCodeScanner != null && scanQRCodeActivityV2.f11937m) {
                iQRCodeScanner.startScan(scanQRCodeActivityV2, (AVCameraParams) aCallableS74S0300000_51.l0, scanQRCodeActivityV2.g.getHolder(), (AVScanSettings) aCallableS74S0300000_51.l1);
                ALog.i("scan_", "start scan");
                ((ScanQRCodeActivityV2) aCallableS74S0300000_51.l2).I = true;
                String strLIZ = C1HKV.LIZ();
                Keva keva = C1HKV.LIZ;
                keva.storeLong(C1HKV.LIZJ, System.currentTimeMillis());
                C14L8.LIZIZ((int) (System.currentTimeMillis() - keva.getLong(C1HKV.LIZIZ, System.currentTimeMillis())), strLIZ);
            }
        }
        return null;
    }

    public static final Object call$3(ACallableS74S0300000_51 aCallableS74S0300000_51) {
        boolean z;
        Context context = ((ScanSurfaceView) aCallableS74S0300000_51.l0).getContext();
        ScanSurfaceView scanSurfaceView = (ScanSurfaceView) aCallableS74S0300000_51.l0;
        if (scanSurfaceView.b != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && context != null) {
            AVCameraParams aVCameraParams = (AVCameraParams) aCallableS74S0300000_51.l1;
            AVScanSettings aVScanSettings = (AVScanSettings) aCallableS74S0300000_51.l2;
            synchronized (context) {
                if (scanSurfaceView.getHolder() != null) {
                    scanSurfaceView.f11939m.LIZ("ScanSurfaceView, real call QRCodeScanner.startScan");
                    IQRCodeScanner iQRCodeScanner = scanSurfaceView.b;
                    if (iQRCodeScanner != null) {
                        Context context2 = scanSurfaceView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        SurfaceHolder holder = scanSurfaceView.getHolder();
                        Intrinsics.checkNotNullExpressionValue(holder, "getHolder(...)");
                        iQRCodeScanner.startScan(context2, aVCameraParams, holder, aVScanSettings);
                    }
                }
                if (!scanSurfaceView.d) {
                    String strLIZ = C1HKV.LIZ();
                    Keva keva = C1HKV.LIZ;
                    keva.storeLong(C1HKV.LIZJ, System.currentTimeMillis());
                    C14L8.LIZIZ((int) (System.currentTimeMillis() - keva.getLong(C1HKV.LIZIZ, System.currentTimeMillis())), strLIZ);
                }
                scanSurfaceView.d = true;
            }
        }
        return null;
    }

    public static final Object call$0(ACallableS74S0300000_51 aCallableS74S0300000_51) throws Throwable {
        Function1 function1 = (Function1) aCallableS74S0300000_51.l0;
        if (function1 != null) {
            function1.invoke((Flow) aCallableS74S0300000_51.l1);
        }
        int i = ((Flow) aCallableS74S0300000_51.l1).LJIL;
        if (i > 0) {
            StringBuilder sb = new StringBuilder();
            LinkedList linkedList = new LinkedList();
            StackTraceElement[] stacks = ThreadMethodProxy.currentThread().getStackTrace();
            String name = LinkChain.class.getName();
            Intrinsics.checkNotNullExpressionValue(stacks, "stacks");
            if (stacks.length != 0) {
                boolean z = false;
                for (StackTraceElement stackTraceElement : stacks) {
                    if (Intrinsics.areEqual(stackTraceElement.getClassName(), name)) {
                        z = true;
                    } else {
                        if (z) {
                            linkedList.addFirst(stackTraceElement.toString());
                        }
                        if (linkedList.size() >= i) {
                            break;
                        }
                    }
                }
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (sb.length() > 0) {
                    sb.append("\n");
                } else {
                    sb.append("Chain start->");
                }
                sb.append(str);
            }
            Flow flow = (Flow) aCallableS74S0300000_51.l1;
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            flow.appendTrace(string);
        }
        LinkChain<?, ?> linkChain = (LinkChain) aCallableS74S0300000_51.l2;
        LinkChain<?, ?> linkChainLIZJ = linkChain.LIZJ((Flow) aCallableS74S0300000_51.l1, linkChain);
        if (linkChainLIZJ == null) {
            return null;
        }
        linkChainLIZJ.LIZIZ((Flow) aCallableS74S0300000_51.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS74S0300000_51(Object obj, C1HBJ c1hbj, PuppetValue<T> puppetValue, T t2) {
        this.$t = t2;
        this.l0 = obj;
        this.l1 = c1hbj;
        this.l2 = puppetValue;
    }
}
