package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.douyin.permission.listener.IPermissionPopupListenerFactory;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0iOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1245060iOb implements TimonSystem {
    public static volatile boolean LJIIIIZZ;
    public static final List<InterfaceC856280Xbj> LJIIIZ = new ArrayList();
    public final TransmitHandler LIZ;
    public int LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public final Map<String, Integer> LJFF;
    public final RunnableC1245070iOc LJI;
    public final Application LJII;

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "RequestPermissionsSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0iOc] */
    public C1245060iOb(Application application) {
        this.LJII = application;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RequestPermissionsSystem_<init>_handler");
        this.LIZ = transmitHandler;
        this.LIZIZ = -1;
        this.LJ = "";
        this.LJFF = new LinkedHashMap();
        this.LJI = new Runnable() { // from class: X.0iOc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RequestPermissionsSystem request Permission popup showed permissionStatus=");
                sb.append(this.a.LJFF);
                sb.append(", eventId=");
                sb.append(this.a.LJ);
                sb.append(" -- thread=");
                sb.append(ThreadMethodProxy.currentThread());
                C1243720iMR.LJ("PermissionAppLog", StringBuilderCache.release(sb));
                Iterator it = ((ArrayList) C1245060iOb.LJIIIZ).iterator();
                while (it.hasNext()) {
                    InterfaceC856280Xbj interfaceC856280Xbj = (InterfaceC856280Xbj) it.next();
                    C1245060iOb c1245060iOb = this.a;
                    interfaceC856280Xbj.LIZ(c1245060iOb.LIZIZ, c1245060iOb.LJ, c1245060iOb.LJFF);
                }
            }
        };
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        Object orNull;
        int iIntValue;
        Object orNull2;
        Object orNull3;
        Integer orNull4;
        Object orNull5;
        int iIntValue2;
        Object orNull6;
        C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1246130iQK.class);
        if (!(c0itfLIZIZ instanceof C1246130iQK)) {
            c0itfLIZIZ = null;
        }
        C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZIZ;
        if (c1246130iQK != null) {
            if (ArraysKt___ArraysKt.contains(new int[]{102600, 102601}, c1246130iQK.LIZ())) {
                C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1244930iOO.class);
                if (!(c0itfLIZIZ2 instanceof C1244930iOO) || c0itfLIZIZ2 == null) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null);
                    this.LJ = strReplace$default;
                    timonEntity.LIZ(C1244930iOO.class, new C1244930iOO(strReplace$default));
                }
                if (!LJIIIIZZ) {
                    LJIIIIZZ = true;
                    Set services = ServiceManager.get().getServices(IPermissionPopupListenerFactory.class, true);
                    if (services != null) {
                        Iterator it = services.iterator();
                        while (it.hasNext()) {
                            ((ArrayList) LJIIIZ).add(((IPermissionPopupListenerFactory) it.next()).LIZ());
                        }
                    }
                }
                this.LIZJ = System.currentTimeMillis();
                Object[] objArr = c1246130iQK.f;
                if (objArr != null) {
                    orNull5 = ArraysKt___ArraysKt.getOrNull(objArr, 1);
                } else {
                    orNull5 = null;
                }
                if (!(orNull5 instanceof Integer)) {
                    orNull5 = null;
                }
                Integer num = (Integer) orNull5;
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = -1;
                }
                this.LIZIZ = iIntValue2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RequestPermissionsSystem requestPermissions called, eventId=");
                sb.append(this.LJ);
                sb.append(", requestCode=");
                sb.append(this.LIZIZ);
                C1243720iMR.LJ("PermissionAppLog", StringBuilderCache.release(sb));
                if (this.LIZIZ >= 0) {
                    Object[] objArr2 = c1246130iQK.f;
                    if (objArr2 != null) {
                        orNull6 = ArraysKt___ArraysKt.getOrNull(objArr2, 0);
                    } else {
                        orNull6 = null;
                    }
                    if (!(orNull6 instanceof Object[])) {
                        orNull6 = null;
                    }
                    Object[] objArr3 = (Object[]) orNull6;
                    if (objArr3 != null) {
                        for (Object obj : objArr3) {
                            if (!(obj instanceof String)) {
                                obj = null;
                            }
                            String str = (String) obj;
                            if (str != null) {
                                Map<String, Integer> map = this.LJFF;
                                InterfaceC832770Weu interfaceC832770Weu = C1244820iOD.LIZ;
                                map.put(str, Integer.valueOf(C1244820iOD.LIZ(this.LJII, str)));
                            }
                        }
                    }
                    this.LIZ.postDelayed(this.LJI, C1244540iNl.LJFF);
                }
            }
            if (ArraysKt___ArraysKt.contains(new int[]{102611, 102612}, c1246130iQK.LIZ())) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
                Object[] objArr4 = c1246130iQK.f;
                if (objArr4 != null) {
                    orNull = ArraysKt___ArraysKt.getOrNull(objArr4, 0);
                } else {
                    orNull = null;
                }
                if (!(orNull instanceof Integer)) {
                    orNull = null;
                }
                Integer num2 = (Integer) orNull;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = -1;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("RequestPermissionsSystem onRequestPermissionsResult called, resultCode=");
                sb2.append(iIntValue);
                sb2.append(", eventId=");
                sb2.append(this.LJ);
                sb2.append(", interval=");
                sb2.append(jCurrentTimeMillis);
                C1243720iMR.LJ("PermissionAppLog", StringBuilderCache.release(sb2));
                if (iIntValue >= 0 && iIntValue == this.LIZIZ) {
                    if (this.LIZLLL) {
                        this.LIZLLL = false;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Object[] objArr5 = c1246130iQK.f;
                        if (objArr5 != null) {
                            orNull2 = ArraysKt___ArraysKt.getOrNull(objArr5, 1);
                        } else {
                            orNull2 = null;
                        }
                        if (!(orNull2 instanceof Object[])) {
                            orNull2 = null;
                        }
                        Object[] objArr6 = (Object[]) orNull2;
                        Object[] objArr7 = c1246130iQK.f;
                        if (objArr7 != null) {
                            orNull3 = ArraysKt___ArraysKt.getOrNull(objArr7, 2);
                        } else {
                            orNull3 = null;
                        }
                        if (!(orNull3 instanceof int[])) {
                            orNull3 = null;
                        }
                        int[] iArr = (int[]) orNull3;
                        if (objArr6 != null) {
                            int length = objArr6.length;
                            int i = 0;
                            int i2 = 0;
                            while (i < length) {
                                Object obj2 = objArr6[i];
                                int i3 = i2 + 1;
                                if ((obj2 instanceof String) && obj2 != null && iArr != null && (orNull4 = ArraysKt___ArraysKt.getOrNull(iArr, i2)) != null) {
                                    linkedHashMap.put(obj2, orNull4);
                                }
                                i++;
                                i2 = i3;
                            }
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("request Permission popup dismissed permissionResult=");
                        sb3.append(linkedHashMap);
                        sb3.append(", eventId=");
                        sb3.append(this.LJ);
                        sb3.append(" -- thread=");
                        sb3.append(ThreadMethodProxy.currentThread());
                        C1243720iMR.LJ("PermissionAppLog", StringBuilderCache.release(sb3));
                        Iterator it2 = ((ArrayList) LJIIIZ).iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC856280Xbj) it2.next()).LIZIZ(this.LIZIZ, this.LJ, linkedHashMap);
                        }
                        timonEntity.LIZ(C1244950iOQ.class, new C1244950iOQ(true, jCurrentTimeMillis));
                    } else {
                        timonEntity.LIZ(C1244950iOQ.class, new C1244950iOQ(false, jCurrentTimeMillis));
                    }
                }
                this.LIZJ = 0L;
                this.LIZIZ = -1;
                this.LIZLLL = false;
                this.LJ = "";
                ((LinkedHashMap) this.LJFF).clear();
                QmiHandler.removeCallbacks2(this.LIZ, this.LJI);
            }
        }
        return true;
    }
}
